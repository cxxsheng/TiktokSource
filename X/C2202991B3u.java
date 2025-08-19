package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202991B3u {
    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public static final void LIZ(C0ME3 c0me3) {
        Intrinsics.checkNotNullParameter(c0me3, "<this>");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            c0me3.M70(new C2203011B3w(false), IDispatcher.EventType.NONE);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public static final void LIZIZ(C0ME3 c0me3) {
        Intrinsics.checkNotNullParameter(c0me3, "<this>");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            c0me3.M70(new C2203011B3w(true), IDispatcher.EventType.NONE);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
