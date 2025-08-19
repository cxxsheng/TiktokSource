package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.order.OrderConstant$RESERVE_TYPE;
import com.bytedance.gamecenter.base.order.OrderConstant$TAG;
import com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo;
import com.bytedance.gamecenter.base.order.preres.GResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OV {
    public static final Map<String, C11OP> LIZ = new ConcurrentHashMap();

    public static Map<String, C11OP> LIZIZ() {
        if (!C19533711Ns.LJII()) {
            return null;
        }
        ((ConcurrentHashMap) LIZ).clear();
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0).getAll();
        if (all == null) {
            return null;
        }
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            C11OP c11opLIZIZ = C11OP.LIZIZ(String.valueOf(it.next().getValue()));
            ((ConcurrentHashMap) LIZ).put(c11opLIZIZ.getKey(), c11opLIZIZ);
        }
        return LIZ;
    }

    public static void LIZLLL(C11OP c11op) {
        if (c11op == null) {
            return;
        }
        KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_fail_report_count", 0).edit().remove(c11op.getKey()).apply();
    }

    public static int LIZJ(C11OP c11op) {
        if (c11op == null) {
            return 0;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_fail_report_count", 0);
        int i = sharedPreferences.getInt(c11op.getKey(), 0) + 1;
        sharedPreferences.edit().putInt(c11op.getKey(), i).apply();
        return i;
    }

    public static void LJIILIIL(C11OP c11op) {
        if (c11op != null && c11op.downloadModel != null) {
            String strLIZJ = c11op.LIZJ();
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setClickButtonTag(strLIZJ);
            builder.setClickItemTag(strLIZJ);
            builder.setIsEnableV3Event(c11op.eventV3);
            builder.setIsEnableClickEvent(false);
            AdDownloadEventConfig adDownloadEventConfigBuild = builder.build();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "success");
                jSONObject.put("order_rank", LIZJ(c11op));
                jSONObject.put("unified_game_id", c11op.orderId);
                jSONObject.put("trigger", c11op.LJFF);
                LIZ(c11op, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap", "senorddowsue", "java/lang/Exception", ProfileManager.VERSION);
            }
            AdEventHandler.getInstance().sendEvent(strLIZJ, "auto_download_start_fail", jSONObject, c11op.downloadModel, adDownloadEventConfigBuild, new AdDownloadController.Builder().build());
            LIZLLL(c11op);
        }
    }

    public static void LIZ(C11OP c11op, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null && c11op != null) {
            try {
                String str = c11op.LIZLLL;
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.putOpt("game_name", str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap", "apbas3p", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
            }
        }
    }

    public static void LJ(JSONObject jSONObject, boolean z) {
        Map<String, C11OP> mapLIZIZ;
        if (((!z && (mapLIZIZ = LIZ) != null && !((ConcurrentHashMap) mapLIZIZ).isEmpty()) || (mapLIZIZ = LIZIZ()) != null) && !mapLIZIZ.isEmpty()) {
            Iterator<Map.Entry<String, C11OP>> it = mapLIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                C11OP c11opLIZIZ = C11OP.LIZIZ(String.valueOf(it.next().getValue()));
                if (!c11opLIZIZ.LJ()) {
                    return;
                } else {
                    LJI(c11opLIZIZ, jSONObject);
                }
            }
        }
    }

    public static void LJI(C11OP c11op, JSONObject jSONObject) {
        String strLIZJ;
        if (C19533711Ns.LJII()) {
            if (c11op != null) {
                if (c11op.LJ()) {
                    strLIZJ = c11op.LIZJ();
                } else {
                    return;
                }
            } else {
                strLIZJ = "order_download";
            }
            AdDownloadModel adDownloadModelBuild = new AdDownloadModel.Builder().build();
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setClickButtonTag(strLIZJ);
            builder.setClickItemTag(strLIZJ);
            builder.setIsEnableV3Event(true);
            builder.setIsEnableClickEvent(false);
            AdDownloadEventConfig adDownloadEventConfigBuild = builder.build();
            if (c11op != null) {
                try {
                    AdDownloadModel adDownloadModel = c11op.downloadModel;
                    if (adDownloadModel != null) {
                        adDownloadModelBuild = adDownloadModel;
                    }
                    jSONObject.put("unified_game_id", c11op.orderId);
                    LIZ(c11op, jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap", "senorddowbeqe", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return;
                }
            }
            AdEventHandler.getInstance().sendEvent(strLIZJ, "order_download_before_query", jSONObject, adDownloadModelBuild, adDownloadEventConfigBuild, new AdDownloadController.Builder().build());
        }
    }

    public static void LJIILJJIL(JSONObject jSONObject, boolean z) {
        Map<String, C11OP> mapLIZIZ;
        JSONObject jSONObject2;
        if (((!z && (mapLIZIZ = LIZ) != null && !((ConcurrentHashMap) mapLIZIZ).isEmpty()) || (mapLIZIZ = LIZIZ()) != null) && !mapLIZIZ.isEmpty()) {
            try {
                Iterator<Map.Entry<String, C11OP>> it = mapLIZIZ.entrySet().iterator();
                while (it.hasNext()) {
                    C11OP c11opLIZIZ = C11OP.LIZIZ(String.valueOf(it.next().getValue()));
                    if (c11opLIZIZ.LJ()) {
                        try {
                            jSONObject2 = jSONObject;
                            jSONObject2.putOpt("unified_game_id", c11opLIZIZ.orderId);
                            LIZ(c11opLIZIZ, jSONObject2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap", "senordste", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        String strLIZJ = c11opLIZIZ.LIZJ();
                        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
                        builder.setClickButtonTag(strLIZJ);
                        builder.setClickItemTag(strLIZJ);
                        builder.setIsEnableV3Event(true);
                        builder.setIsEnableClickEvent(false);
                        AdEventHandler.getInstance().sendEvent(strLIZJ, "auto_download_start", jSONObject2, c11opLIZIZ.downloadModel, builder.build(), new AdDownloadController.Builder().build());
                    } else {
                        return;
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.gam1.ba.ord.gap", "senordste", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("throwable:");
                sb.append(th2.getMessage());
                StringBuilderCache.release(sb);
            }
        }
    }

    public static void LJII(C11OY c11oy, C11OP c11op, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("download_status", Integer.valueOf(i));
            if (c11op != null && c11op.LJ()) {
                jSONObject.put("unified_game_id", c11op.orderId);
                jSONObject.put("trigger", c11op.LJFF);
                LIZ(c11op, jSONObject);
            }
            LJIIIIZZ(c11oy, "order_download_check", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap", "senorddowche", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIIIZZ(C11OY c11oy, String str, JSONObject jSONObject) {
        String tag;
        if (c11oy.LJFF != null) {
            AdEventHandler adEventHandler = AdEventHandler.getInstance();
            if (c11oy.LJ()) {
                tag = OrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
            } else {
                tag = "order_download";
            }
            adEventHandler.sendEvent(tag, str, jSONObject, c11oy.LJFF, c11oy.LJI, new AdDownloadController.Builder().build());
        }
    }

    public static void LJIIL(C11OP c11op, int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("order_status", Integer.valueOf(i));
            jSONObject.putOpt("fail_msg", str);
            if (c11op != null && c11op.LJ()) {
                jSONObject.put("unified_game_id", c11op.orderId);
                jSONObject.put("trigger", c11op.LJFF);
            }
            LJIIIZ(c11op, "order_download_query_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap", "senorddowqrese", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJFF(String str, JSONObject jSONObject, AdDownloadModel adDownloadModel) {
        String tag;
        String str2;
        AdDownloadModel adDownloadModelBuild = adDownloadModel;
        if (jSONObject.optInt("reserve_type", OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) == OrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
            tag = OrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
        } else {
            tag = "order_download";
        }
        if (adDownloadModelBuild == null) {
            AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
            builder.setIsAd(false);
            adDownloadModelBuild = builder.build();
        }
        AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
        builder2.setClickButtonTag(tag);
        builder2.setClickItemTag(tag);
        builder2.setIsEnableV3Event(true);
        builder2.setIsEnableClickEvent(false);
        AdDownloadEventConfig adDownloadEventConfigBuild = builder2.build();
        try {
            DeviceBandwidthSampler.updateNetworkStatus();
            if (DeviceBandwidthSampler.isWifi()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            jSONObject.put("is_wifi", str2);
            AdEventHandler.getInstance().sendEvent(tag, str, jSONObject, adDownloadModelBuild, adDownloadEventConfigBuild, new AdDownloadController.Builder().build());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap", "sencome", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIIZ(C11OP c11op, String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (c11op != null && c11op.downloadModel != null) {
            if (jSONObject == null) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = jSONObject;
            }
            try {
                if (c11op.LJ()) {
                    jSONObject2.put("unified_game_id", c11op.orderId);
                    jSONObject2.put("trigger", c11op.LJFF);
                    LIZ(c11op, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap", "senorddowe", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strLIZJ = c11op.LIZJ();
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setClickButtonTag(strLIZJ);
            builder.setClickItemTag(strLIZJ);
            builder.setIsEnableV3Event(c11op.eventV3);
            builder.setIsEnableClickEvent(false);
            AdEventHandler.getInstance().sendEvent(strLIZJ, str, jSONObject2, c11op.downloadModel, builder.build(), new AdDownloadController.Builder().build());
        }
    }

    public static void LJIIJJI(C11OY c11oy, C11OP c11op, int i) {
        GResourceDownloadInfo gResourceDownloadInfo;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("order_status", Integer.valueOf(i));
            if (c11op != null && c11op.LJ()) {
                jSONObject.put("unified_game_id", c11op.orderId);
                jSONObject.put("trigger", c11op.LJFF);
                LIZ(c11op, jSONObject);
                GResourceInfo gResourceInfo = c11oy.LJIIJ;
                if (gResourceInfo != null) {
                    jSONObject.put("res_state", gResourceInfo.getResourceStatus());
                    jSONObject.put("res_online_time", gResourceInfo.getResourceOnlineTime());
                    List<GResourceDownloadInfo> downloadList = gResourceInfo.getDownloadList();
                    if (downloadList != null && !downloadList.isEmpty() && (gResourceDownloadInfo = downloadList.get(0)) != null) {
                        jSONObject.put("res_md5", gResourceDownloadInfo.getMd5());
                        jSONObject.put("res_download_url", gResourceDownloadInfo.getDownloadUrl());
                        jSONObject.put("res_pkg", gResourceDownloadInfo.getPkgFileName());
                        jSONObject.put("res_size", gResourceDownloadInfo.getSize());
                    }
                }
            }
            LJIIIIZZ(c11oy, "order_download_query_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap", "senorddowqrese", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIJ(int i, C11OP c11op, String str, boolean z) {
        if (c11op != null && c11op.downloadModel != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "fail");
                jSONObject.put("order_rank", LIZJ(c11op));
                jSONObject.put("fail_reason", i);
                jSONObject.put("fail_msg", str);
                jSONObject.put("unified_game_id", c11op.orderId);
                jSONObject.put("trigger", c11op.LJFF);
                LIZ(c11op, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap", "senorddowfae", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strLIZJ = c11op.LIZJ();
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setClickButtonTag(strLIZJ);
            builder.setClickItemTag(strLIZJ);
            builder.setIsEnableV3Event(c11op.eventV3);
            builder.setIsEnableClickEvent(false);
            AdEventHandler.getInstance().sendEvent(strLIZJ, "auto_download_start_fail", jSONObject, c11op.downloadModel, builder.build(), new AdDownloadController.Builder().build());
            if (z) {
                LIZLLL(c11op);
            }
        }
    }
}
