package X;

import com.bytedance.android.live.liveinteract.interact.audience.context.InteractAnchorContext;

/* renamed from: X.0Bdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297010Bdo {
    public static final /* synthetic */ C297010Bdo LIZ = new C297010Bdo();

    public static InterfaceC295540BbR LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("interact_anchor_service");
        if (!(c1627510sLSLJFF instanceof InteractAnchorContext)) {
            c1627510sLSLJFF = null;
        }
        InteractAnchorContext interactAnchorContext = (InteractAnchorContext) c1627510sLSLJFF;
        if (interactAnchorContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) interactAnchorContext.b.LIZ(interactAnchorContext, InteractAnchorContext.c[0])) == null) {
            return null;
        }
        return (InterfaceC295540BbR) interfaceC1702506eq.getValue();
    }
}
