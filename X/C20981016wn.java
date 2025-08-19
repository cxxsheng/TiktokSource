package X;

import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.link.core.RevLinkCoreAnchorScope;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20981016wn {
    public static final void LIZIZ(LinkScope linkScope) {
        Intrinsics.checkNotNullParameter(linkScope, "<this>");
        if (C21234017wV.LIZIZ(linkScope)) {
            C21234017wV.LIZJ(linkScope);
        }
    }

    public static final AnchorUILayoutManager LIZ(RevLinkStreamInteractScope revLinkStreamInteractScope) {
        RevLinkCoreAnchorScope revLinkCoreAnchorScope;
        Intrinsics.checkNotNullParameter(revLinkStreamInteractScope, "<this>");
        ScopeManager scopeManager = ScopeManager.LIZ;
        scopeManager.getClass();
        C20980916wm c20980916wm = (C20980916wm) ((C07VH) ScopeManager.LJFF(revLinkStreamInteractScope, C20980916wm.class));
        if (c20980916wm == null || (revLinkCoreAnchorScope = c20980916wm.b) == null) {
            return null;
        }
        scopeManager.getClass();
        return (AnchorUILayoutManager) ((C07VH) ScopeManager.LJFF(revLinkCoreAnchorScope, AnchorUILayoutManager.class));
    }
}
