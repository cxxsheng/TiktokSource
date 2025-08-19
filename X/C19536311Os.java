package X;

import Y.ARunnableS42S1000000_39;
import Y.ARunnableS52S1100000_39;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.GameCenterLog;
import com.bytedance.gamecenter.base.order.preres.GResourceDownloadFinishInfo;
import com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19536311Os {
    public static volatile C19536311Os LJI;
    public AdDownloadEventConfig LIZ;
    public final TransmitHandler LIZIZ;
    public final Map<String, AdDownloadModel> LIZJ;
    public final Map<String, GResourceDownloadFinishInfo> LIZLLL;
    public final Map<String, Map<Integer, InterfaceC19528811Lv>> LJ;
    public final Map<String, C19536011Op> LJFF;

    public static C19536311Os LJIIIIZZ() {
        if (LJI == null) {
            synchronized (C19536311Os.class) {
                if (LJI == null) {
                    LJI = new C19536311Os();
                }
            }
        }
        return LJI;
    }

    public C19536311Os() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GFileDownloader_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new ConcurrentHashMap();
        this.LJ = new ConcurrentHashMap();
        this.LJFF = new ConcurrentHashMap();
    }

    public final void LJIILL() {
        if (this.LIZ == null) {
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setClickButtonTag("game_res");
            builder.setClickItemTag("game_res");
            builder.setIsEnableV3Event(true);
            builder.setIsEnableClickEvent(false);
            this.LIZ = builder.build();
        }
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_download_info", 0).getAll();
        if (all != null && all.size() != 0) {
            try {
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = new JSONObject(String.valueOf(it.next().getValue()));
                    GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIILLIIL = LJIILLIIL(jSONObject);
                    if (gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo() != null) {
                        String downloadUrl = gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo().getDownloadUrl();
                        int token = gResourceDownloadFinishInfoLJIILLIIL.getToken();
                        int downloadStatus = gResourceDownloadFinishInfoLJIILLIIL.getDownloadStatus();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init 保存的资源文件 url：");
                        sb.append(downloadUrl);
                        StringBuilderCache.release(sb);
                        if (downloadStatus != 4) {
                            continue;
                        } else if (((C19536011Op) ((ConcurrentHashMap) this.LJFF).get(downloadUrl)) == null) {
                            LJIIZILJ(downloadUrl, jSONObject, token, null);
                            this.LIZIZ.postDelayed(new ARunnableS52S1100000_39(this, downloadUrl, 0), 300L);
                        } else {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.gf", "ininn", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final Map<Integer, InterfaceC19528811Lv> LJIIJJI(String str) {
        if (((ConcurrentHashMap) this.LJ).get(str) != null) {
            return (Map) ((ConcurrentHashMap) this.LJ).get(str);
        }
        return new ConcurrentHashMap();
    }

    public static int LJIIJ(DownloadShortInfo downloadShortInfo) {
        try {
            long j = downloadShortInfo.totalBytes;
            if (j > 0) {
                int i = (int) ((downloadShortInfo.realCurrentBytes * 100) / j);
                if (i < 0) {
                    return 0;
                }
                return i;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.pre1.gf", "gper8", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return 0;
    }

    public final int LJII(JSONObject jSONObject) {
        int downloadStatus = 0;
        if (jSONObject == null) {
            return 0;
        }
        GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJFF = LJFF(jSONObject.optString("md5"));
        if (gResourceDownloadFinishInfoLJFF != null) {
            downloadStatus = gResourceDownloadFinishInfoLJFF.getDownloadStatus();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDownloadStatus downloadStatus = ");
        sb.append(downloadStatus);
        StringBuilderCache.release(sb);
        return downloadStatus;
    }

    public static GResourceDownloadFinishInfo LJIILLIIL(JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("size");
        String strOptString = jSONObject.optString("md5");
        String strOptString2 = jSONObject.optString("game_id");
        String strOptString3 = jSONObject.optString("save_path");
        String strOptString4 = jSONObject.optString("pkg");
        String strOptString5 = jSONObject.optString("download_url");
        int iOptInt = jSONObject.optInt("download_status", 0);
        int iOptInt2 = jSONObject.optInt("type");
        String strOptString6 = jSONObject.optString(Constants.PACKAGE_NAME);
        String strOptString7 = jSONObject.optString("game_name");
        boolean zOptBoolean = jSONObject.optBoolean("only_wifi");
        int iOptInt3 = jSONObject.optInt("token");
        String strOptString8 = jSONObject.optString("start_toast");
        return new GResourceDownloadFinishInfo(iOptInt2, strOptString3, strOptString2, iOptInt, new GResourceDownloadInfo(strOptString, Long.valueOf(jOptLong), strOptString4, strOptString5, null, strOptString8), strOptString6, strOptString7, zOptBoolean, iOptInt3, jSONObject.optString("user_id"));
    }

    public static AdDownloadModel LIZLLL(JSONObject jSONObject) {
        long jAbs;
        Objects.toString(jSONObject);
        jSONObject.optInt("type");
        jSONObject.optString("md5");
        String strOptString = jSONObject.optString("pkg");
        String strOptString2 = jSONObject.optString("pkg_name");
        String strOptString3 = jSONObject.optString("save_path");
        String strOptString4 = jSONObject.optString("game_name");
        boolean zOptBoolean = jSONObject.optBoolean("only_wifi");
        String strOptString5 = jSONObject.optString("download_url");
        String strOptString6 = jSONObject.optString("start_toast");
        JSONObject jSONObjectLJFF = GameCenterBase.LJIIIIZZ().LJFF();
        try {
            jSONObject.putOpt("product_type", "live_union");
            jSONObject.putOpt("pre_download_game_res", 1);
            jSONObjectLJFF.putOpt("cancel_pause_optimise_disable_game_live", 1);
            jSONObjectLJFF.putOpt("pause_optimise_switch", 0);
            boolean z = !TextUtils.isEmpty(strOptString6);
            AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
            builder.setIsAd(false);
            builder.setMd5("");
            builder.setFilePath(strOptString3);
            if (TextUtils.isEmpty(strOptString5)) {
                jAbs = 0;
            } else {
                jAbs = Math.abs(strOptString5.hashCode());
            }
            builder.setId(jAbs);
            builder.setDownloadUrl(strOptString5);
            builder.setPackageName(strOptString2);
            builder.setAppName(strOptString4);
            builder.setFileName(strOptString);
            builder.setVersionCode(90);
            builder.setMimeType("application/vnd.android.package-archive");
            builder.setExtra(jSONObject);
            builder.setDownloadSettings(jSONObjectLJFF);
            builder.setModelType(2);
            builder.setSdkMonitorScene("game_center");
            builder.setCallScene(8);
            builder.setAutoInstall(false);
            builder.setNeedWifi(zOptBoolean);
            builder.setIsShowToast(z);
            builder.setIsShowNotification(false);
            builder.setDownloadStartDate(System.currentTimeMillis());
            if (z) {
                builder.setStartToast(strOptString6);
            }
            return builder.build();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.pre1.gf", "cdowmod", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static JSONObject LJ(GResourceDownloadFinishInfo gResourceDownloadFinishInfo) {
        JSONObject jSONObject = new JSONObject();
        try {
            GResourceDownloadInfo downloadInfo = gResourceDownloadFinishInfo.getDownloadInfo();
            if (downloadInfo != null) {
                jSONObject.put("md5", downloadInfo.getMd5());
                jSONObject.put("game_id", gResourceDownloadFinishInfo.getGameId());
                jSONObject.put("size", downloadInfo.getSize());
                jSONObject.put("save_path", gResourceDownloadFinishInfo.getPath());
                jSONObject.put("pkg", downloadInfo.getPkgFileName());
                jSONObject.put("download_url", downloadInfo.getDownloadUrl());
                jSONObject.put("download_status", gResourceDownloadFinishInfo.getDownloadStatus());
                jSONObject.put("type", gResourceDownloadFinishInfo.getDownloadFromType());
                jSONObject.put(Constants.PACKAGE_NAME, gResourceDownloadFinishInfo.getGamePackageName());
                jSONObject.put("game_name", gResourceDownloadFinishInfo.getGameName());
                jSONObject.put("only_wifi", gResourceDownloadFinishInfo.getOnlyWifi());
                jSONObject.put("token", gResourceDownloadFinishInfo.getToken());
                jSONObject.put("start_toast", downloadInfo.getStartToastMsg());
                jSONObject.put("user_id", gResourceDownloadFinishInfo.getUserId());
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.gf", "dowinf7j", "java/lang/Throwable", ProfileManager.VERSION);
            if (GameCenterLog.LIZ) {
                Log.getStackTraceString(th);
            }
        }
        return jSONObject;
    }

    public final GResourceDownloadFinishInfo LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        GResourceDownloadFinishInfo gResourceDownloadFinishInfo = (GResourceDownloadFinishInfo) ((ConcurrentHashMap) this.LIZLLL).get(str);
        if (gResourceDownloadFinishInfo != null) {
            return gResourceDownloadFinishInfo;
        }
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_download_info", 0).getAll();
        if (all == null || all.size() == 0) {
            return null;
        }
        try {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIILLIIL = LJIILLIIL(new JSONObject(String.valueOf(it.next().getValue())));
                String md5 = "";
                if (gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo() != null && !TextUtils.isEmpty(gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo().getMd5())) {
                    md5 = gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo().getMd5();
                }
                if (!TextUtils.isEmpty(md5)) {
                    ((ConcurrentHashMap) this.LIZLLL).put(md5, gResourceDownloadFinishInfoLJIILLIIL);
                    if (str.equals(md5)) {
                        return gResourceDownloadFinishInfoLJIILLIIL;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.gf", "gdowi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    public final GResourceDownloadFinishInfo LJI(String str) {
        Map<String, ?> all;
        String md5;
        if (TextUtils.isEmpty(str) || (all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_download_info", 0).getAll()) == null || all.size() == 0) {
            return null;
        }
        try {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIILLIIL = LJIILLIIL(new JSONObject(String.valueOf(it.next().getValue())));
                String pkgFileName = "";
                if (gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo() == null) {
                    md5 = "";
                } else {
                    md5 = gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo().getMd5();
                }
                if (gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo() != null) {
                    pkgFileName = gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo().getPkgFileName();
                }
                if (!TextUtils.isEmpty(md5)) {
                    ((ConcurrentHashMap) this.LIZLLL).put(md5, gResourceDownloadFinishInfoLJIILLIIL);
                }
                if (str.equals(pkgFileName)) {
                    return gResourceDownloadFinishInfoLJIILLIIL;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.gf", "gdowibfina", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    public final void LIZIZ(String str, JSONObject jSONObject) {
        LJIIZILJ(str, jSONObject, 0, null);
        this.LIZIZ.postDelayed(new ARunnableS42S1000000_39(str, 0), 300L);
    }

    public static void LJIJJ(int i, String str) {
        if (i == -3) {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("《");
                sb.append(str);
                sb.append("》");
                str = StringBuilderCache.release(sb);
            }
            Context contextLIZ = C11NB.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("资源已下载完成，上线后更快畅玩");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(contextLIZ, StringBuilderCache.release(sb2), 1));
        }
    }

    public static Pair LJIILJJIL(String str, List list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() != 0 && !TextUtils.isEmpty(str)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                if (new File(StringBuilderCache.release(sb)).exists()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hasFileExist 其他路径有文件, otherPath = ");
                    sb2.append(str2);
                    StringBuilderCache.release(sb2);
                    return new Pair(Boolean.TRUE, str2);
                }
            }
            return new Pair(Boolean.FALSE, null);
        }
        return new Pair(Boolean.FALSE, null);
    }

    public static void LJIJI(GResourceDownloadFinishInfo gResourceDownloadFinishInfo, boolean z) {
        if (gResourceDownloadFinishInfo.getDownloadInfo() == null) {
            return;
        }
        String pkgFileName = gResourceDownloadFinishInfo.getDownloadInfo().getPkgFileName();
        String downloadUrl = gResourceDownloadFinishInfo.getDownloadInfo().getDownloadUrl();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(downloadUrl)) {
            map.put("download_url", downloadUrl);
        }
        if (!TextUtils.isEmpty(pkgFileName)) {
            map.put("file_name", pkgFileName);
        }
        String md5 = gResourceDownloadFinishInfo.getDownloadInfo().getMd5();
        if (!TextUtils.isEmpty(md5)) {
            map.put("md5", md5);
        }
        if (!TextUtils.isEmpty(gResourceDownloadFinishInfo.getGameId())) {
            map.put("game_id", gResourceDownloadFinishInfo.getGameId());
        }
        if (z) {
            map.put("expired_type", "game_query");
        } else {
            map.put("expired_type", "game_delete");
        }
        C11P1.LIZIZ(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:6:0x0007, B:8:0x0019, B:10:0x0027, B:12:0x002d, B:22:0x0071, B:15:0x0048, B:17:0x004c, B:18:0x0052, B:20:0x005c, B:21:0x0066, B:23:0x007b, B:13:0x0040), top: B:29:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:6:0x0007, B:8:0x0019, B:10:0x0027, B:12:0x002d, B:22:0x0071, B:15:0x0048, B:17:0x004c, B:18:0x0052, B:20:0x005c, B:21:0x0066, B:23:0x007b, B:13:0x0040), top: B:29:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:6:0x0007, B:8:0x0019, B:10:0x0027, B:12:0x002d, B:22:0x0071, B:15:0x0048, B:17:0x004c, B:18:0x0052, B:20:0x005c, B:21:0x0066, B:23:0x007b, B:13:0x0040), top: B:29:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.util.Map<java.lang.Integer, X.InterfaceC19528811Lv> r7, com.ss.android.download.api.model.DownloadShortInfo r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L8f
            org.json.JSONObject r0 = r8.extra
            if (r0 == 0) goto L8f
            r4 = -3
            LJIIL(r7, r8, r4)     // Catch: java.lang.Throwable -> L83
            org.json.JSONObject r1 = r8.extra     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = "md5"
            java.lang.String r5 = r1.optString(r0)     // Catch: java.lang.Throwable -> L83
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L83
            r3 = 0
            if (r0 == 0) goto L40
            org.json.JSONObject r1 = r8.extra     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = "file_name"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Throwable -> L83
            com.bytedance.gamecenter.base.order.preres.GResourceDownloadFinishInfo r1 = r6.LJI(r0)     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L48
            com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo r0 = r1.getDownloadInfo()     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L48
            com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo r0 = r1.getDownloadInfo()     // Catch: java.lang.Throwable -> L83
            java.lang.String r5 = r0.getMd5()     // Catch: java.lang.Throwable -> L83
            org.json.JSONObject r0 = LJ(r1)     // Catch: java.lang.Throwable -> L83
            r8.extra = r0     // Catch: java.lang.Throwable -> L83
            int r0 = r1.getDownloadStatus()     // Catch: java.lang.Throwable -> L83
            goto L46
        L40:
            org.json.JSONObject r0 = r8.extra     // Catch: java.lang.Throwable -> L83
            int r0 = r6.LJII(r0)     // Catch: java.lang.Throwable -> L83
        L46:
            if (r0 == r4) goto L71
        L48:
            org.json.JSONObject r1 = r8.extra     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L7f
            java.lang.String r0 = "game_name"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Throwable -> L83
        L52:
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L83
            android.os.Looper r0 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L83
            if (r1 == r0) goto L7b
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r6.LIZIZ     // Catch: java.lang.Throwable -> L83
            X.11Oz r0 = new X.11Oz     // Catch: java.lang.Throwable -> L83
            r0.<init>()     // Catch: java.lang.Throwable -> L83
            r1.post(r0)     // Catch: java.lang.Throwable -> L83
        L66:
            java.lang.String r1 = "pre_download_finish"
            org.json.JSONObject r0 = r8.extra     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Throwable -> L83
            X.C11P1.LIZ(r3, r1, r0)     // Catch: java.lang.Throwable -> L83
        L71:
            r6.LJIJJLI(r5, r4, r8)     // Catch: java.lang.Throwable -> L83
            org.json.JSONObject r1 = r8.extra     // Catch: java.lang.Throwable -> L83
            r0 = 1
            X.C11NH.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> L83
            goto L82
        L7b:
            LJIJJ(r4, r2)     // Catch: java.lang.Throwable -> L83
            goto L66
        L7f:
            java.lang.String r2 = ""
            goto L52
        L82:
            return
        L83:
            r4 = move-exception
            java.lang.String r3 = "c.b.gam1.ba.pre1.gf"
            java.lang.String r2 = "hdowfin1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536311Os.LJIILIIL(java.util.Map, com.ss.android.download.api.model.DownloadShortInfo):void");
    }

    public final void LIZ(int i, InterfaceC19528811Lv interfaceC19528811Lv, String str) {
        if (interfaceC19528811Lv == null) {
            return;
        }
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.LJ).get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) this.LJ).put(str, concurrentHashMap);
        }
        concurrentHashMap.put(Integer.valueOf(i), interfaceC19528811Lv);
    }

    public final C19536011Op LJIIIZ(int i, InterfaceC19528811Lv interfaceC19528811Lv, String str) {
        C19536011Op c19536011Op = (C19536011Op) ((ConcurrentHashMap) this.LJFF).get(str);
        if (c19536011Op == null) {
            c19536011Op = new C19536011Op(this);
            ((ConcurrentHashMap) this.LJFF).put(str, c19536011Op);
        }
        if (interfaceC19528811Lv != null) {
            ((ConcurrentHashMap) c19536011Op.a).put(Integer.valueOf(i), interfaceC19528811Lv);
        }
        return c19536011Op;
    }

    public static void LJIIL(Map map, DownloadShortInfo downloadShortInfo, int i) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            DownloadStatusChangeListener downloadStatusChangeListener = (DownloadStatusChangeListener) ((Map.Entry) it.next()).getValue();
            if (downloadStatusChangeListener != null) {
                if (i != -3) {
                    if (i != -2) {
                        if (i != -1) {
                            if (i == 4) {
                                downloadStatusChangeListener.onDownloadActive(downloadShortInfo, LJIIJ(downloadShortInfo));
                            }
                        } else {
                            downloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                        }
                    } else {
                        downloadStatusChangeListener.onDownloadPaused(downloadShortInfo, LJIIJ(downloadShortInfo));
                    }
                } else {
                    downloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJ(org.json.JSONObject r6, com.bytedance.gamecenter.base.order.preres.GResourceDownloadFinishInfo r7, boolean r8) {
        /*
            r5 = this;
            com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            r2 = 0
            if (r0 == 0) goto Ld9
            com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            java.lang.String r1 = r0.getDownloadUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L16
            return r2
        L16:
            r5.LIZIZ(r1, r6)
            java.lang.String r4 = "/"
            if (r8 == 0) goto La6
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getPath()
            r1.append(r0)
            r1.append(r4)
            com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            java.lang.String r0 = r0.getPkgFileName()
            r1.append(r0)
            java.lang.String r0 = ".apk.tp"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r0)
            boolean r0 = r3.exists()
            if (r0 == 0) goto L72
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)
            if (r0 == 0) goto L72
        L50:
            r2 = 1
        L51:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "removeTaskAndFile "
            r1.append(r0)
            if (r2 == 0) goto L6f
            java.lang.String r0 = r3.getAbsolutePath()
        L60:
            r1.append(r0)
            java.lang.String r0 = " removeSuc:"
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r2
        L6f:
            java.lang.String r0 = ""
            goto L60
        L72:
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getPath()
            r1.append(r0)
            r1.append(r4)
            com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            java.lang.String r0 = r0.getPkgFileName()
            r1.append(r0)
            java.lang.String r0 = ".tp"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r0)
            boolean r0 = r3.exists()
            if (r0 == 0) goto Ld6
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)
            if (r0 == 0) goto Ld6
            goto L50
        La6:
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getPath()
            r1.append(r0)
            r1.append(r4)
            com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            java.lang.String r0 = r0.getPkgFileName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r0)
            boolean r0 = r3.exists()
            if (r0 == 0) goto Ld6
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)
            if (r0 == 0) goto Ld6
            goto L50
        Ld6:
            r3 = 0
            goto L51
        Ld9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536311Os.LJIJ(org.json.JSONObject, com.bytedance.gamecenter.base.order.preres.GResourceDownloadFinishInfo, boolean):boolean");
    }

    public final void LJIJJLI(String str, int i, DownloadShortInfo downloadShortInfo) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (((ConcurrentHashMap) this.LIZLLL).size() == 0) {
            Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_download_info", 0).getAll();
            if (all != null && all.size() != 0) {
                try {
                    Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                    while (it.hasNext()) {
                        GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIILLIIL = LJIILLIIL(new JSONObject(String.valueOf(it.next().getValue())));
                        String md5 = "";
                        if (gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo() != null) {
                            md5 = gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo().getMd5();
                        }
                        if (!TextUtils.isEmpty(md5)) {
                            ((ConcurrentHashMap) this.LIZLLL).put(md5, gResourceDownloadFinishInfoLJIILLIIL);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.gf", "ugares4i", "java/lang/Throwable", ProfileManager.VERSION);
                    if (GameCenterLog.LIZ) {
                        Log.getStackTraceString(th);
                    }
                }
            } else {
                return;
            }
        }
        for (String str2 : ((ConcurrentHashMap) this.LIZLLL).keySet()) {
            GResourceDownloadFinishInfo gResourceDownloadFinishInfo = (GResourceDownloadFinishInfo) ((ConcurrentHashMap) this.LIZLLL).get(str2);
            if (str2.equals(str) && gResourceDownloadFinishInfo != null && i != gResourceDownloadFinishInfo.getDownloadStatus()) {
                int downloadStatus = gResourceDownloadFinishInfo.getDownloadStatus();
                if (downloadShortInfo != null && (jSONObject = downloadShortInfo.extra) != null && downloadStatus == -2 && i == 4) {
                    C11P1.LIZ(downloadShortInfo.failStatus, "pre_click_continue", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                gResourceDownloadFinishInfo.setDownloadStatus(i);
                ((ConcurrentHashMap) this.LIZLLL).put(str, gResourceDownloadFinishInfo);
                C11NH.LIZLLL(str, LJ(gResourceDownloadFinishInfo));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x01c3, code lost:
    
        r13 = new java.util.ArrayList();
        r13.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01cc, code lost:
    
        if (r14 != (-3)) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01da, code lost:
    
        if (((java.lang.Boolean) LJIILJJIL(r15, r13).first).booleanValue() == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0200, code lost:
    
        LIZ(r1, r22, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0208, code lost:
    
        if (r23 != 2) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x020a, code lost:
    
        r4 = LJIIJJI(r4);
        r3 = new com.ss.android.download.api.model.DownloadShortInfo();
        r3.fileName = "";
        r3.realPercent = 0;
        r3.failStatus = 1;
        LJIIL(r4, r3, -1);
        X.C11P1.LIZ(1, "pre_fail_start", com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r21));
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0226, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0227, code lost:
    
        return false;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(org.json.JSONObject r21, X.InterfaceC19528811Lv r22, int r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536311Os.LIZJ(org.json.JSONObject, X.11Lv, int):boolean");
    }

    public final void LJIIZILJ(String str, JSONObject jSONObject, int i, InterfaceC19528811Lv interfaceC19528811Lv) {
        AdDownloadModel adDownloadModelLIZLLL = (AdDownloadModel) ((ConcurrentHashMap) this.LIZJ).get(str);
        if (adDownloadModelLIZLLL == null && (adDownloadModelLIZLLL = LIZLLL(jSONObject)) != null) {
            ((ConcurrentHashMap) this.LIZJ).put(str, adDownloadModelLIZLLL);
        }
        TTDownloader.inst(C11NB.LIZ()).bind(hashCode(), LJIIIZ(i, interfaceC19528811Lv, str), adDownloadModelLIZLLL);
    }
}
