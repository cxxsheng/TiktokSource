package X;

import com.bytedance.android.live.core.monitor.SafetyGuard;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17PM, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C17PM implements C17PN, FunctionAdapter {
    public final /* synthetic */ C17PQ a;

    public C17PM(C17PQ c17pq) {
        this.a = c17pq;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C17PN) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(2, this.a, C17PQ.class, "handleException", "handleException(Lcom/bytedance/android/scope/ErrorHandlerContext;Ljava/lang/Throwable;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // X.C17PN
    public final void LIZ(C17PR p0, Throwable p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.getClass();
        SafetyGuard.ensureNotReachHere(p1, "Scope global error handler");
        p0.LIZ = true;
    }
}
