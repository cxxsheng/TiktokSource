package X;

import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvAnchorDataContext;

/* renamed from: X.0CBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313880CBz {
    public static final /* synthetic */ C313880CBz LIZ = new C313880CBz();

    public static InterfaceC313930CCe LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("ktv_room_anchor_context");
        if (!(c1627510sLSLJFF instanceof KtvAnchorDataContext)) {
            c1627510sLSLJFF = null;
        }
        KtvAnchorDataContext ktvAnchorDataContext = (KtvAnchorDataContext) c1627510sLSLJFF;
        if (ktvAnchorDataContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) ktvAnchorDataContext.b.LIZ(ktvAnchorDataContext, KtvAnchorDataContext.c[0])) == null) {
            return null;
        }
        return (InterfaceC313930CCe) interfaceC1702506eq.getValue();
    }
}
