package X;

import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvGuestDataContext;

/* renamed from: X.0CC0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CC0 {
    public static final /* synthetic */ C0CC0 LIZ = new C0CC0();

    public static C0CC1 LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("voice_chat_guest_context");
        if (!(c1627510sLSLJFF instanceof KtvGuestDataContext)) {
            c1627510sLSLJFF = null;
        }
        KtvGuestDataContext ktvGuestDataContext = (KtvGuestDataContext) c1627510sLSLJFF;
        if (ktvGuestDataContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) ktvGuestDataContext.b.LIZ(ktvGuestDataContext, KtvGuestDataContext.c[0])) == null) {
            return null;
        }
        return (C0CC1) interfaceC1702506eq.getValue();
    }
}
