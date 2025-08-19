package X;

import android.os.Bundle;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915840Zpb {
    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public static void LIZ(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
