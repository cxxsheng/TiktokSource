package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.external.api.abtest.LiveHighLightStickerConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0TQV, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQV {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("originMaterialInfo")) == null || jSONObjectOptJSONObject.length() <= 0) {
            return null;
        }
        return jSONObjectOptJSONObject;
    }

    public static boolean LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("capabilityName"), "optString(...)");
        return !StringsKt__StringsKt.isBlank(r1);
    }

    public static JSONObject LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Intrinsics.checkNotNull(str);
                return new JSONObject(str).optJSONObject("data");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.met13", "guppro5j", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static boolean LIZLLL(String str) {
        JSONObject jSONObjectLIZJ = LIZJ(str);
        if (jSONObjectLIZJ == null) {
            return false;
        }
        String strOptString = jSONObjectLIZJ.optString("product");
        String strOptString2 = jSONObjectLIZJ.optString("originAppId");
        if (!Intrinsics.areEqual("beautyme", strOptString) && !Intrinsics.areEqual("retouch", strOptString) && !Intrinsics.areEqual("lv", strOptString) && !Intrinsics.areEqual("commercepro_app", strOptString) && !Intrinsics.areEqual("yd_ar_save", strOptString) && !Intrinsics.areEqual("bill_report_2022", strOptString) && !Intrinsics.areEqual("dreamina", strOptString) && !Intrinsics.areEqual("tinycut", strOptString) && !Intrinsics.areEqual("xinghui", strOptString) && !Intrinsics.areEqual("douyin_interest", strOptString) && !Intrinsics.areEqual("581895", strOptString2) && ((!Intrinsics.areEqual("live_high_light", strOptString) || !LiveHighLightStickerConfig.LIZ()) && !Intrinsics.areEqual("150121", strOptString2))) {
            return false;
        }
        return true;
    }
}
