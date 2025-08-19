package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12VJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VJ {
    public static C12VK LIZ(JSONObject jSONObject) {
        int i;
        if (jSONObject == null) {
            return null;
        }
        C12VO c12vo = new C12VO();
        try {
            c12vo.LIZ.LIZIZ = C19809412Vt.LJ(jSONObject, "cid");
            c12vo.LIZ.LIZLLL = jSONObject.optBoolean("is_ad");
            c12vo.LIZ.LIZJ = C19809412Vt.LJ(jSONObject, "group_id");
            String strOptString = jSONObject.optString("log_extra");
            Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(JsonKey.LOG_EXTRA)");
            c12vo.LJFF(strOptString);
            String strOptString2 = jSONObject.optString("open_url");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(JsonKey.OPEN_URL)");
            c12vo.LIZ.LJFF = strOptString2;
            String strOptString3 = jSONObject.optString(Constants.PACKAGE_NAME);
            Intrinsics.checkNotNullExpressionValue(strOptString3, "json.optString(JsonKey.PACKAGE_NAME)");
            c12vo.LJI(strOptString3);
            String strOptString4 = jSONObject.optString("raw_back_url");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "json.optString(JsonKey.RAW_BACK_URL)");
            c12vo.LIZ.LJII = strOptString4;
            c12vo.LIZ.LJIIIIZZ = jSONObject.optBoolean("is_from_landing_page");
            c12vo.LIZ.LJIIIZ = jSONObject.optBoolean("is_auto_jump");
            c12vo.LIZ.LJIIJ = jSONObject.optBoolean("is_blocked");
            c12vo.LIZ.LIZ = jSONObject.optBoolean("in_auto_allow_list");
            c12vo.LIZ.LJIILJJIL = jSONObject.optInt("app_link_type");
            c12vo.LIZJ(jSONObject.optInt("business_type"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.mo.AppLinkModel$Companion", "json2Builder", "java/lang/Exception", ProfileManager.VERSION);
            C12W7.LIZIZ("AppLinkModel fromJson", e);
        }
        for (BizLineType bizLineType : BizLineType.values()) {
            if (jSONObject.optInt("biz_line_type") == bizLineType.getCode()) {
                c12vo.LIZIZ(bizLineType);
                return c12vo.LIZ();
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
