package X;

import com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.SubTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.ALambdaS338S0300000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;

/* renamed from: X.0Vnl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812780Vnl {
    public static volatile TicketGuardManager LIZ;
    public static final C812780Vnl LIZIZ = new C812780Vnl();

    public static void LIZ(InterfaceC812920Vnz interfaceC812920Vnz) {
        TicketGuardManager subTicketGuardManager;
        boolean zLIZJ = C440050H7g.LIZJ.LIZJ(interfaceC812920Vnz.getApplicationContext());
        if (LIZ == null) {
            synchronized (LIZIZ) {
                if (LIZ == null) {
                    C812910Vny.LIZIZ("TicketGuardFramework", "ticket guard init");
                    if (!zLIZJ) {
                        subTicketGuardManager = new SubTicketGuardManager();
                    } else {
                        subTicketGuardManager = new MainTicketGuardManager();
                    }
                    LIZ = subTicketGuardManager;
                    C0VZR.LIZ = subTicketGuardManager;
                    C812800Vnn.LIZ = subTicketGuardManager;
                    subTicketGuardManager.LJJIJ(interfaceC812920Vnz);
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(InterfaceC812920Vnz interfaceC812920Vnz, C812730Vng c812730Vng) {
        LIZ(interfaceC812920Vnz);
        TicketGuardManager ticketGuardManager = LIZ;
        if (ticketGuardManager != null) {
            ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(ticketGuardManager, c812730Vng, 7);
            ticketGuardManager.LJJIJ(interfaceC812920Vnz);
            ticketGuardManager.LJJII(new C812790Vnm(new ALambdaS293S0300000_19(ticketGuardManager, aLambdaS544S0200000_19, (Function2) null, 2)));
        }
    }

    @JvmStatic
    public static final void LIZIZ(InterfaceC812920Vnz interfaceC812920Vnz, Function1<? super Boolean, Unit> function1) {
        if (!C804630Vac.LIZ(C804610Vaa.LIZ.LJFF)) {
            C804610Vaa.LIZ = C804620Vab.LIZ(C804610Vaa.LIZ, 0L, 0L, 0L, 0L, 0L, System.currentTimeMillis(), 223);
        }
        LIZ(interfaceC812920Vnz);
        TicketGuardManager ticketGuardManager = LIZ;
        if (ticketGuardManager != null) {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            C812910Vny.LIZ("TicketGuardManager", "tryInit start");
            AFLambdaS317S0000000_19 aFLambdaS317S0000000_19 = AFLambdaS317S0000000_19.get$arr$(99);
            ALambdaS338S0300000_19 aLambdaS338S0300000_19 = new ALambdaS338S0300000_19(ticketGuardManager, atomicInteger, function1, 0);
            ticketGuardManager.LJJIJ(interfaceC812920Vnz);
            ticketGuardManager.LJJII(new C812790Vnm(new ALambdaS293S0300000_19(ticketGuardManager, aFLambdaS317S0000000_19, aLambdaS338S0300000_19, 2)));
        }
    }
}
