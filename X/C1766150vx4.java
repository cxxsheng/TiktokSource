package X;

import com.ss.android.common.applog.TeaAgent;
import com.ss.android.vesdk.VEABSetType;

/* renamed from: X.0vx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766150vx4 implements InterfaceC1766110vx0 {
    public static final C1766150vx4 LIZ = new C1766150vx4();

    public final C1765560vw7 LIZ() {
        C1765560vw7 c1765560vw7 = new C1765560vw7();
        c1765560vw7.LIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        C2268221DjV.LIZ().getApplicationService().getClass();
        c1765560vw7.LIZJ = TeaAgent.getServerDeviceId();
        c1765560vw7.LIZIZ = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        c1765560vw7.LIZLLL = VEABSetType.VEABSetType_MobileUGC;
        return c1765560vw7;
    }
}
