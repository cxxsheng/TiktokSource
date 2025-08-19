package X;

import com.bytedance.android.live.liveinteract.interact.audience.context.InteractGuestContext;

/* renamed from: X.0Buy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307650Buy {
    public static final /* synthetic */ C307650Buy LIZ = new C307650Buy();

    public static InterfaceC307050Bu0 LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("interact_guest_service");
        if (!(c1627510sLSLJFF instanceof InteractGuestContext)) {
            c1627510sLSLJFF = null;
        }
        InteractGuestContext interactGuestContext = (InteractGuestContext) c1627510sLSLJFF;
        if (interactGuestContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) interactGuestContext.b.LIZ(interactGuestContext, InteractGuestContext.c[0])) == null) {
            return null;
        }
        return (InterfaceC307050Bu0) interfaceC1702506eq.getValue();
    }
}
