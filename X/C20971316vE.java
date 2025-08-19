package X;

import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20971316vE implements C07VH, InterfaceC1458510nws {
    public final InterfaceC20868916ei a;
    public final RevenueInstanceScope b;
    public final InterfaceC1636450sZs c;
    public LinkScope d;

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZLLL("LinkScopeProvideService", "onStop, leave link scope");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomDataService = ");
        sb.append(this.c.hashCode());
        sb.append(", roomId = ");
        sb.append(C20880316gY.LIZ(this.c.k6()));
        C21223317um.LIZLLL("LinkScopeProvideService", StringBuilderCache.release(sb));
        this.d = null;
    }

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZLLL("LinkScopeProvideService", "onStart, create link scope");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomDataService = ");
        sb.append(this.c.hashCode());
        sb.append(", roomId = ");
        sb.append(C20880316gY.LIZ(this.c.k6()));
        C21223317um.LIZLLL("LinkScopeProvideService", StringBuilderCache.release(sb));
        RevenueDataScope revenueDataScopeD4 = this.a.d4();
        if (revenueDataScopeD4 == null) {
            return;
        }
        RevenueInstanceScope instanceScope = this.b;
        Intrinsics.checkNotNullParameter(instanceScope, "instanceScope");
        LinkScope.__ScopeImpl __scopeimpl = new LinkScope.__ScopeImpl(instanceScope);
        __scopeimpl.setLinkDataScope(revenueDataScopeD4);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.d = __scopeimpl;
    }

    public C20971316vE(InterfaceC20868916ei revenueDataScopeProviderService, RevenueInstanceScope instanceScope, InterfaceC1636450sZs roomDataService) {
        Intrinsics.checkNotNullParameter(revenueDataScopeProviderService, "revenueDataScopeProviderService");
        Intrinsics.checkNotNullParameter(instanceScope, "instanceScope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = revenueDataScopeProviderService;
        this.b = instanceScope;
        this.c = roomDataService;
    }
}
