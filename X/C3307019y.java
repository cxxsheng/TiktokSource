package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Pair;

/* renamed from: X.019y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3307019y {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        return ABManager.getInstance().getBooleanValue(true, "pendant_new_style_icon_enable", 31744, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    public static int LIZ() {
        int i;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ABManager.getInstance().getBooleanValue(true, "pendant_new_style", 31744, false)) {
                i = R.drawable.__res_0x7f084b79;
            } else {
                i = R.drawable.__res_0x7f084e2c;
            }
            callResult.value = Integer.valueOf(i);
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair LIZIZ() {
        T pair;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ABManager.getInstance().getBooleanValue(true, "pendant_new_style", 31744, false)) {
                pair = new Pair("pendant_style_default_lottie", "pendant_style_default_lottie.json");
            } else {
                pair = new Pair("default_dy_pendant_animation", "default_dy_pendant_animation.json");
            }
            callResult.value = pair;
        }
        return (Pair) callScope.getCallResult().value;
    }
}
