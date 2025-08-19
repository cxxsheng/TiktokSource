package X;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivitySharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.model.AnchorV3GoodDataManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS189S0400000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20660215m9 {
    @JvmStatic
    public static void LIZ(JSONObject configJson, IECSendJsEventCallBack callback) throws JSONException {
        boolean z;
        String strOptString;
        JSONObject jSONObject;
        JSONObject jSONObjectLJ;
        Intrinsics.checkNotNullParameter(configJson, "configJson");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (activityLIZIZ == null) {
            return;
        }
        if (configJson.optInt("requestPage", -1) == -1) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Bundle bundle = new Bundle();
            bundle.putString(Scene.SCENE_SERVICE, "ecom_activity");
            String string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1118d3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C20658715lu.LJ("-100", bundle, "without_request_page", string, "error reason: without request_page");
            DuxToast.showToast(UGFileUtilsKt.getContext(), UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1118d3), (Drawable) null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            jSONObject2.put("error_msg", UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1118d3));
            callback.sendJsEvent("ecomActivityShareUpdate", jSONObject2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ecom_activity_");
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        Bundle bundle2 = new Bundle();
        bundle2.putString("enter_from", configJson.optString("enterFrom"));
        bundle2.putInt("request_page", configJson.optInt("requestPage"));
        bundle2.putString("object_id", configJson.optString("objectId"));
        bundle2.putString("share_scene", configJson.optString("shareScene"));
        bundle2.putBoolean("go_to_app_without_dialog", configJson.optBoolean("goToAppWithoutDialog"));
        bundle2.putString("im_extra", configJson.optString("imExtra"));
        bundle2.putString("share_template", configJson.optString("shareTemplate"));
        bundle2.putString("detail_url", configJson.optString("detailUrl"));
        bundle2.putString("shopping_poster_lynx_url", configJson.optString("shoppingPosterLynxUrl"));
        bundle2.putString("shopping_poster_json_data", configJson.optString("shoppingPosterJsonData"));
        bundle2.putString("shopping_lynx_qr_url", configJson.optString("shoppingLynxQrUrl"));
        bundle2.putString("qr_extra", configJson.optString("qrExtra"));
        bundle2.putString("token_extra", configJson.optString("tokenExtra"));
        bundle2.putString("share_scene", configJson.optString("shareScene"));
        bundle2.putString("shopping_lynx_qr_json_data", configJson.optString("shoppingLynxQrJsonData"));
        String strOptString2 = configJson.optString("ecomShareTrackParams");
        if (strOptString2 == null || (jSONObjectLJ = C1027390cjW.LJ(strOptString2)) == null || (strOptString = jSONObjectLJ.optString("share_content")) == null) {
            strOptString = "ecom_activity";
        }
        bundle2.putString("share_content", strOptString);
        bundle2.putSerializable("im_cover", configJson.optString("imCover"));
        bundle2.putString("share_monitor_name", strRelease);
        bundle2.putString(Scene.SCENE_SERVICE, "ecom_activity");
        C20663315me.LIZ(bundle2);
        if (configJson.optBoolean("needBeforeShare", false)) {
            C20663315me.LIZIZ(strRelease, "before_share_api_duration");
            boolean zOptBoolean = configJson.optBoolean("needBeforeShareCache", true);
            int iOptInt = configJson.optInt("requestPage");
            String strOptString3 = configJson.optString("objectId");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = configJson.optString("innerUrl");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = configJson.optString("beforeShareExtra");
            if (strOptString5 == null || (jSONObject = C1027390cjW.LJ(strOptString5)) == null) {
                jSONObject = new JSONObject();
            }
            String strOptString6 = configJson.optString("bcmChain");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            AnchorV3GoodDataManager.LIZIZ(new C20658615lt(iOptInt, 4, strOptString3, "", strOptString4, "", "0", jSONObject, "", strOptString6), new ALambdaS189S0400000_42(bundle2, callback, configJson, activityLIZIZ, 0), zOptBoolean, bundle2);
            return;
        }
        C20663115mc.LIZ(activityLIZIZ, C20660415mB.LIZ(configJson), bundle2, LIZIZ(bundle2, configJson, null));
        String string2 = bundle2.getString("share_monitor_name", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C20663315me.LIZLLL(string2);
    }

    @JvmStatic
    public static EcomActivitySharePackage LIZIZ(Bundle param, JSONObject jsbConfig, C20660015m7 c20660015m7) {
        JSONObject jSONObjectLJ;
        String str;
        C20661015mH c20661015mHLIZ;
        C20659815m5 c20659815m5LJFF;
        C20661015mH c20661015mHLIZ2;
        C20659815m5 c20659815m5LJFF2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(jsbConfig, "jsbConfig");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("ecom_activity");
        String string = param.getString("detail_url", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        builder.LJII(string);
        String string2 = param.getString(MiPushMessage.KEY_TITLE, "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        builder.LJI(string2);
        builder.LIZLLL = " ";
        EcomActivitySharePackage ecomActivitySharePackage = new EcomActivitySharePackage(builder, param, jsbConfig);
        Bundle extras = ecomActivitySharePackage.getExtras();
        extras.putString("enter_from", param.getString("enter_from"));
        extras.putString("before_share_data", param.getString("before_share_data"));
        extras.putString("im_extra", param.getString("im_extra"));
        extras.putInt("request_page", param.getInt("request_page"));
        extras.putString("object_id", param.getString("object_id"));
        extras.putBoolean("go_to_app_without_dialog", param.getBoolean("go_to_app_without_dialog"));
        extras.putString("share_scene", param.getString("share_scene"));
        extras.putString("token_extra", param.getString("token_extra"));
        extras.putString("qr_extra", param.getString("qr_extra"));
        extras.putString("shopping_poster_lynx_url", param.getString("shopping_poster_lynx_url"));
        extras.putString("shopping_poster_json_data", param.getString("shopping_poster_json_data"));
        extras.putString("panel_name", "share_3row_panel");
        extras.putString("schema_type", "60");
        extras.putString("shopping_lynx_qr_url", param.getString("shopping_lynx_qr_url"));
        extras.putString("shopping_lynx_qr_json_data", param.getString("shopping_lynx_qr_json_data"));
        extras.putString("ecom_share_track_params", C1027220cjF.LIZIZ().getShareService().LIZLLL(jsbConfig, "click", jsbConfig.optString("enterFrom")));
        extras.putString("im_cover", param.getString("im_cover"));
        extras.putString("tips", param.getString("share_template"));
        extras.putBoolean("qr_with_background", param.getBoolean("qr_with_background", true));
        extras.putString("qr_background_color", param.getString("qr_background_color"));
        extras.putBoolean("poster_with_background", param.getBoolean("poster_with_background", true));
        extras.putString("poster_background_color", param.getString("poster_background_color"));
        extras.putString("bcm_share_id", param.getString("bcm_share_id"));
        extras.putString("share_id", param.getString("share_id"));
        if (c20660015m7 != null) {
            try {
                String strLIZIZ = c20660015m7.LIZIZ();
                if (strLIZIZ != null) {
                    extras.putString("data_json", strLIZIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.jsb4.EcomActivitySharePackage$Companion", "parseEcomActivity", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return ecomActivitySharePackage;
            }
        }
        extras.putBoolean("broadcast_share_success", C20653615l5.LIZ());
        String string3 = param.getString("ecom_share_track_params");
        if (string3 != null) {
            jSONObjectLJ = C1027390cjW.LJ(string3);
        } else {
            jSONObjectLJ = null;
        }
        if (c20660015m7 != null && (c20661015mHLIZ2 = c20660015m7.LIZ()) != null && (c20659815m5LJFF2 = c20661015mHLIZ2.LJFF()) != null) {
            extras.putBoolean("is_market_panel", c20659815m5LJFF2.LIZLLL());
        }
        if (jSONObjectLJ != null) {
            if (c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null && (c20659815m5LJFF = c20661015mHLIZ.LJFF()) != null && c20659815m5LJFF.LIZLLL()) {
                str = "marketing_share";
            } else {
                str = "general_share";
            }
            jSONObjectLJ.put("panel_type", str);
        }
        param.putString("ecom_share_track_params", String.valueOf(jSONObjectLJ));
        Result.m1866constructorimpl(Unit.INSTANCE);
        return ecomActivitySharePackage;
    }
}
