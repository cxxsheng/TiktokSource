package X;

import com.bytedance.android.livesdk.revenue.host.RevHostPluginType;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdk.revenue.monitor.EventType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645870sp4 {
    public static boolean LIZ() {
        return ((InterfaceC21215117tS) C1486680ogJ.LIZ(InterfaceC21215117tS.class)).NC0(RevHostPluginType.LivePcdnDouyin).LIZIZ();
    }

    public static void LIZIZ(String name, boolean z) {
        boolean z2 = C1641790siU.LIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.PCDN);
        c1641780siT.LIZIZ(EventType.BUSSINESS_API_CALL);
        new C406200FpX(c1640980shB.LIZ).LIZ("name", name);
        new C406200FpX(c1640980shB.LIZIZ).LIZ("result", Boolean.valueOf(z));
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_pcdn_load", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }
}
