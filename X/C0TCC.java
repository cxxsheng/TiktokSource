package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TCC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        callScope.getCallResult();
    }

    public static void LIZIZ(C0TCI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        callScope.getCallResult();
    }

    public static void LIZJ(C0TCI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        callScope.getCallResult();
    }
}
