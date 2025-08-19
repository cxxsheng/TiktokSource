package X;

import com.bytedance.scalpel.slowlaunch.SlowLaunchTracer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0il5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1259000il5 implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("cold_boot_application_attach_duration", true);
        c1259950imc.LIZLLL("cold_boot_application_attach_to_create", true);
        c1259950imc.LJIIIZ = System.currentTimeMillis();
        C1241500iIr.LJ("cold_boot_application_attach_duration");
        C1241500iIr.LIZIZ("cold_boot_application_attach_to_create");
        SlowLaunchTracer slowLaunchTracer = SlowLaunchTracer.LIZIZ;
        slowLaunchTracer.LJI();
        slowLaunchTracer.LJ("cold_boot_application_attach_duration");
    }
}
