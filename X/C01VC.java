package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;

@ABKey("nearby_fullscreen_mode")
/* renamed from: X.01VC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01VC {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "nearby_fullscreen_mode", 31744, 1);
    public static final int LIZIZ = LIZ();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    public static int LIZ() {
        int i;
        if (MainPageExperimentServiceImpl.LJI().LJFF() && !C01VA.LIZ && !C01V9.LIZIZ) {
            i = LIZ;
        } else {
            i = 0;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(i);
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZIZ() {
        boolean z;
        boolean z2 = false;
        if (LIZIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (LIZ() == 1) {
            z2 = true;
        }
        callResult.value = Boolean.valueOf(z2);
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    @Deprecated(message = "使用 NearbyFeedStyleManager 代替")
    @JvmStatic
    public static final boolean LIZJ() {
        boolean z;
        boolean z2 = false;
        if (LIZIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (LIZ() == 1) {
            z2 = true;
        }
        callResult.value = Boolean.valueOf(z2);
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
