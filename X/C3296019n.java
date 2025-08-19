package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.019n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3296019n {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Float] */
    public static float LIZ(int i) {
        if (i == 0) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Float.valueOf(8.0f);
            }
            return ((Number) callScope.getCallResult().value).floatValue();
        }
        return 6.0f;
    }
}
