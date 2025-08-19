package X;

import com.bytedance.android.live.liveinteract.plantform.AnchorRtcLinkerContext;

/* renamed from: X.0C8L, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C8L {
    public static final /* synthetic */ C0C8L LIZ = new C0C8L();

    public static InterfaceC304490Bps LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("rtc_anchor_linker_service");
        if (!(c1627510sLSLJFF instanceof AnchorRtcLinkerContext)) {
            c1627510sLSLJFF = null;
        }
        AnchorRtcLinkerContext anchorRtcLinkerContext = (AnchorRtcLinkerContext) c1627510sLSLJFF;
        if (anchorRtcLinkerContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) anchorRtcLinkerContext.b.LIZ(anchorRtcLinkerContext, AnchorRtcLinkerContext.c[0])) == null) {
            return null;
        }
        return (InterfaceC304490Bps) interfaceC1702506eq.getValue();
    }
}
