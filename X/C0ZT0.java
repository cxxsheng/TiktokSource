package X;

import com.bytedance.android.live.core.scope.LivePreviewScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;

/* renamed from: X.0ZT0, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZT0 {
    public final C0ZT1 LIZ;
    public final LivePreviewScope LIZIZ;

    public final void LIZ() {
        C904340ZSz.LIZ = null;
        C21234017wV.LIZJ(this.LIZIZ);
    }

    public C0ZT0() {
        C0ZT1 c0zt1 = new C0ZT1();
        this.LIZ = c0zt1;
        LivePreviewScope.__ScopeImpl __scopeimpl = new LivePreviewScope.__ScopeImpl(RevenueGlobalScope.Companion);
        __scopeimpl.setPreviewDependencyResolver(c0zt1);
        __scopeimpl.__buildScope();
        this.LIZIZ = __scopeimpl;
    }
}
