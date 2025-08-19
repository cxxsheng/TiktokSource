package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19811112Wk {
    public static C19811012Wj LIZ(JSONObject jSONObject) {
        C19811212Wl c19811212Wl = new C19811212Wl();
        try {
            String strOptString = jSONObject.optString("adv_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(JsonKey.ADV_ID)");
            C19811012Wj c19811012Wj = c19811212Wl.LIZ;
            c19811012Wj.getClass();
            c19811012Wj.LIZ = strOptString;
            String strOptString2 = jSONObject.optString("page_url");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(JsonKey.PAGE_URL)");
            C19811012Wj c19811012Wj2 = c19811212Wl.LIZ;
            c19811012Wj2.getClass();
            c19811012Wj2.LIZIZ = strOptString2;
            String strOptString3 = jSONObject.optString("site_id");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "json.optString(JsonKey.SITE_ID)");
            C19811012Wj c19811012Wj3 = c19811212Wl.LIZ;
            c19811012Wj3.getClass();
            c19811012Wj3.LIZIZ = strOptString3;
            String strOptString4 = jSONObject.optString("wc_miniapp_sdk");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "json.optString(JsonKey.WC_MINIAPP_SDK)");
            C19811012Wj c19811012Wj4 = c19811212Wl.LIZ;
            c19811012Wj4.getClass();
            c19811012Wj4.LIZJ = strOptString4;
            c19811212Wl.LIZ.LIZLLL = jSONObject.optInt("wc_skip_type");
            c19811212Wl.LIZ.LJ = jSONObject.optInt("wc_open_method");
            c19811212Wl.LIZ.LJFF = jSONObject.optInt("wc_app_type");
            String strOptString5 = jSONObject.optString("log_extra");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "json.optString(JsonKey.LOG_EXTRA)");
            c19811212Wl.LIZ.LJI = strOptString5;
            String strOptString6 = jSONObject.optString("user_name");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "json.optString(JsonKey.USER_NAME)");
            C19811012Wj c19811012Wj5 = c19811212Wl.LIZ;
            c19811012Wj5.getClass();
            c19811012Wj5.LJII = strOptString6;
            String strOptString7 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            Intrinsics.checkNotNullExpressionValue(strOptString7, "json.optString(JsonKey.PATH)");
            C19811012Wj c19811012Wj6 = c19811212Wl.LIZ;
            c19811012Wj6.getClass();
            c19811012Wj6.LJIIIIZZ = strOptString7;
            c19811212Wl.LIZ.LJIIIZ = jSONObject.optInt("mini_program_type");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.api.applink.WechatLinkModel$Companion", "json2Builder", "java/lang/Exception", ProfileManager.VERSION);
        }
        return c19811212Wl.LIZ;
    }
}
