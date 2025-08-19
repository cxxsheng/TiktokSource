package com.bytedance.android.gamecp.download.event;

import X.C11L4;
import X.C11MF;
import X.C11UI;
import X.C11UL;
import X.C11UM;
import X.C11UP;
import X.C11W1;
import X.C11X9;
import X.C11XA;
import X.C11XB;
import X.C11XC;
import X.C11XE;
import X.C11XF;
import X.C11XG;
import X.C11XH;
import X.C11XI;
import X.C11XO;
import X.C11YS;
import X.C11ZL;
import X.C11ZR;
import X.C1303280juV;
import X.C19531211Mt;
import X.C19549511Tu;
import X.C19555011Vx;
import X.C19565611Zz;
import X.C19567811aL;
import X.InterfaceC19558411Xf;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdEventHandler {
    public static final String LIZ = AdEventHandler.class.getSimpleName();

    public static void LJIILIIL(long j) throws JSONException {
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        if (c11xaLJFF == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "sendOpenWebEvent NativeDownloadModel notValid");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("web_url", c11xaLJFF.LIZJ());
            jSONObject.putOpt("download_mode", Integer.valueOf(c11xaLJFF.LIZJ.LIZIZ));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.AdEventHandler", "sendOpenWebEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C19531211Mt.LIZ.getClass();
        LJIILJJIL(0, c11xaLJFF, "open_web", jSONObject);
    }

    public static void LJIILL(C11XA c11xa, String str) {
        LJIILJJIL(0, c11xa, str, null);
    }

    public static void LJIIIZ(String str, long j) {
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        if (c11xaLJFF != null) {
            LJIIJJI(null, str, null, c11xaLJFF);
        }
    }

    public static void LIZ(C11XH c11xh, int i) {
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        InterfaceC19558411Xf interfaceC19558411Xf = (InterfaceC19558411Xf) C19565611Zz.LIZIZ(InterfaceC19558411Xf.class);
        String str = LIZ;
        if (interfaceC19558411Xf == null) {
            C11W1.LJFF(str, "onEvent", "未获取到发送埋点能力的实例");
            return;
        }
        if (i > 0 && C11XO.LJIILLIIL != null) {
            C11W1.LJFF(str, "onEvent", "对原有发埋点操作进行拦截,交给业务方进行个性化处理,但是不影响原有埋点的发送");
            C11XO.LJIILLIIL.LIZ(c11xh, i);
        }
        if (c11xh.LJIIL) {
            interfaceC19558411Xf.onAdV3Event(c11xh);
        } else {
            interfaceC19558411Xf.onAdEvent(c11xh);
        }
    }

    public static void LIZJ(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("inner_applink_failed_reason", Integer.valueOf(i));
            jSONObject.putOpt("inner_applink_failed_message", str);
            LJIILLIIL(null, "bdal_inner_applink_failed", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.AdEventHandler", "sendAppLinkFailedUserEvent", "java/lang/Exception", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, e, "sendApplinkFailedUserEvent");
        }
    }

    public static void LJFF(long j, BaseException baseException) throws JSONException {
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        if (c11xaLJFF != null && !c11xaLJFF.LIZLLL()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("download_time", 0);
                jSONObject.putOpt("fail_status", Integer.valueOf(baseException.getErrorCode()));
                jSONObject.putOpt("fail_msg", baseException.getErrorMessage());
                int i = c11xaLJFF.LJJLIIIJILLIZJL + 1;
                c11xaLJFF.LJJLIIIJILLIZJL = i;
                jSONObject.putOpt("download_failed_send_count", Integer.valueOf(i));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.AdEventHandler", "sendDownloadFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (C11YS.LIZLLL(c11xaLJFF)) {
                C11XB.LJFF(jSONObject);
            }
            LJIIJJI(null, "download_failed", jSONObject, c11xaLJFF);
            C11XC.LJIIIIZZ(c11xaLJFF, Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xaLJFF.LJFF), jSONObject);
            return;
        }
        C1303280juV.LIZ.getClass();
        C19555011Vx.LJ(true, true, "sendDownloadFailedEvent NativeDownloadModel notValid");
    }

    public static void LJII(C11XA c11xa, JSONObject jSONObject) throws JSONException {
        LJIIJJI(c11xa.LIZIZ.LIZ, "download_failed_finally", jSONObject, c11xa);
        DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF);
        JSONObject jSONObjectLJ = C11XC.LJ(downloadInfo);
        JSONObject jSONObjectLJFF = C11XC.LJFF(downloadInfo);
        try {
            jSONObjectLJ.putOpt("download_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_status")));
            jSONObjectLJ.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
            jSONObjectLJ.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
            jSONObjectLJFF.putOpt("fail_msg", JSONObjectProtectorUtils.getString(jSONObject, "fail_msg"));
            jSONObjectLJFF.putOpt("download_failed_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_failed_times")));
            jSONObjectLJFF.putOpt("download_percent", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "download_percent")));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "sendSlardarDownloadFailedFinallyEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C11XC.LJI("download_failed_finally", jSONObjectLJ, jSONObjectLJFF, c11xa);
    }

    public static void LJIIL(C11XA c11xa, JSONObject jSONObject) {
        C11XB.LJIILL(c11xa, jSONObject);
        LJIIJJI(c11xa.LIZIZ.LIZ, "install_finish", jSONObject, c11xa);
        DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF);
        JSONObject jSONObjectLJ = C11XC.LJ(downloadInfo);
        JSONObject jSONObjectLIZLLL = C11XC.LIZLLL(downloadInfo);
        try {
            jSONObjectLJ.putOpt(Scene.SCENE_SERVICE, Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, Scene.SCENE_SERVICE)));
            jSONObjectLJ.putOpt("is_unknown_source_enabled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_unknown_source_enabled")));
            jSONObjectLJ.putOpt("is_patch_apply_handled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_patch_apply_handled")));
            jSONObjectLJ.putOpt("origin_mime_type", JSONObjectProtectorUtils.getString(jSONObject, "origin_mime_type"));
            jSONObjectLJ.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
            jSONObjectLJ.putOpt("install_after_back_app", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "install_after_back_app")));
            jSONObjectLJ.putOpt("clean_space_install_params", JSONObjectProtectorUtils.getString(jSONObject, "clean_space_install_params"));
            jSONObjectLJ.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
            jSONObjectLIZLLL.putOpt("installed_app_name", JSONObjectProtectorUtils.getString(jSONObject, "installed_app_name"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "sendSlardarInstallFinishEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C11XC.LJI("install_finish", jSONObjectLJ, jSONObjectLIZLLL, c11xa);
    }

    public static void LIZLLL(long j, int i) throws JSONException {
        String str;
        String strOptString;
        int i2;
        int i3;
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        if (c11xaLJFF != null) {
            C11XF c11xf = c11xaLJFF.LIZIZ;
            if (c11xf.LJIIIZ) {
                if (i == 1) {
                    str = c11xf.LIZIZ;
                } else {
                    str = c11xf.LIZ;
                }
                String strLIZIZ = C11UP.LIZIZ(c11xf.LIZJ, "click");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("download_click_type", Integer.valueOf(i));
                    if (C19549511Tu.LIZ()) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    jSONObject.putOpt("permission_notification", Integer.valueOf(i2));
                    if (DownloadUtils.isNetworkConnected(C11XO.LIZ())) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    jSONObject.putOpt("network_available", Integer.valueOf(i3));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.AdEventHandler", "sencle", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                LJIIJJI(str, strLIZIZ, jSONObject, c11xaLJFF);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("permission_notification", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "permission_notification")));
                    jSONObject2.putOpt("download_click_type", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_click_type")));
                    jSONObject2.putOpt("network_available", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "network_available")));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ev.SlardarEventHandler", "sendSlardarClickEvent", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C11XC.LJI("click", jSONObject2, null, c11xaLJFF);
                if ("click".equals(strLIZIZ) && c11xaLJFF.LIZ != null) {
                    C11ZR c11zrLIZ = C11ZR.LIZ();
                    String str2 = c11xaLJFF.LIZ.LJ;
                    SQLiteDatabase sQLiteDatabase = c11zrLIZ.LIZ;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && j > 0 && !TextUtils.isEmpty(str2)) {
                        try {
                            strOptString = new JSONObject(str2).optString("req_id");
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.g.do.ev.ClickEventHelper", "recordClick", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                        if (!TextUtils.isEmpty(strOptString)) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("ad_id", Long.valueOf(j));
                            contentValues.put("req_id", strOptString);
                            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
                            c11zrLIZ.LIZ.insert("click_event", null, contentValues);
                            SQLiteDatabase sQLiteDatabase2 = c11zrLIZ.LIZ;
                            if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen() && !TextUtils.isEmpty(str2)) {
                                try {
                                    String strOptString2 = new JSONObject(str2).optString("req_id");
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        c11zrLIZ.LIZ.delete("click_event", "time < ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), strOptString2});
                                    }
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.b.a.g.do.ev.ClickEventHelper", "deleteClickRecord", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LJI(DownloadInfo downloadInfo, BaseException baseException) {
        int i;
        int i2;
        if (downloadInfo == null) {
            return;
        }
        C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
        if (c11xaLJI == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "sendDownloadFailedEvent nativeModel null");
            return;
        }
        if (c11xaLJI.LJIJ.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            C11XB.LJIIJ(downloadInfo, jSONObject);
            C11X9.LJIILJJIL(jSONObject, downloadInfo);
            if (baseException != null) {
                jSONObject.putOpt("fail_status", Integer.valueOf(baseException.getErrorCode()));
                jSONObject.putOpt("fail_msg", baseException.getErrorMessage());
                c11xaLJI.LJIIL = baseException.getErrorCode();
                c11xaLJI.LJIILIIL = baseException.getErrorMessage();
            }
            synchronized (c11xaLJI) {
                i = c11xaLJI.LJI + 1;
                c11xaLJI.LJI = i;
            }
            jSONObject.put("download_failed_times", i);
            if (downloadInfo.getTotalBytes() > 0) {
                jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
            }
            int i3 = 2;
            if (c11xaLJI.LJIJJ.get()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.put("has_send_download_failed_finally", i2);
            C11XB.LJIILIIL(c11xaLJI, jSONObject);
            if (c11xaLJI.LJIILJJIL) {
                i3 = 1;
            }
            jSONObject.put("is_update_download", i3);
            int i4 = c11xaLJI.LJJLIIIJILLIZJL + 1;
            c11xaLJI.LJJLIIIJILLIZJL = i4;
            jSONObject.putOpt("download_failed_send_count", Integer.valueOf(i4));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.AdEventHandler", "sendDownloadFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (C11YS.LIZLLL(c11xaLJI)) {
            C11XB.LJFF(jSONObject);
        }
        if (c11xaLJI.LJJLI && !c11xaLJI.LJJIFFI.get() && c11xaLJI.LIZJ.LJIILL && baseException != null && baseException.getErrorCode() == 1013) {
            C11W1.LJ(LIZ, "sendDownloadFailedEvent", "命中游戏联运的埋点优化逻辑,后续埋点操作由业务方处理");
            LIZIZ(c11xaLJI.LIZIZ.LIZ, "download_failed", jSONObject, 0L, 0, c11xaLJI, 1);
        } else {
            LJIIJJI(c11xaLJI.LIZIZ.LIZ, "download_failed", jSONObject, c11xaLJI);
        }
        C11XC.LJIIIIZZ(c11xaLJI, downloadInfo, jSONObject);
        C11L4.LIZ.LIZJ(c11xaLJI);
    }

    public static void LJIILLIIL(C11XA c11xa, String str, JSONObject jSONObject) {
        int i;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str2 = LIZ;
        if (c11xa == null) {
            C11W1.LJFF(str2, "sendUserEvent", "sendUserEvent data is null");
        } else if (c11xa.LIZLLL()) {
            C11W1.LJFF(str2, "sendUserEvent", "sendUserEvent NativeDownloadModel notValid");
            return;
        }
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        InterfaceC19558411Xf interfaceC19558411Xf = (InterfaceC19558411Xf) C19565611Zz.LIZIZ(InterfaceC19558411Xf.class);
        if (interfaceC19558411Xf == null) {
            C11W1.LJFF(str2, "sendUserEvent", "未获取到用户侧埋点发送能力的实例");
            return;
        }
        try {
            if (c11xa != null) {
                JSONObject jSONObject2 = new JSONObject();
                C11XB.LIZIZ(jSONObject2);
                C11XI.LIZ.getClass();
                if (C11XI.LJFF.get()) {
                    i = 1;
                } else {
                    i = 2;
                }
                jSONObject2.putOpt("enable_normal_runtime_event", Integer.valueOf(i));
                C11UP.LIZ(jSONObject, jSONObject2);
                interfaceC19558411Xf.sendUserEvent(str, C11UP.LIZLLL(C11ZL.LJIILIIL(c11xa), jSONObject2));
                return;
            }
            jSONObject.putOpt("bdal_no_basic_info", 1);
            interfaceC19558411Xf.sendUserEvent(str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.AdEventHandler", "sendUserEvent", "java/lang/Exception", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(false, false, e, "sendUserEvent error");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b A[Catch: JSONException -> 0x00e0, TryCatch #4 {JSONException -> 0x00e0, blocks: (B:18:0x005f, B:19:0x0068, B:21:0x007b, B:22:0x0080), top: B:72:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.ss.android.socialbase.downloader.model.DownloadInfo r21, org.json.JSONObject r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.download.event.AdEventHandler.LJ(com.ss.android.socialbase.downloader.model.DownloadInfo, org.json.JSONObject, boolean):void");
    }

    public static void LJIIJJI(String str, String str2, JSONObject jSONObject, C11XA c11xa) {
        LIZIZ(str, str2, jSONObject, 0L, 0, c11xa, 0);
    }

    public static void LJIILJJIL(int i, C11XA c11xa, String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        C11ZL.LJJIIJ(jSONObject2, "unity_label", str);
        C11UP.LIZ(jSONObject, jSONObject2);
        LIZIZ("embeded_ad", "ttdownloader_unity", jSONObject2, 0L, 0, c11xa, i);
    }

    public static void LJIIIIZZ(long j, int i, DownloadInfo downloadInfo, boolean z) throws JSONException {
        String strLIZIZ;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        double d;
        int i9;
        int i10;
        int i11;
        int i12;
        C11UL c11ul = C11MF.LIZ;
        C11XA c11xaLJFF = c11ul.LJFF(j);
        if (c11xaLJFF != null && !c11xaLJFF.LIZLLL()) {
            JSONObject jSONObject = new JSONObject();
            C11XA c11xaLJI = c11ul.LJI(downloadInfo);
            C11XB.LJIILL(c11xaLJI, jSONObject);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                strLIZIZ = null;
                            } else {
                                if (downloadInfo != null) {
                                    if (c11xaLJI != null) {
                                        try {
                                            if (c11xaLJI.LJIILJJIL) {
                                                i12 = 1;
                                            } else {
                                                i12 = 2;
                                            }
                                            C11ZL.LJJIIJ(jSONObject, "is_update_download", Integer.valueOf(i12));
                                            C11XB.LJI(c11xaLJI.LIZJ(), jSONObject);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendClickInstallInfo", "java/lang/Exception", ProfileManager.VERSION);
                                            C11W1.LJFF(C11XB.LIZ, "appendClickInstallInfo", e.getMessage());
                                        }
                                    }
                                    C11XB.LIZ(jSONObject, downloadInfo.getId());
                                    C11X9.LIZ(jSONObject, downloadInfo);
                                }
                                strLIZIZ = C11UP.LIZIZ(c11xaLJFF.LIZIZ.LJI, "click_install");
                                JSONObject jSONObject2 = new JSONObject();
                                JSONObject jSONObject3 = new JSONObject();
                                try {
                                    jSONObject2.putOpt("is_unknown_source_enabled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_unknown_source_enabled")));
                                    jSONObject3.putOpt("available_space", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "available_space")));
                                    jSONObject3.putOpt("download_apk_size", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "apk_size")));
                                    jSONObject3.putOpt("available_space_ratio", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "available_space_ratio")));
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ev.SlardarEventHandler", "sendSlardarClickInstallEvent", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                                int i13 = c11xaLJFF.LIZIZ.LJIIIIZZ;
                                if (i13 == 0) {
                                    C11XC.LJI("click_install", jSONObject2, jSONObject3, c11xaLJFF);
                                } else if (i13 == 1) {
                                    C11XC.LJI("click_install_detail", jSONObject2, jSONObject3, c11xaLJFF);
                                }
                            }
                        } else {
                            strLIZIZ = C11UP.LIZIZ(c11xaLJFF.LIZIZ.LJFF, "click_continue");
                            if (c11xaLJI != null) {
                                C11XB.LJI(c11xaLJI.LIZJ(), jSONObject);
                                try {
                                    if (c11xaLJI.LJIILJJIL) {
                                        i11 = 1;
                                    } else {
                                        i11 = 2;
                                    }
                                    C11ZL.LJJIIJ(jSONObject, "is_update_download", Integer.valueOf(i11));
                                    C11XB.LJIIJ(downloadInfo, jSONObject);
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.a.g.do.ut.EventAppendUtils", "appendClickContinueInfo", "java/lang/Exception", ProfileManager.VERSION);
                                    C11W1.LJFF(C11XB.LIZ, "appendClickContinueInfo", e3.getMessage());
                                }
                            }
                            C11XB.LJIIJ(downloadInfo, jSONObject);
                            if (c11xaLJI != null && C11YS.LIZLLL(c11xaLJI)) {
                                C11XB.LJFF(jSONObject);
                            }
                            JSONObject jSONObjectLIZJ = C11XC.LIZJ(downloadInfo);
                            JSONObject jSONObjectLIZLLL = C11XC.LIZLLL(downloadInfo);
                            int i14 = c11xaLJFF.LIZIZ.LJIIIIZZ;
                            if (i14 == 0) {
                                C11XC.LJI("click_continue", jSONObjectLIZJ, jSONObjectLIZLLL, c11xaLJFF);
                            } else if (i14 == 1) {
                                C11XC.LJI("click_continue_detail", jSONObjectLIZJ, jSONObjectLIZLLL, c11xaLJFF);
                            }
                        }
                    } else {
                        strLIZIZ = C11UP.LIZIZ(c11xaLJFF.LIZIZ.LJ, "click_pause");
                        if (c11xaLJI != null) {
                            C11XB.LJI(c11xaLJI.LIZJ(), jSONObject);
                        }
                        C11XA c11xaLJI2 = c11ul.LJI(downloadInfo);
                        if (c11xaLJI2 != null) {
                            try {
                                C11XB.LJIIJ(downloadInfo, jSONObject);
                                jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - c11xaLJI2.LJJIJ));
                                jSONObject.putOpt("click_download_size", Long.valueOf(c11xaLJI2.LJJIJIIJI));
                                jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
                                jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
                                synchronized (c11xaLJI2) {
                                    c11xaLJI2.LJII++;
                                }
                                C11L4.LIZ.LIZJ(c11xaLJI2);
                                jSONObject.put("click_pause_times", c11xaLJI2.LJII);
                                long totalBytes = downloadInfo.getTotalBytes();
                                long curBytes = downloadInfo.getCurBytes();
                                if (curBytes >= 0 && totalBytes > 0) {
                                    d = curBytes / totalBytes;
                                } else {
                                    d = 0.0d;
                                }
                                jSONObject.put("download_percent", d);
                                jSONObject.put("download_status", downloadInfo.getRealStatus());
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                long j2 = c11xaLJI2.LJ;
                                if (j2 > 0) {
                                    jSONObject.put("time_from_start_download", jCurrentTimeMillis - j2);
                                }
                                long j3 = c11xaLJI2.LJIIIIZZ;
                                if (j3 == 0) {
                                    j3 = c11xaLJI2.LJ;
                                }
                                if (j3 > 0) {
                                    jSONObject.put("time_from_download_resume", jCurrentTimeMillis - j3);
                                }
                                jSONObject.putOpt("fail_status", Integer.valueOf(c11xaLJI2.LJIIL));
                                jSONObject.putOpt("fail_msg", c11xaLJI2.LJIILIIL);
                                jSONObject.put("download_failed_times", c11xaLJI2.LJI);
                                if (C19549511Tu.LIZ()) {
                                    i9 = 1;
                                } else {
                                    i9 = 2;
                                }
                                jSONObject.put("can_show_notification", i9);
                                jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
                                jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
                                jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
                                jSONObject.put("download_time", downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
                                if (c11xaLJI2.LJIILJJIL) {
                                    i10 = 1;
                                } else {
                                    i10 = 2;
                                }
                                jSONObject.put("is_update_download", i10);
                                C11XB.LJIILIIL(c11xaLJI2, jSONObject);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.do.ut.EventAppendUtils", "appendClickPauseInfo", "java/lang/Throwable", ProfileManager.VERSION);
                                C11W1.LJFF(C11XB.LIZ, "appendClickPauseInfo", th.getMessage());
                            }
                        }
                        if (c11xaLJI != null && C11YS.LIZLLL(c11xaLJI)) {
                            C11XB.LJFF(jSONObject);
                        }
                        JSONObject jSONObjectLIZJ2 = C11XC.LIZJ(downloadInfo);
                        JSONObject jSONObjectLIZLLL2 = C11XC.LIZLLL(downloadInfo);
                        try {
                            jSONObjectLIZJ2.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
                            jSONObjectLIZJ2.putOpt("can_show_notification", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "can_show_notification")));
                            jSONObjectLIZLLL2.putOpt("time_after_click", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "time_after_click")));
                            jSONObjectLIZLLL2.putOpt("download_length", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "download_length")));
                            jSONObjectLIZLLL2.putOpt("download_apk_size", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "download_apk_size")));
                            jSONObjectLIZLLL2.putOpt("click_pause_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "click_pause_times")));
                            jSONObjectLIZLLL2.putOpt("download_percent", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "download_percent")));
                            jSONObjectLIZLLL2.putOpt("time_from_start_download", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "time_from_start_download")));
                            jSONObjectLIZLLL2.putOpt("time_from_download_resume", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "time_from_download_resume")));
                            jSONObjectLIZLLL2.putOpt("download_failed_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_failed_times")));
                            jSONObjectLIZLLL2.putOpt("first_speed_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "first_speed_time")));
                            jSONObjectLIZLLL2.putOpt("all_connect_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "all_connect_time")));
                            jSONObjectLIZLLL2.putOpt("download_prepare_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "download_prepare_time")));
                            jSONObjectLIZLLL2.putOpt("download_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "download_time")));
                        } catch (JSONException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.g.do.ev.SlardarEventHandler", "sendSlardarClickPauseEvent", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        }
                        int i15 = c11xaLJFF.LIZIZ.LJIIIIZZ;
                        if (i15 == 0) {
                            C11XC.LJI("click_pause", jSONObjectLIZJ2, jSONObjectLIZLLL2, c11xaLJFF);
                        } else if (i15 == 1) {
                            C11XC.LJI("click_pause_detail", jSONObjectLIZJ2, jSONObjectLIZLLL2, c11xaLJFF);
                        }
                    }
                } else {
                    strLIZIZ = C11UP.LIZIZ(c11xaLJFF.LIZIZ.LIZLLL, "click_start");
                    if (c11xaLJI != null) {
                        C11XB.LJI(c11xaLJI.LIZJ(), jSONObject);
                    }
                    try {
                        C11XB.LJIIJ(downloadInfo, jSONObject);
                        C11XA c11xaLJI3 = c11ul.LJI(downloadInfo);
                        if (c11xaLJI3 != null) {
                            if (c11xaLJI3.LIZ.LJJIJLIJ) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            jSONObject.put("ignore_intercept", i3);
                            if (downloadInfo.getFailedException() == null) {
                                i4 = 1;
                            } else {
                                i4 = 2;
                            }
                            jSONObject.put("has_send_download_failed_finally", i4);
                            if (c11xaLJI3.LIZJ.LJII) {
                                i5 = 1;
                            } else {
                                i5 = 2;
                            }
                            jSONObject.put("enable_show_compliance", i5);
                            if (c11xaLJI3.LJIILJJIL) {
                                i6 = 1;
                            } else {
                                i6 = 2;
                            }
                            jSONObject.put("is_update_download", i6);
                            jSONObject.put("redirect_partial_url", downloadInfo.getRedirectPartialUrlResults());
                            if (downloadInfo.isOnlyWifi()) {
                                i7 = 1;
                            } else {
                                i7 = 2;
                            }
                            jSONObject.put("whether_only_wifi", i7);
                            if (z) {
                                i8 = 1;
                            } else {
                                i8 = 2;
                            }
                            jSONObject.put("whether_no_wifi_when_only_wifi", i8);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.g.do.ut.EventAppendUtils", "appendClickStartInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        C11W1.LJFF(C11XB.LIZ, "appendClickStartInfo", th2.getMessage());
                    }
                    if (c11xaLJI != null && C11YS.LIZLLL(c11xaLJI)) {
                        C11XB.LJFF(jSONObject);
                    }
                    JSONObject jSONObjectLIZJ3 = C11XC.LIZJ(downloadInfo);
                    JSONObject jSONObjectLIZLLL3 = C11XC.LIZLLL(downloadInfo);
                    try {
                        jSONObjectLIZJ3.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
                        jSONObjectLIZJ3.putOpt("is_patch_apply_handled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_patch_apply_handled")));
                        jSONObjectLIZJ3.putOpt("origin_mime_type", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "origin_mime_type")));
                    } catch (JSONException e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.a.g.do.ev.SlardarEventHandler", "sendSlardarClickStartEvent", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    }
                    int i16 = c11xaLJFF.LIZIZ.LJIIIIZZ;
                    if (i16 == 0) {
                        C11XC.LJI("click_start", jSONObjectLIZJ3, jSONObjectLIZLLL3, c11xaLJFF);
                    } else if (i16 == 1) {
                        C11XC.LJI("click_start_detail", jSONObjectLIZJ3, jSONObjectLIZLLL3, c11xaLJFF);
                    }
                }
            } else {
                strLIZIZ = C11UP.LIZIZ(c11xaLJFF.LIZIZ.LJII, "storage_deny");
                JSONObject jSONObject4 = new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                int i17 = c11xaLJFF.LIZIZ.LJIIIIZZ;
                if (i17 == 0) {
                    C11XC.LJI("storage_deny", jSONObject4, jSONObject5, c11xaLJFF);
                } else if (i17 == 1) {
                    C11XC.LJI("storage_deny_detail", jSONObject4, jSONObject5, c11xaLJFF);
                }
            }
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            LIZIZ(null, strLIZIZ, jSONObject, 0L, 1, c11xaLJFF, i2);
            return;
        }
        C1303280juV.LIZ.getClass();
        C19555011Vx.LJ(true, true, "sendEvent ModelBox notValid");
    }

    public static void LJIIJ(String str, String str2, JSONObject jSONObject, C11UM c11um, C11XF c11xf, C11XE c11xe) {
        LJIIJJI(str, str2, jSONObject, new C11XA(c11um, c11xf, c11xe, 0));
    }

    public static void LIZIZ(String str, String str2, JSONObject jSONObject, long j, int i, C11XA c11xa, int i2) throws JSONException {
        String strLIZIZ;
        String strLIZIZ2;
        if (c11xa == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "onEvent data null");
            return;
        }
        if (c11xa.LIZLLL()) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(false, false, "onEvent NativeDownloadModel notValid");
            return;
        }
        try {
            JSONObject jSONObject2 = c11xa.LIZ.LJIIIZ;
            if (jSONObject2 == null) {
                strLIZIZ = C11UP.LIZIZ(str, c11xa.LIZIZ.LIZ, "embeded_ad");
            } else {
                strLIZIZ = C11UP.LIZIZ(str, c11xa.LIZIZ.LIZ, jSONObject2.optString("tag"), "embeded_ad");
            }
            JSONObject jSONObjectLJIILIIL = C11ZL.LJIILIIL(c11xa);
            jSONObjectLJIILIIL.putOpt("original_tag", strLIZIZ);
            jSONObjectLJIILIIL.putOpt("is_game_downloader", Boolean.TRUE);
            C11XG c11xg = new C11XG();
            c11xg.LIZIZ = C11ZL.LJIJ(c11xa, str);
            c11xg.LIZJ = str2;
            C11UI c11ui = c11xa.LIZ;
            c11xg.LIZLLL = c11ui.LIZJ;
            c11xg.LJ = c11ui.LIZ;
            c11xg.LJFF = c11ui.LJ;
            if (j <= 0) {
                j = c11ui.LIZIZ;
            }
            c11xg.LJI = j;
            JSONObject jSONObject3 = c11ui.LJIIIZ;
            if (jSONObject3 != null) {
                strLIZIZ2 = C11UP.LIZIZ(c11xa.LIZIZ.LJIIJJI, jSONObject3.optString("refer"));
            } else {
                strLIZIZ2 = c11xa.LIZIZ.LJIIJJI;
            }
            c11xg.LJIIL = strLIZIZ2;
            c11xg.LJIIIZ = c11xa.LIZ.LJIIIIZZ;
            c11xg.LJII = C11UP.LIZLLL(jSONObjectLJIILIIL, jSONObject);
            C11XF c11xf = c11xa.LIZIZ;
            c11xg.LJIIIIZZ = c11xf.LJIILJJIL;
            c11xg.LJIIJJI = c11xf.LJIIL;
            if (i <= 0) {
                i = 2;
            }
            c11xg.LJIIJ = i;
            c11xg.LJIILIIL = c11xf.LJIIJ;
            LIZ(c11xg.LIZ(), i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.AdEventHandler", "oe", "java/lang/Exception", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, e, "onEvent");
        }
    }
}
