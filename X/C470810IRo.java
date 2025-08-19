package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0IRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470810IRo {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String abTestConfig, String abTestName, String abTestOption, boolean z) {
        Intrinsics.checkNotNullParameter(abTestConfig, "abTestConfig");
        Intrinsics.checkNotNullParameter(abTestName, "abTestName");
        Intrinsics.checkNotNullParameter(abTestOption, "abTestOption");
        if (!StringsKt__StringsKt.isBlank(abTestConfig)) {
            try {
                JSONObject jSONObject = new JSONObject(abTestConfig);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(abTestName);
                if (jSONObjectOptJSONObject != null) {
                    return jSONObjectOptJSONObject.optBoolean(abTestOption);
                }
                if (jSONObject.get(abTestName) instanceof String) {
                    String testName = jSONObject.optString(abTestName);
                    Intrinsics.checkNotNullExpressionValue(testName, "testName");
                    if (!StringsKt__StringsKt.isBlank(testName)) {
                        return new JSONObject(testName).optBoolean(abTestOption);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.rt.RTCABTestHelper", "parseABTestValue", "java/lang/Exception", ProfileManager.VERSION);
                C0P9S.LIZLLL("RTCABTestHelper", "parseABTest exception " + e);
            }
        }
        return z;
    }
}
