package X;

import com.bytedance.android.live.profit.taskcenter.TaskCenterScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17MM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17MM implements C07VH, C17W3 {
    public final RevenueInstanceScope a;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
        TaskCenterScope.__ScopeImpl __scopeimpl = new TaskCenterScope.__ScopeImpl(this.a);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
    }

    public C17MM(RevenueInstanceScope instScope) {
        Intrinsics.checkNotNullParameter(instScope, "instScope");
        this.a = instScope;
    }
}
