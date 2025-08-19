package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;

@NoCache
@ABKey("dylite_assistant_experiment")
/* renamed from: X.016Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C016Y {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return false;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public static boolean LIZIZ() {
        boolean z;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult2 = callScope2.getCallResult();
            boolean zBooleanValue = false;
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lit.dyl.exp1.dya", "op", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (SettingsManager.getInstance().getIntValue("dy_incentive_assistant_settings", 0) != 0) {
                z = false;
            } else {
                z = true;
            }
            callResult2.value = Boolean.valueOf(z);
            callScope2.setHasMatched(true);
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult();
            } else {
                zBooleanValue = ((Boolean) callScope2.getCallResult().value).booleanValue();
            }
            callResult.value = Boolean.valueOf(zBooleanValue);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
