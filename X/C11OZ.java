package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GAppOrderDownloader;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.addownload.model.OrderItem;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OZ {
    public final C11N1 LIZ;

    public final void LIZLLL() {
        C11N1 c11n1 = this.LIZ;
        c11n1.LJ();
        c11n1.LJ.removeDownloadCompletedListener(c11n1);
        ((HashMap) c11n1.LIZIZ).clear();
        ((ConcurrentHashMap) c11n1.LIZJ).clear();
        ((HashMap) c11n1.LIZLLL).clear();
    }

    public C11OZ(Context context) {
        this.LIZ = new C11N1(context, true, null);
    }

    public final void LJ(Context context) {
        C11N1 c11n1 = this.LIZ;
        for (Map.Entry entry : ((HashMap) c11n1.LIZIZ).entrySet()) {
            if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null) {
                try {
                    Map map = (Map) ((ConcurrentHashMap) c11n1.LIZJ).get(entry.getKey());
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Integer) it.next()).intValue();
                        c11n1.LJ.bind(C11N1.LIZ(context), iIntValue, (DownloadStatusChangeListener) map.get(Integer.valueOf(iIntValue)), (DownloadModel) entry.getValue());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gam1.ba.gap1", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public C11OZ(Context context, C11N4 c11n4) {
        this.LIZ = new C11N1(context, false, c11n4);
    }

    public final void LIZ(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        boolean z = true;
        JSONObject jSONObjectLIZJ = LIZJ(context, jSONObject, true);
        C11P3 c11p3 = new C11P3();
        c11p3.LIZ(jSONObjectLIZJ);
        AdDownloadModel adDownloadModelLIZ = C11P2.LIZ(context, c11p3);
        C11N1 c11n1 = this.LIZ;
        c11n1.getClass();
        if (adDownloadModelLIZ != null && jSONObjectLIZJ != null) {
            ((HashMap) c11n1.LIZLLL).put(adDownloadModelLIZ.getDownloadUrl(), jSONObjectLIZJ);
            if (jSONObjectLIZJ.optInt("force", 0) != 1) {
                z = false;
            }
            c11n1.LJ.cancel(adDownloadModelLIZ.getDownloadUrl(), z);
        }
    }

    public final boolean LJFF(Context context, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("order_id");
        String strOptString2 = jSONObject.optString("order_url");
        C11P3 c11p3 = new C11P3();
        c11p3.LIZ(jSONObject.optJSONObject("download_model"));
        AdDownloadModel adDownloadModelLIZ = C11P2.LIZ(context, c11p3);
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty("game") || TextUtils.isEmpty(strOptString2) || adDownloadModelLIZ == null) {
            return false;
        }
        OrderItem orderItem = new OrderItem();
        orderItem.orderId = strOptString;
        orderItem.bizType = "game";
        orderItem.orderUrl = strOptString2;
        orderItem.eventV3 = c11p3.LJJIFFI;
        orderItem.downloadModel = adDownloadModelLIZ;
        C11N1 c11n1 = this.LIZ;
        c11n1.getClass();
        if (GameCenterBase.LJIIIIZZ().LJI().optInt("order_download_mode", 1) == 0) {
            c11n1.LJ.getOrderDownloader().addOrder(orderItem);
            return true;
        }
        GAppOrderDownloader.getInstance().LIZ(orderItem);
        return true;
    }

    public final void LJII(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectLIZJ = LIZJ(context, jSONObject, false);
        C11P3 c11p3 = new C11P3();
        c11p3.LIZ(jSONObjectLIZJ);
        AdDownloadModel adDownloadModelLIZ = C11P2.LIZ(context, c11p3);
        C11N1 c11n1 = this.LIZ;
        if (adDownloadModelLIZ == null) {
            c11n1.getClass();
            return;
        }
        int iOptInt = jSONObjectLIZJ.optInt("token", c11n1.LJFF);
        if (iOptInt == 0) {
            iOptInt = c11n1.LJFF;
        }
        c11n1.LJ.unbind(adDownloadModelLIZ.getDownloadUrl(), iOptInt);
        Map map = (Map) ((ConcurrentHashMap) c11n1.LIZJ).get(adDownloadModelLIZ.getDownloadUrl());
        if (map != null) {
            map.remove(Integer.valueOf(iOptInt));
            if (map.isEmpty()) {
                ((HashMap) c11n1.LIZIZ).remove(adDownloadModelLIZ.getDownloadUrl());
                ((ConcurrentHashMap) c11n1.LIZJ).remove(adDownloadModelLIZ.getDownloadUrl());
            }
        }
        if (!c11n1.LJII) {
            return;
        }
        GameCenterBase.LJIIIIZZ().getClass();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r16, org.json.JSONObject r17) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11OZ.LIZIZ(android.content.Context, org.json.JSONObject):void");
    }

    public static JSONObject LIZJ(Context context, JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectLJI;
        SharedPreferences sharedPreferences;
        Map<String, ?> all;
        Object value;
        int i;
        int iOptInt;
        DownloadInfo downloadInfo;
        int i2;
        int iOptInt2;
        try {
            jSONObjectLJI = GameCenterBase.LJIIIIZZ().LJI();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.gap2", "hp", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (jSONObjectLJI.optInt("enable_task_group", 1) == 0) {
            return jSONObject;
        }
        String strOptString = jSONObject.optString("task_group");
        if (TextUtils.isEmpty(strOptString) || (all = (sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0)).getAll()) == null) {
            return jSONObject;
        }
        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_group_info", 0);
        SharedPreferences sharedPreferences3 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_use_new_downloader", 0);
        SharedPreferences sharedPreferences4 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_info_key_url", 0);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                String string = sharedPreferences4.getString(key, "");
                if (!TextUtils.isEmpty(string)) {
                    key = string;
                }
                String string2 = sharedPreferences2.getString(key, "");
                if (!TextUtils.isEmpty(string2) && TextUtils.equals(string2, strOptString) && (value = entry.getValue()) != null) {
                    JSONObject jSONObject2 = new JSONObject(value.toString());
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("raw_data");
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_settings");
                    if (jSONObjectOptJSONObject2 != null) {
                        i = 1;
                        iOptInt = jSONObjectOptJSONObject2.optInt("check_task_group_expire", 1);
                    } else {
                        i = 1;
                        iOptInt = 1;
                    }
                    if (iOptInt == i) {
                        if (System.currentTimeMillis() - jSONObject2.optLong("time_stamp") > jSONObjectLJI.optInt("task_group_valid_hour", 24) * 60 * 60 * 1000) {
                            sharedPreferences.edit().putString(C0HJ7.LIZ(key), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).apply();
                            sharedPreferences.getAll();
                            sharedPreferences2.edit().remove(key).apply();
                            sharedPreferences3.edit().remove(key).apply();
                        }
                    }
                    List<DownloadInfo> downloadInfoList = Downloader.getInstance(context).getDownloadInfoList(key);
                    if (!downloadInfoList.isEmpty()) {
                        downloadInfo = downloadInfoList.get(0);
                    } else {
                        downloadInfo = null;
                    }
                    if (downloadInfo == null) {
                        continue;
                    } else {
                        if (C11QG.LIZ(context, jSONObject, downloadInfo)) {
                            if (jSONObjectOptJSONObject2 != null) {
                                i2 = 1;
                                iOptInt2 = jSONObjectOptJSONObject2.optInt("download_finish_clear_task_group", 1);
                            } else {
                                i2 = 1;
                                iOptInt2 = 1;
                            }
                            if (iOptInt2 == i2) {
                                sharedPreferences.edit().putString(C0HJ7.LIZ(key), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).apply();
                                sharedPreferences.getAll();
                                sharedPreferences2.edit().remove(key).apply();
                                sharedPreferences3.edit().remove(key).apply();
                            }
                        }
                        if (jSONObjectLJI.optInt("task_group_apk_not_exist", 1) == 1 && downloadInfo.getCurBytes() != 0 && downloadInfo.getCurBytes() == downloadInfo.getTotalBytes() && !DownloadUtils.isFileDownloaded(downloadInfo)) {
                            sharedPreferences.edit().putString(C0HJ7.LIZ(key), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).apply();
                            sharedPreferences.getAll();
                            sharedPreferences2.edit().remove(key).apply();
                            sharedPreferences3.edit().remove(key).apply();
                        } else {
                            if (z) {
                                jSONObjectOptJSONObject.put("need_wifi", jSONObject.optInt("need_wifi", jSONObjectOptJSONObject.optInt("need_wifi")));
                                jSONObjectOptJSONObject.put("force", jSONObject.optInt("force", jSONObjectOptJSONObject.optInt("force")));
                                jSONObjectOptJSONObject.put("start_toast", jSONObject.optString("start_toast", jSONObjectOptJSONObject.optString("start_toast")));
                                jSONObjectOptJSONObject.put("throttle_net_speed", jSONObject.optLong("throttle_net_speed", jSONObjectOptJSONObject.optLong("throttle_net_speed")));
                                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("download_settings");
                                if (jSONObjectOptJSONObject3 != null) {
                                    jSONObjectOptJSONObject.put("download_settings", jSONObjectOptJSONObject3);
                                }
                                jSONObjectOptJSONObject.put("auto_install", jSONObject.optInt("auto_install", jSONObjectOptJSONObject.optInt("auto_install", 1)));
                            }
                            if (jSONObject.has("token") || jSONObjectOptJSONObject.has("token")) {
                                jSONObjectOptJSONObject.put("token", jSONObject.optInt("token", 0));
                            }
                            String strOptString2 = jSONObject.optString("enter_from", "");
                            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA).optJSONObject("fresh_extra");
                            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                            if (jSONObjectOptJSONObject5 == null) {
                                jSONObjectOptJSONObject5 = new JSONObject();
                            }
                            jSONObjectOptJSONObject5.put("enter_from", strOptString2);
                            jSONObjectOptJSONObject5.put("fresh_extra", jSONObjectOptJSONObject4);
                            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("dygame_info");
                            if (jSONObjectOptJSONObject6 == null) {
                                jSONObjectOptJSONObject6 = new JSONObject();
                            }
                            jSONObjectOptJSONObject6.put("enter_from", strOptString2);
                            jSONObjectOptJSONObject6.put("fresh_extra", jSONObjectOptJSONObject4);
                            jSONObjectOptJSONObject5.put("dygame_info", jSONObjectOptJSONObject6);
                            jSONObjectOptJSONObject.put(MiPushMessage.KEY_EXTRA, jSONObjectOptJSONObject5);
                            if (jSONObject.has("open_url")) {
                                jSONObjectOptJSONObject.put("open_url", jSONObject.optString("open_url", ""));
                            }
                            return jSONObjectOptJSONObject;
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    public final void LJI(Context context, JSONObject jSONObject, InterfaceC19528811Lv interfaceC19528811Lv, boolean z) {
        C11M4 c11m4;
        if (context != null && jSONObject != null) {
            JSONObject jSONObjectLIZJ = LIZJ(context, jSONObject, false);
            C11P3 c11p3 = new C11P3();
            c11p3.LIZ(jSONObjectLIZJ);
            AdDownloadModel adDownloadModelLIZ = C11P2.LIZ(context, c11p3);
            C11N1 c11n1 = this.LIZ;
            c11n1.getClass();
            if (adDownloadModelLIZ != null) {
                AdDownloadModel adDownloadModel = (AdDownloadModel) ((HashMap) c11n1.LIZIZ).get(adDownloadModelLIZ.getDownloadUrl());
                if (adDownloadModel == null) {
                    ((HashMap) c11n1.LIZIZ).put(adDownloadModelLIZ.getDownloadUrl(), adDownloadModelLIZ);
                }
                C11N1.LJII(context, c11p3, adDownloadModelLIZ, adDownloadModel);
                if (c11n1.LJIIIZ) {
                    c11m4 = new C11M4(c11n1, adDownloadModelLIZ, interfaceC19528811Lv, jSONObjectLIZJ, z);
                } else {
                    c11m4 = new C11M4(c11n1, adDownloadModelLIZ, new C19538011Pj(jSONObjectLIZJ, adDownloadModelLIZ, c11n1.LIZ), jSONObjectLIZJ, z);
                }
                if (c11n1.LJII) {
                    GameCenterBase.LJIIIIZZ().getClass();
                }
                int iOptInt = jSONObjectLIZJ.optInt("token", c11n1.LJFF);
                if (iOptInt == 0) {
                    iOptInt = c11n1.LJFF;
                }
                c11n1.LJ.bind((Context) C11N1.LIZ(context), iOptInt, (DownloadStatusChangeListenerForInstall) c11m4, (DownloadModel) adDownloadModelLIZ);
                Map concurrentHashMap = (Map) ((ConcurrentHashMap) c11n1.LIZJ).get(adDownloadModelLIZ.getDownloadUrl());
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap();
                }
                concurrentHashMap.put(Integer.valueOf(iOptInt), c11m4);
                ((ConcurrentHashMap) c11n1.LIZJ).put(adDownloadModelLIZ.getDownloadUrl(), concurrentHashMap);
            }
        }
    }
}
