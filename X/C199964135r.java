package X;

import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199964135r {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public static final boolean LIZ(C2Scene c2Scene) {
        C199970135x c199970135xLIZ;
        C199970135x c199970135xLIZ2;
        Intrinsics.checkNotNullParameter(c2Scene, "<this>");
        if (c2Scene == C2Scene.HOMEPAGE_SQUARE) {
            C199963135q c199963135q = C199965135s.LIZ;
            C199962135p c199962135pLIZIZ = C199965135s.LIZ.LIZIZ();
            if (c199962135pLIZIZ != null && (c199970135xLIZ2 = c199962135pLIZIZ.LIZ()) != null && c199970135xLIZ2.LIZLLL()) {
                return true;
            }
        }
        if (c2Scene == C2Scene.HOMEPAGE_HANGOUT) {
            C199963135q c199963135q2 = C199965135s.LIZ;
            C199962135p c199962135pLIZ = C199965135s.LIZ.LIZ();
            if (c199962135pLIZ != null && (c199970135xLIZ = c199962135pLIZ.LIZ()) != null && c199970135xLIZ.LIZLLL()) {
                return true;
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
