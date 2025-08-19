package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceInfo;
import com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$RESERVE_TYPE;
import com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$TAG;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameCustomOrderItem;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OX {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public long LJ;
    public C11UI LJFF;
    public C11XF LJI;
    public JSONObject LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public GResourceInfo LJIIJ;

    public final String LIZJ() {
        if (LJFF()) {
            return GameOrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
        }
        return "order_download";
    }

    public final boolean LJFF() {
        JSONObject jSONObject;
        C11UI c11ui = this.LJFF;
        if (c11ui == null || (jSONObject = c11ui.LJIIIZ) == null || jSONObject.optInt("reserve_type", GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) != GameOrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
            return false;
        }
        return true;
    }

    public final String LIZLLL() {
        String strRelease;
        int type;
        JSONObject jSONObject;
        if (TextUtils.isEmpty(this.LJIIIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(this.LIZIZ);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZ);
            sb2.append(this.LIZIZ);
            sb2.append(this.LJIIIZ);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (LJFF()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("r");
            C11UI c11ui = this.LJFF;
            if (c11ui != null && (jSONObject = c11ui.LJIIIZ) != null) {
                type = jSONObject.optInt("reserve_type", GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType());
            } else {
                type = GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType();
            }
            sb3.append(type);
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    public static boolean LJ(C11UI c11ui) {
        JSONObject jSONObject;
        if (c11ui == null || (jSONObject = c11ui.LJIIIZ) == null) {
            return true;
        }
        return TextUtils.isEmpty(jSONObject.optString("product_type"));
    }

    public static JSONObject LJI(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        String strOptString = jSONObject.optString(MiPushMessage.KEY_EXTRA);
        jSONObject.remove(MiPushMessage.KEY_EXTRA);
        if (TextUtils.isEmpty(strOptString)) {
            return new JSONObject();
        }
        try {
            return new JSONObject(strOptString);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.mo.GameOrderDownloadItem", "livunidowexcom12ser1", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static void LJIIIIZZ(C11UI c11ui) throws JSONException {
        Map<String, Object> mapLIZIZ = C19533811Nt.LIZIZ();
        if (mapLIZIZ == null) {
            return;
        }
        Object obj = mapLIZIZ.get("live_gamecp_order_notification_opt_abtest");
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
            Object obj2 = mapLIZIZ.get("game_promote_download_settings");
            if (!(obj2 instanceof String)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject((String) obj2);
                JSONObject jSONObject2 = c11ui.LJIJJ;
                int iOptInt = 0;
                if (jSONObject2 == null) {
                    C11LQ.LIZJ(jSONObject);
                } else {
                    iOptInt = jSONObject2.optInt("show_toast", 0);
                    jSONObject = C11LQ.LIZLLL(jSONObject, c11ui.LJIJJ);
                }
                jSONObject.putOpt("show_toast", Integer.valueOf(iOptInt));
                C11LO.LIZ("OrderTrigger", "mergedSettingObj:" + jSONObject);
                c11ui.LJIJJ = jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.mo.GameOrderDownloadItem", "merdowset", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZIZ("OrderTrigger", "mergeDownloadSetting", e);
            }
        }
    }

    public static C11OX LIZIZ(GameCustomOrderItem gameCustomOrderItem, JSONObject jSONObject) throws JSONException {
        boolean zIsEmpty;
        C11UI c11ui = null;
        if (jSONObject == null) {
            return null;
        }
        C11OX c11ox = new C11OX();
        c11ox.LIZ = "game";
        c11ox.LIZIZ = jSONObject.optString("order_id");
        c11ox.LIZLLL = jSONObject.optString("game_name");
        c11ox.LIZJ = jSONObject.optInt("order_status");
        c11ox.LJ = C11UP.LJ(jSONObject, "next_time");
        c11ox.LJIIIIZZ = jSONObject.optLong("shelved_time");
        if (gameCustomOrderItem != null) {
            c11ox.LJIIIZ = gameCustomOrderItem.LJIIJ;
        }
        if (!C19533811Nt.LJIIIZ()) {
            C11LO.LIZ("GPreDownloadRes", "对照组，parseResourceInfo return");
        } else {
            try {
                String strOptString = jSONObject.optString("resource_info");
                if (strOptString != null && strOptString.length() > 0) {
                    c11ox.LJIIJ = (GResourceInfo) new Gson().fromJson(strOptString, GResourceInfo.class);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.gameresource.pre30.gpr", "pares2i", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZIZ("GPreDownloadRes", "parseResourceInfo，error", e);
            }
        }
        if (c11ox.LIZJ == 1) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_model");
            c11ox.LJII = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject == null) {
                c11ox.LJII = new JSONObject();
            }
            c11ox.LJII.put("need_wifi", 1);
            if (TextUtils.isEmpty(c11ox.LJII.optString("start_toast"))) {
                StringBuilder sb = new StringBuilder("您预约的游戏");
                String strOptString2 = c11ox.LJII.optString("name");
                if (!TextUtils.isEmpty(strOptString2)) {
                    sb.append("《");
                    sb.append(strOptString2);
                    sb.append("》");
                }
                sb.append("已上线，Wi-Fi下自动下载");
                c11ox.LJII.put("start_toast", sb.toString());
            }
            C11P6 c11p6 = new C11P6();
            c11p6.LIZ(c11ox.LJII);
            c11p6.LJJIIJ = jSONObject.optString("game_id");
            c11p6.LJJIIJZLJL = jSONObject.optInt("biz_type", -1);
            JSONObject jSONObject2 = c11p6.LJIIZILJ;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
                c11p6.LJIIZILJ = jSONObject2;
            }
            jSONObject2.putOpt("from_order", 1);
            String strOptString3 = jSONObject.optString("reserve_id");
            if (!TextUtils.isEmpty(strOptString3) && !"0".equals(strOptString3)) {
                jSONObject2.putOpt("gamecp_reserve_id", strOptString3);
            }
            if (c11p6.LJJIIJZLJL != -1) {
                String strOptString4 = jSONObject.optString("room_id");
                String strOptString5 = jSONObject.optString("video_id");
                if (TextUtils.isEmpty(strOptString4) || "0".equals(strOptString4)) {
                    strOptString4 = strOptString5;
                }
                if (!TextUtils.isEmpty(strOptString4)) {
                    jSONObject2.putOpt("from_group_id", strOptString4);
                }
                String strOptString6 = jSONObject.optString("anchor_id");
                if (!TextUtils.isEmpty(strOptString6)) {
                    jSONObject2.putOpt("from_author_id", strOptString6);
                }
                if (!TextUtils.isEmpty(jSONObject.optString(Scene.SCENE_SERVICE))) {
                    jSONObject2.putOpt("promote_scene", jSONObject.optString(Scene.SCENE_SERVICE));
                }
                String strOptString7 = jSONObject.optString("promote_instance_id");
                if (!TextUtils.isEmpty(strOptString7)) {
                    jSONObject2.put("promote_instance_id", strOptString7);
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("package_info");
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString8 = jSONObjectOptJSONObject2.optString("version");
                if (!TextUtils.isEmpty(strOptString8)) {
                    jSONObject2.putOpt("version_name", strOptString8);
                    jSONObject2.putOpt("gamecp_version_name", strOptString8);
                }
            }
            if (!TextUtils.isEmpty(c11p6.LJIILLIIL)) {
                jSONObject2.putOpt("icon", c11p6.LJIILLIIL);
                jSONObject2.putOpt("gamecp_icon_url", c11p6.LJIILLIIL);
            }
            int i = c11p6.LJ;
            if (i > 0) {
                jSONObject2.putOpt("version_code", Integer.valueOf(i));
                jSONObject2.putOpt("gamecp_version_code", Integer.valueOf(c11p6.LJ));
            }
            float f = c11p6.LJIJJLI;
            if (f > 0.0f) {
                jSONObject2.putOpt("package_size", Float.valueOf(f));
                jSONObject2.putOpt("gamecp_package_size", Float.valueOf(c11p6.LJIJJLI));
            }
            if (C11SI.LIZ(c11p6.LJIIIIZZ, c11p6.LJJIIJ, Double.valueOf(c11p6.LJIJJLI))) {
                jSONObject2.putOpt("gamecp_download_url", c11p6.LJII);
                jSONObject2.putOpt("download_url", c11p6.LJIIIIZZ);
                jSONObject2.putOpt("compressed_download_url", c11p6.LJIIIIZZ);
                String str = c11p6.LJIIIIZZ;
                c11p6.LJI = str;
                c11ox.LJII.put("download_url", str);
                c11ox.LJII.put("gamecp_download_url", c11p6.LJII);
            }
            C11UI c11uiLIZ = C11P5.LIZ(C11NV.LIZ(), c11p6);
            C11UP.LIZ(jSONObject2, c11uiLIZ.LJIIIZ);
            if (gameCustomOrderItem != null && (c11ui = gameCustomOrderItem.LJI) != null) {
                if (TextUtils.isEmpty(c11uiLIZ.LJFF)) {
                    c11uiLIZ.LJFF = c11ui.LJFF;
                }
                if (c11uiLIZ.LIZ == 0) {
                    c11uiLIZ.LIZ = c11ui.LIZ;
                }
                if (TextUtils.isEmpty(c11uiLIZ.LJIILIIL)) {
                    c11uiLIZ.LJIILIIL = c11ui.LJIILIIL;
                }
                if (TextUtils.isEmpty(c11uiLIZ.LJIIJ)) {
                    c11uiLIZ.LJIIJ = c11ui.LJIIJ;
                }
                List<String> list = c11uiLIZ.LJIIJJI;
                if (list == null || list.isEmpty()) {
                    c11uiLIZ.LJIIJJI = c11ui.LJIIJJI;
                }
                if (TextUtils.isEmpty(c11uiLIZ.LJI)) {
                    c11uiLIZ.LJI = c11ui.LJI;
                }
                JSONObject jSONObject3 = c11uiLIZ.LJIIIZ;
                if (jSONObject3 == null) {
                    c11uiLIZ.LJIIIZ = c11ui.LJIIIZ;
                } else {
                    JSONObject jSONObject4 = c11ui.LJIIIZ;
                    C11UP.LIZ(jSONObject3, jSONObject4);
                    c11uiLIZ.LJIIIZ = jSONObject4;
                }
                if (c11uiLIZ.LJJI == 0) {
                    c11uiLIZ.LJJI = c11ui.LJJI;
                }
                if (TextUtils.isEmpty(c11uiLIZ.LJJIIJ)) {
                    c11uiLIZ.LJJIIJ = c11ui.LJJIIJ;
                }
                if (c11uiLIZ.LJJIIJZLJL == 0) {
                    c11uiLIZ.LJJIIJZLJL = c11ui.LJJIIJZLJL;
                }
                if (TextUtils.isEmpty(c11uiLIZ.LJIILJJIL)) {
                    c11uiLIZ.LJIILJJIL = c11ui.LJIILJJIL;
                }
                if (TextUtils.isEmpty(c11uiLIZ.LJIIL)) {
                    c11uiLIZ.LJIIL = c11ui.LJIIL;
                }
            }
            c11ox.LJFF = c11uiLIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("extra：");
            sb2.append(c11ox.LJFF.LJIIIZ);
            C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb2));
            C11UI c11ui2 = c11ox.LJFF;
            c11ui2.LJIJI = true;
            try {
                if (c11p6.LJJIIJZLJL != -1) {
                    JSONObject jSONObject5 = c11ox.LJII;
                    JSONObject jSONObject6 = c11ui2.LJIIIZ;
                    JSONObject jSONObjectLJI = LJI(jSONObject5);
                    C11UP.LIZ(jSONObjectLJI, jSONObject6);
                    LJII(jSONObject5, c11p6, jSONObject6);
                    boolean zIsEmpty2 = TextUtils.isEmpty(jSONObjectLJI.optString("product_type"));
                    if (jSONObject6 == null) {
                        zIsEmpty = true;
                    } else {
                        zIsEmpty = TextUtils.isEmpty(jSONObject6.optString("product_type"));
                    }
                    LIZ(c11ox, gameCustomOrderItem, c11uiLIZ, c11ui, zIsEmpty2, zIsEmpty);
                    LJIIIIZZ(c11ui2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.orderdownload.ord.mo.GameOrderDownloadItem", "hlivuni", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } else {
            if (gameCustomOrderItem != null) {
                c11ui = gameCustomOrderItem.LJI;
            }
            c11ox.LJFF = c11ui;
        }
        String strLIZJ = c11ox.LIZJ();
        C11XF c11xf = new C11PC().LIZ;
        c11xf.LIZ = strLIZJ;
        c11xf.LIZIZ = strLIZJ;
        c11xf.LJIIJ = true;
        c11xf.LJIIIZ = false;
        c11ox.LJI = c11xf;
        return c11ox;
    }

    public static void LJII(JSONObject jSONObject, C11P6 c11p6, JSONObject jSONObject2) throws JSONException {
        try {
            jSONObject.putOpt(MiPushMessage.KEY_EXTRA, jSONObject2);
            jSONObject.putOpt("biz_type", "live_union");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("business_game_id", c11p6.LJJIIJ);
            jSONObject.putOpt("game_promote_info", jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.mo.GameOrderDownloadItem", "livunidowppre2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(C11OX c11ox, GameCustomOrderItem gameCustomOrderItem, C11UI c11ui, C11UI c11ui2, boolean z, boolean z2) throws JSONException {
        boolean z3;
        C11UI c11ui3 = c11ui;
        boolean zLJ = LJ(c11ui3);
        boolean zLJ2 = LJ(c11ui2);
        boolean zLJ3 = LJ(c11ox.LJFF);
        JSONObject jSONObject = c11ox.LJII;
        if (jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("product_type"))) {
            z3 = false;
        } else {
            z3 = true;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_null_product_type_for_new_model", zLJ);
            jSONObject2.put("is_null_product_type_for_old_model", zLJ2);
            jSONObject2.put("is_null_product_type_for_merge_model", zLJ3);
            jSONObject2.put("is_null_product_type_for_server_origin_model", z3);
            jSONObject2.put("is_null_product_type_for_server_extra", z);
            jSONObject2.put("is_null_product_type_for_merge_extra", z2);
            if (gameCustomOrderItem != null) {
                jSONObject2.put("trigger", gameCustomOrderItem.LJIILIIL);
            }
            jSONObject2.put("unified_game_id", c11ox.LJFF.LJIIIZ.optString("unified_game_id"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.mo.GameOrderDownloadItem", "rpro5typch", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!zLJ) {
            if (zLJ2) {
                c11ui3 = c11ui2;
            } else {
                c11ui3 = c11ox.LJFF;
            }
        }
        if (!C19533811Nt.LJIIIIZZ()) {
            C11LO.LIZ("OrderTrigger", "预约链路埋点上报关闭");
        } else {
            try {
                String strLIZJ = c11ox.LIZJ();
                C11XF c11xf = new C11PC().LIZ;
                c11xf.LIZ = strLIZJ;
                c11xf.LIZIZ = strLIZJ;
                c11xf.LJIIJ = true;
                c11xf.LJIIIZ = false;
                C11UI c11ui4 = new C11P8().LIZ;
                if (c11ui3 == null) {
                    c11ui3 = c11ui4;
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XE c11xe = new C11PB().LIZ;
                adEventHandler.getClass();
                AdEventHandler.LJIIJ(strLIZJ, "order_download_event_params_check", jSONObject2, c11ui3, c11xf, c11xe);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ev.GameOrderEvent", "senorddowepch", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        JSONObject jSONObject3 = c11ox.LJFF.LJIIIZ;
        if (jSONObject3 != null && TextUtils.isEmpty(jSONObject3.optString("product_type"))) {
            c11ox.LJFF.LJIIIZ.put("product_type", "live_union");
        }
    }
}
