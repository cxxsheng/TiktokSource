package X;

import com.bytedance.android.live.revlink.link.core.RevLinkCoreAnchorScope;
import com.bytedance.android.live.revlink.link.domain.RevLinkDomainAnchorScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20980816wl implements C07VH {
    public final RevLinkCoreAnchorScope a;
    public RevLinkDomainAnchorScope b;

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZJ(4, "xuzr_log", "AnchorDomainScopeLaunch onStart", null);
        RevLinkCoreAnchorScope coreScope = this.a;
        Intrinsics.checkNotNullParameter(coreScope, "coreScope");
        RevLinkDomainAnchorScope.__ScopeImpl __scopeimpl = new RevLinkDomainAnchorScope.__ScopeImpl(coreScope);
        __scopeimpl.__buildScope();
        this.b = __scopeimpl;
        C21234017wV.LIZ(__scopeimpl);
    }

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZJ(4, "xuzr_log", "AnchorDomainScopeLaunch onStop", null);
        RevLinkDomainAnchorScope revLinkDomainAnchorScope = this.b;
        if (revLinkDomainAnchorScope != null) {
            C20981016wn.LIZIZ(revLinkDomainAnchorScope);
        }
        this.b = null;
    }

    public C20980816wl(RevLinkCoreAnchorScope coreAnchorScope) {
        Intrinsics.checkNotNullParameter(coreAnchorScope, "coreAnchorScope");
        this.a = coreAnchorScope;
    }
}
