package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceInfo;
import com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$RESERVE_TYPE;
import com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$TAG;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameCustomOrderItem;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OW {
    public static final Map<String, GameCustomOrderItem> LIZ = new ConcurrentHashMap();

    public static Map<String, GameCustomOrderItem> LIZIZ() {
        if (!C19533811Nt.LJIIIIZZ()) {
            C11LO.LIZ("OrderTrigger", "预约链路埋点上报关闭");
            return null;
        }
        ((ConcurrentHashMap) LIZ).clear();
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_download", 0).getAll();
        if (all == null) {
            return null;
        }
        C11LO.LIZ("OrderTrigger", "orderMap != null 预约用户，应该上报");
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            GameCustomOrderItem gameCustomOrderItemLIZIZ = GameCustomOrderItem.LIZIZ(String.valueOf(it.next().getValue()));
            ((ConcurrentHashMap) LIZ).put(gameCustomOrderItemLIZIZ.LIZ(), gameCustomOrderItemLIZIZ);
        }
        return LIZ;
    }

    public static void LIZLLL(GameCustomOrderItem gameCustomOrderItem) {
        if (gameCustomOrderItem == null) {
            return;
        }
        KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_fail_report_count", 0).edit().remove(gameCustomOrderItem.LIZ()).apply();
    }

    public static int LIZJ(GameCustomOrderItem gameCustomOrderItem) {
        if (gameCustomOrderItem == null) {
            return 0;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_fail_report_count", 0);
        int i = sharedPreferences.getInt(gameCustomOrderItem.LIZ(), 0) + 1;
        sharedPreferences.edit().putInt(gameCustomOrderItem.LIZ(), i).apply();
        return i;
    }

    public static void LJI(C11UI c11ui) {
        JSONObject jSONObject;
        String tag;
        if (c11ui != null && (jSONObject = c11ui.LJIIIZ) != null && jSONObject.optInt("from_order") == 1) {
            if (jSONObject.optInt("reserve_type", GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) == GameOrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
                tag = GameOrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
            } else {
                tag = "order_download";
            }
            C11XF c11xf = new C11PC().LIZ;
            c11xf.LIZ = tag;
            c11xf.LIZIZ = tag;
            c11xf.LJIIJ = true;
            c11xf.LJIIIZ = false;
            JSONObject jSONObject2 = new JSONObject();
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ(tag, "game_create_ad_download_module", jSONObject2, c11ui, c11xf, c11xe);
        }
    }

    public static void LJIILJJIL(GameCustomOrderItem gameCustomOrderItem) throws JSONException {
        if (gameCustomOrderItem != null && gameCustomOrderItem.LJI != null) {
            String strLIZJ = gameCustomOrderItem.LIZJ();
            C11XF c11xf = new C11PC().LIZ;
            c11xf.LIZ = strLIZJ;
            c11xf.LIZIZ = strLIZJ;
            c11xf.LJIIJ = gameCustomOrderItem.LJFF;
            c11xf.LJIIIZ = false;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "success");
                jSONObject.put("order_rank", LIZJ(gameCustomOrderItem));
                jSONObject.put("unified_game_id", gameCustomOrderItem.LIZJ);
                jSONObject.put("trigger", gameCustomOrderItem.LJIILIIL);
                LIZ(gameCustomOrderItem, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senorddowsue", "java/lang/Exception", ProfileManager.VERSION);
            }
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            C11UI c11ui = gameCustomOrderItem.LJI;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ(strLIZJ, "auto_download_start_fail", jSONObject, c11ui, c11xf, c11xe);
            LIZLLL(gameCustomOrderItem);
        }
    }

    public static void LIZ(GameCustomOrderItem gameCustomOrderItem, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null && gameCustomOrderItem != null) {
            try {
                String str = gameCustomOrderItem.LJIIJJI;
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.putOpt("game_name", str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "apbas3p", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZIZ("OrderTrigger", "appendBasicParams exception e = " + e, null);
            }
        }
    }

    public static void LJ(JSONObject jSONObject, boolean z) {
        Map<String, GameCustomOrderItem> mapLIZIZ;
        if (((!z && (mapLIZIZ = LIZ) != null && !((ConcurrentHashMap) mapLIZIZ).isEmpty()) || (mapLIZIZ = LIZIZ()) != null) && !mapLIZIZ.isEmpty()) {
            Iterator<Map.Entry<String, GameCustomOrderItem>> it = mapLIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                GameCustomOrderItem gameCustomOrderItemLIZIZ = GameCustomOrderItem.LIZIZ(String.valueOf(it.next().getValue()));
                if (!gameCustomOrderItemLIZIZ.LJ()) {
                    C11LO.LIZ("OrderTrigger", "not live union return ");
                    return;
                }
                LJII(gameCustomOrderItemLIZIZ, jSONObject);
            }
        }
    }

    public static void LJII(GameCustomOrderItem gameCustomOrderItem, JSONObject jSONObject) {
        String strLIZJ;
        if (C19533811Nt.LJIIIIZZ()) {
            if (gameCustomOrderItem != null) {
                if (gameCustomOrderItem.LJ()) {
                    strLIZJ = gameCustomOrderItem.LIZJ();
                }
            } else {
                strLIZJ = "order_download";
            }
            C11UI c11ui = new C11P8().LIZ;
            C11XF c11xf = new C11PC().LIZ;
            c11xf.LIZ = strLIZJ;
            c11xf.LIZIZ = strLIZJ;
            c11xf.LJIIJ = true;
            c11xf.LJIIIZ = false;
            if (gameCustomOrderItem != null) {
                try {
                    C11UI c11ui2 = gameCustomOrderItem.LJI;
                    if (c11ui2 != null) {
                        c11ui = c11ui2;
                    }
                    jSONObject.put("unified_game_id", gameCustomOrderItem.LIZJ);
                    LIZ(gameCustomOrderItem, jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senorddowbeqe", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return;
                }
            }
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ(strLIZJ, "order_download_before_query", jSONObject, c11ui, c11xf, c11xe);
            return;
        }
        C11LO.LIZ("OrderTrigger", "预约链路埋点上报关闭");
    }

    public static void LJIILL(JSONObject jSONObject, boolean z) {
        Map<String, GameCustomOrderItem> mapLIZIZ;
        Iterator<Map.Entry<String, GameCustomOrderItem>> it;
        JSONObject jSONObject2;
        if (((!z && (mapLIZIZ = LIZ) != null && !((ConcurrentHashMap) mapLIZIZ).isEmpty()) || (mapLIZIZ = LIZIZ()) != null) && !mapLIZIZ.isEmpty()) {
            try {
                it = mapLIZIZ.entrySet().iterator();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senordste", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("throwable:");
                sb.append(th.getMessage());
                C11LO.LIZIZ("OrderTrigger", StringBuilderCache.release(sb), null);
                return;
            }
            while (it.hasNext()) {
                GameCustomOrderItem gameCustomOrderItemLIZIZ = GameCustomOrderItem.LIZIZ(String.valueOf(it.next().getValue()));
                if (!gameCustomOrderItemLIZIZ.LJ()) {
                    C11LO.LIZ("OrderTrigger", "not live union return ");
                    return;
                }
                try {
                    jSONObject2 = jSONObject;
                    jSONObject2.putOpt("unified_game_id", gameCustomOrderItemLIZIZ.LIZJ);
                    LIZ(gameCustomOrderItemLIZIZ, jSONObject2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senordste", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                String strLIZJ = gameCustomOrderItemLIZIZ.LIZJ();
                C11XF c11xf = new C11PC().LIZ;
                c11xf.LIZ = strLIZJ;
                c11xf.LIZIZ = strLIZJ;
                c11xf.LJIIJ = true;
                c11xf.LJIIIZ = false;
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11UI c11ui = gameCustomOrderItemLIZIZ.LJI;
                C11XE c11xe = new C11PB().LIZ;
                adEventHandler.getClass();
                AdEventHandler.LJIIJ(strLIZJ, "auto_download_start", jSONObject2, c11ui, c11xf, c11xe);
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senordste", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("throwable:");
                sb2.append(th.getMessage());
                C11LO.LIZIZ("OrderTrigger", StringBuilderCache.release(sb2), null);
                return;
            }
        }
    }

    public static void LJIIJ(C11OX c11ox, String str, JSONObject jSONObject) {
        if (c11ox.LJFF != null) {
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            String strLIZJ = c11ox.LIZJ();
            C11UI c11ui = c11ox.LJFF;
            C11XF c11xf = c11ox.LJI;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ(strLIZJ, str, jSONObject, c11ui, c11xf, c11xe);
        }
    }

    public static void LJIIIIZZ(C11OX c11ox, GameCustomOrderItem gameCustomOrderItem, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("download_status", Integer.valueOf(i));
            if (gameCustomOrderItem != null && gameCustomOrderItem.LJ()) {
                jSONObject.put("unified_game_id", gameCustomOrderItem.LIZJ);
                jSONObject.put("trigger", gameCustomOrderItem.LJIILIIL);
                LIZ(gameCustomOrderItem, jSONObject);
            }
            LJIIJ(c11ox, "order_download_check", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senorddowche", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIL(GameCustomOrderItem gameCustomOrderItem, int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("order_status", Integer.valueOf(i));
            jSONObject.putOpt("fail_msg", str);
            if (gameCustomOrderItem != null && gameCustomOrderItem.LJ()) {
                jSONObject.put("unified_game_id", gameCustomOrderItem.LIZJ);
                jSONObject.put("trigger", gameCustomOrderItem.LJIILIIL);
            }
            LJIIIZ(gameCustomOrderItem, "order_download_query_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senorddowqrese", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJFF(String str, JSONObject jSONObject, C11UI c11ui) {
        String tag;
        String str2;
        C11UI c11ui2 = c11ui;
        if (jSONObject.optInt("reserve_type", GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) == GameOrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
            tag = GameOrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
        } else {
            tag = "order_download";
        }
        if (c11ui2 == null) {
            c11ui2 = new C11P8().LIZ;
        }
        C11XF c11xf = new C11PC().LIZ;
        c11xf.LIZ = tag;
        c11xf.LIZIZ = tag;
        c11xf.LJIIJ = true;
        c11xf.LJIIIZ = false;
        try {
            DeviceBandwidthSampler.updateNetworkStatus();
            if (DeviceBandwidthSampler.isWifi()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            jSONObject.put("is_wifi", str2);
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ(tag, str, jSONObject, c11ui2, c11xf, c11xe);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "sencome", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIIZ(GameCustomOrderItem gameCustomOrderItem, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        if (gameCustomOrderItem != null && gameCustomOrderItem.LJI != null) {
            if (jSONObject == null) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = jSONObject;
            }
            try {
                if (gameCustomOrderItem.LJ()) {
                    jSONObject2.put("unified_game_id", gameCustomOrderItem.LIZJ);
                    jSONObject2.put("trigger", gameCustomOrderItem.LJIILIIL);
                    LIZ(gameCustomOrderItem, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senorddowe", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strLIZJ = gameCustomOrderItem.LIZJ();
            C11XF c11xf = new C11PC().LIZ;
            c11xf.LIZ = strLIZJ;
            c11xf.LIZIZ = strLIZJ;
            c11xf.LJIIJ = gameCustomOrderItem.LJFF;
            c11xf.LJIIIZ = false;
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            C11UI c11ui = gameCustomOrderItem.LJI;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ(strLIZJ, str, jSONObject2, c11ui, c11xf, c11xe);
        }
    }

    public static void LJIILIIL(C11OX c11ox, GameCustomOrderItem gameCustomOrderItem, int i) {
        GResourceDownloadInfo gResourceDownloadInfo;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("order_status", Integer.valueOf(i));
            if (gameCustomOrderItem != null && gameCustomOrderItem.LJ()) {
                jSONObject.put("unified_game_id", gameCustomOrderItem.LIZJ);
                jSONObject.put("trigger", gameCustomOrderItem.LJIILIIL);
                LIZ(gameCustomOrderItem, jSONObject);
                GResourceInfo gResourceInfo = c11ox.LJIIJ;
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
            LJIIJ(c11ox, "order_download_query_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senorddowqrese", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIJJI(GameCustomOrderItem gameCustomOrderItem, int i, String str, boolean z) throws JSONException {
        if (gameCustomOrderItem != null && gameCustomOrderItem.LJI != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "fail");
                jSONObject.put("order_rank", LIZJ(gameCustomOrderItem));
                jSONObject.put("fail_reason", i);
                jSONObject.put("fail_msg", str);
                jSONObject.put("unified_game_id", gameCustomOrderItem.LIZJ);
                jSONObject.put("trigger", gameCustomOrderItem.LJIILIIL);
                LIZ(gameCustomOrderItem, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senorddowfae", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strLIZJ = gameCustomOrderItem.LIZJ();
            C11XF c11xf = new C11PC().LIZ;
            c11xf.LIZ = strLIZJ;
            c11xf.LIZIZ = strLIZJ;
            c11xf.LJIIJ = gameCustomOrderItem.LJFF;
            c11xf.LJIIIZ = false;
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            C11UI c11ui = gameCustomOrderItem.LJI;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ(strLIZJ, "auto_download_start_fail", jSONObject, c11ui, c11xf, c11xe);
            if (z) {
                LIZLLL(gameCustomOrderItem);
            }
        }
    }
}
