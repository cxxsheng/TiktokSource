package X;

import com.bytedance.android.live.revlink.link.core.RevLinkCoreAnchorScope;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20980916wm implements C07VH {
    public final RevLinkStreamInteractScope a;
    public RevLinkCoreAnchorScope b;

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZJ(4, "xuzr_log", "AnchorCoreLaunchService onStart", null);
        RevLinkStreamInteractScope streamInteractScope = this.a;
        Intrinsics.checkNotNullParameter(streamInteractScope, "streamInteractScope");
        RevLinkCoreAnchorScope.__ScopeImpl __scopeimpl = new RevLinkCoreAnchorScope.__ScopeImpl(streamInteractScope);
        __scopeimpl.__buildScope();
        this.b = __scopeimpl;
        C21234017wV.LIZ(__scopeimpl);
    }

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZJ(4, "xuzr_log", "AnchorCoreLaunchService onStop", null);
        RevLinkCoreAnchorScope revLinkCoreAnchorScope = this.b;
        if (revLinkCoreAnchorScope != null) {
            C20981016wn.LIZIZ(revLinkCoreAnchorScope);
        }
        this.b = null;
    }

    public C20980916wm(RevLinkStreamInteractScope streamInteractScope) {
        Intrinsics.checkNotNullParameter(streamInteractScope, "streamInteractScope");
        this.a = streamInteractScope;
    }
}
