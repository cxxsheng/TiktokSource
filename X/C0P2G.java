package X;

import kotlin.jvm.internal.ALambdaS233S1100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2G, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2G {
    public static final C642390P1m LIZ(InterfaceC642470P1u service, InterfaceC642410P1o rtcEngine, String roomId) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(rtcEngine, "rtcEngine");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C642390P1m c642390P1m = new C642390P1m(rtcEngine, roomId);
        C0P2I c0p2i = new C0P2I();
        c0p2i.LIZ = new ALambdaS233S1100000_15(service, roomId, 0);
        C0P2H c0p2h = new C0P2H();
        c0p2h.LIZ = new ALambdaS233S1100000_15(service, roomId, 1);
        c642390P1m.LIZ.setRTCRoomEventHandler(c0p2i);
        c642390P1m.LIZ.setRTCRoomEventHandlerEx(c0p2h);
        return c642390P1m;
    }
}
