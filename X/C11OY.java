package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.IGameCPBridge;
import com.bytedance.gamecenter.base.order.OrderConstant$RESERVE_TYPE;
import com.bytedance.gamecenter.base.order.OrderConstant$TAG;
import com.bytedance.gamecenter.base.order.preres.GResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.download.api.utils.ToolUtils;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OY {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public long LJ;
    public AdDownloadModel LJFF;
    public AdDownloadEventConfig LJI;
    public JSONObject LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public GResourceInfo LJIIJ;

    public final boolean LJ() {
        JSONObject extra;
        AdDownloadModel adDownloadModel = this.LJFF;
        if (adDownloadModel == null || (extra = adDownloadModel.getExtra()) == null || extra.optInt("reserve_type", OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) != OrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
            return false;
        }
        return true;
    }

    public final String LIZJ() {
        String strRelease;
        int type;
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
        if (LJ()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("r");
            AdDownloadModel adDownloadModel = this.LJFF;
            if (adDownloadModel != null && adDownloadModel.getExtra() != null) {
                type = this.LJFF.getExtra().optInt("reserve_type", OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType());
            } else {
                type = OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType();
            }
            sb3.append(type);
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    public static boolean LIZLLL(AdDownloadModel adDownloadModel) {
        if (adDownloadModel == null || adDownloadModel.getExtra() == null) {
            return true;
        }
        return TextUtils.isEmpty(adDownloadModel.getExtra().optString("product_type"));
    }

    public static JSONObject LJFF(JSONObject jSONObject) {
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
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gor", "livunidowexcom12ser1", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static void LJII(AdDownloadModel adDownloadModel) throws JSONException {
        Map<String, Object> map = GameCenterBase.LJIIIIZZ().LJFF;
        if (map == null) {
            return;
        }
        Object obj = map.get("live_gamecp_order_notification_opt_abtest");
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
            Object obj2 = map.get("game_promote_download_settings");
            if (!(obj2 instanceof String)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject((String) obj2);
                int iOptInt = 0;
                if (adDownloadModel.getDownloadSettings() == null) {
                    GameCenterBase.LJIIIIZZ().LJIIJ(jSONObject);
                } else {
                    iOptInt = adDownloadModel.getDownloadSettings().optInt("show_toast", 0);
                    jSONObject = C19533711Ns.LJIIJJI(jSONObject, adDownloadModel.getDownloadSettings());
                }
                jSONObject.putOpt("show_toast", Integer.valueOf(iOptInt));
                jSONObject.toString();
                adDownloadModel.setDownloadSettings(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gor", "merdowset", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static C11OY LIZIZ(C11OP c11op, JSONObject jSONObject) {
        String tag;
        boolean zIsEmpty;
        AdDownloadModel adDownloadModel = null;
        if (jSONObject == null) {
            return null;
        }
        C11OY c11oy = new C11OY();
        c11oy.LIZ = "game";
        c11oy.LIZIZ = jSONObject.optString("order_id");
        c11oy.LIZLLL = jSONObject.optString("game_name");
        c11oy.LIZJ = jSONObject.optInt("order_status");
        c11oy.LJ = ToolUtils.optLong(jSONObject, "next_time");
        c11oy.LJIIIIZZ = jSONObject.optLong("shelved_time");
        if (c11op != null) {
            c11oy.LJIIIZ = c11op.LIZJ;
        }
        if (C19533711Ns.LJIIIZ()) {
            try {
                String strOptString = jSONObject.optString("resource_info");
                if (strOptString != null && strOptString.length() > 0) {
                    c11oy.LJIIJ = (GResourceInfo) new Gson().fromJson(strOptString, GResourceInfo.class);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.pre30.gpr", "pares2i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (c11oy.LIZJ == 1) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_model");
            c11oy.LJII = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject == null) {
                c11oy.LJII = new JSONObject();
            }
            c11oy.LJII.put("need_wifi", 1);
            if (TextUtils.isEmpty(c11oy.LJII.optString("start_toast"))) {
                StringBuilder sb = new StringBuilder("您预约的游戏");
                String strOptString2 = c11oy.LJII.optString("name");
                if (!TextUtils.isEmpty(strOptString2)) {
                    sb.append("《");
                    sb.append(strOptString2);
                    sb.append("》");
                }
                sb.append("已上线，Wi-Fi下自动下载");
                c11oy.LJII.put("start_toast", sb.toString());
            }
            C11P3 c11p3 = new C11P3();
            c11p3.LIZ(c11oy.LJII);
            c11p3.LJJIJIIJIL = jSONObject.optString("game_id");
            c11p3.LJJIJIL = jSONObject.optInt("biz_type", -1);
            JSONObject jSONObject2 = c11p3.LJIJI;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
                c11p3.LJIJI = jSONObject2;
            }
            jSONObject2.putOpt("from_order", 1);
            String strOptString3 = jSONObject.optString("reserve_id");
            if (!TextUtils.isEmpty(strOptString3) && !"0".equals(strOptString3)) {
                jSONObject2.putOpt("gamecp_reserve_id", strOptString3);
            }
            if (c11p3.LJJIJIL != -1) {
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
            if (!TextUtils.isEmpty(c11p3.LJIJ)) {
                jSONObject2.putOpt("icon", c11p3.LJIJ);
                jSONObject2.putOpt("gamecp_icon_url", c11p3.LJIJ);
            }
            int i = c11p3.LJI;
            if (i > 0) {
                jSONObject2.putOpt("version_code", Integer.valueOf(i));
                jSONObject2.putOpt("gamecp_version_code", Integer.valueOf(c11p3.LJI));
            }
            float f = c11p3.LJJIII;
            if (f > 0.0f) {
                jSONObject2.putOpt("package_size", Float.valueOf(f));
                jSONObject2.putOpt("gamecp_package_size", Float.valueOf(c11p3.LJJIII));
            }
            IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
            if (iGameCPBridge != null && iGameCPBridge.LJJ(c11p3.LJIIJ, c11p3.LJJIJIIJIL, Double.valueOf(c11p3.LJJIII))) {
                jSONObject2.putOpt("gamecp_download_url", c11p3.LJIIIZ);
                jSONObject2.putOpt("download_url", c11p3.LJIIJ);
                jSONObject2.putOpt("compressed_download_url", c11p3.LJIIJ);
                String str = c11p3.LJIIJ;
                c11p3.LJIIIIZZ = str;
                c11oy.LJII.put("download_url", str);
                c11oy.LJII.put("gamecp_download_url", c11p3.LJIIIZ);
            }
            AdDownloadModel adDownloadModelLIZ = C11P2.LIZ(C11NB.LIZ(), c11p3);
            ToolUtils.copyJson(jSONObject2, adDownloadModelLIZ.getExtra());
            if (c11op != null && (adDownloadModel = c11op.downloadModel) != null) {
                if (TextUtils.isEmpty(adDownloadModelLIZ.getPackageName())) {
                    adDownloadModelLIZ.setPackageName(adDownloadModel.getPackageName());
                }
                if (adDownloadModelLIZ.getId() == 0) {
                    adDownloadModelLIZ.setId(adDownloadModel.getId());
                }
                if (TextUtils.isEmpty(adDownloadModelLIZ.getName())) {
                    adDownloadModelLIZ.setAppName(adDownloadModel.getName());
                }
                if (TextUtils.isEmpty(adDownloadModelLIZ.getDownloadUrl())) {
                    adDownloadModelLIZ.setDownloadUrl(adDownloadModel.getDownloadUrl());
                }
                if (adDownloadModelLIZ.getBackupUrls() == null || adDownloadModelLIZ.getBackupUrls().isEmpty()) {
                    adDownloadModelLIZ.setBackupUrls(adDownloadModel.getBackupUrls());
                }
                if (TextUtils.isEmpty(adDownloadModelLIZ.getAppIcon())) {
                    adDownloadModelLIZ.setAppIcon(adDownloadModel.getAppIcon());
                }
                if (adDownloadModelLIZ.getExtra() == null) {
                    adDownloadModelLIZ.setExtra(adDownloadModel.getExtra());
                } else {
                    JSONObject extra = adDownloadModelLIZ.getExtra();
                    JSONObject extra2 = adDownloadModel.getExtra();
                    com.ss.android.downloadlib.utils.ToolUtils.copyJson(extra, extra2);
                    adDownloadModelLIZ.setExtra(extra2);
                }
                if (adDownloadModelLIZ.getVersionCode() == 0) {
                    adDownloadModelLIZ.setVersionCode(adDownloadModel.getVersionCode());
                }
                if (TextUtils.isEmpty(adDownloadModelLIZ.getMd5())) {
                    adDownloadModelLIZ.setMd5(adDownloadModel.getMd5());
                }
                if (adDownloadModelLIZ.getExpectFileLength() == 0) {
                    adDownloadModelLIZ.setExpectFileLength(adDownloadModel.getExpectFileLength());
                }
                if (TextUtils.isEmpty(adDownloadModelLIZ.getMimeType())) {
                    adDownloadModelLIZ.setMimeType(adDownloadModel.getMimeType());
                }
                if (TextUtils.isEmpty(adDownloadModelLIZ.getNotificationJumpUrl())) {
                    adDownloadModelLIZ.setNotificationJumpUrl(adDownloadModel.getNotificationJumpUrl());
                }
            }
            c11oy.LJFF = adDownloadModelLIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("extra：");
            sb2.append(c11oy.LJFF.getExtra());
            StringBuilderCache.release(sb2);
            c11oy.LJFF.forceWifi();
            try {
                if (c11p3.LJJIJIL != -1) {
                    JSONObject jSONObject3 = c11oy.LJII;
                    AdDownloadModel adDownloadModel2 = c11oy.LJFF;
                    JSONObject extra3 = adDownloadModel2.getExtra();
                    JSONObject jSONObjectLJFF = LJFF(jSONObject3);
                    ToolUtils.copyJson(jSONObjectLJFF, extra3);
                    LJI(jSONObject3, c11p3, extra3);
                    boolean zIsEmpty2 = TextUtils.isEmpty(jSONObjectLJFF.optString("product_type"));
                    if (extra3 == null) {
                        zIsEmpty = true;
                    } else {
                        zIsEmpty = TextUtils.isEmpty(extra3.optString("product_type"));
                    }
                    LIZ(c11oy, c11op, adDownloadModelLIZ, adDownloadModel, zIsEmpty2, zIsEmpty);
                    LJII(adDownloadModel2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.gam1.ba.gor", "hlivuni", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } else {
            if (c11op != null) {
                adDownloadModel = c11op.downloadModel;
            }
            c11oy.LJFF = adDownloadModel;
        }
        if (c11oy.LJ()) {
            tag = OrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
        } else {
            tag = "order_download";
        }
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag(tag);
        builder.setClickItemTag(tag);
        builder.setIsEnableV3Event(true);
        builder.setIsEnableClickEvent(false);
        c11oy.LJI = builder.build();
        return c11oy;
    }

    public static void LJI(JSONObject jSONObject, C11P3 c11p3, JSONObject jSONObject2) throws JSONException {
        try {
            jSONObject.putOpt(MiPushMessage.KEY_EXTRA, jSONObject2);
            jSONObject.putOpt("biz_type", "live_union");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("business_game_id", c11p3.LJJIJIIJIL);
            jSONObject.putOpt("game_promote_info", jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gor", "livunidowppre2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(C11OY c11oy, C11OP c11op, AdDownloadModel adDownloadModel, AdDownloadModel adDownloadModel2, boolean z, boolean z2) throws JSONException {
        boolean z3;
        String tag;
        AdDownloadModel adDownloadModel3 = adDownloadModel;
        boolean zLIZLLL = LIZLLL(adDownloadModel3);
        boolean zLIZLLL2 = LIZLLL(adDownloadModel2);
        boolean zLIZLLL3 = LIZLLL(c11oy.LJFF);
        JSONObject jSONObject = c11oy.LJII;
        if (jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("product_type"))) {
            z3 = false;
        } else {
            z3 = true;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_null_product_type_for_new_model", zLIZLLL);
            jSONObject2.put("is_null_product_type_for_old_model", zLIZLLL2);
            jSONObject2.put("is_null_product_type_for_merge_model", zLIZLLL3);
            jSONObject2.put("is_null_product_type_for_server_origin_model", z3);
            jSONObject2.put("is_null_product_type_for_server_extra", z);
            jSONObject2.put("is_null_product_type_for_merge_extra", z2);
            if (c11op != null) {
                jSONObject2.put("trigger", c11op.LJFF);
            }
            jSONObject2.put("unified_game_id", c11oy.LJFF.getExtra().optString("unified_game_id"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gor", "rpro5typch", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!zLIZLLL) {
            if (zLIZLLL2) {
                adDownloadModel3 = adDownloadModel2;
            } else {
                adDownloadModel3 = c11oy.LJFF;
            }
        }
        if (C19533711Ns.LJII()) {
            try {
                if (c11oy.LJ()) {
                    tag = OrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
                } else {
                    tag = "order_download";
                }
                AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
                builder.setClickButtonTag(tag);
                builder.setClickItemTag(tag);
                builder.setIsEnableV3Event(true);
                builder.setIsEnableClickEvent(false);
                AdDownloadEventConfig adDownloadEventConfigBuild = builder.build();
                AdDownloadModel adDownloadModelBuild = new AdDownloadModel.Builder().build();
                if (adDownloadModel3 == null) {
                    adDownloadModel3 = adDownloadModelBuild;
                }
                AdEventHandler.getInstance().sendEvent(tag, "order_download_event_params_check", jSONObject2, adDownloadModel3, adDownloadEventConfigBuild, new AdDownloadController.Builder().build());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap", "senorddowepch", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        if (c11oy.LJFF.getExtra() != null && TextUtils.isEmpty(c11oy.LJFF.getExtra().optString("product_type"))) {
            c11oy.LJFF.getExtra().put("product_type", "live_union");
        }
    }
}
