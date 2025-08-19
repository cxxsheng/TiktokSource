package X;

import com.bytedance.scalpel.slowlaunch.SlowLaunchTracer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0il7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1259020il7 implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("cold_boot_application_attach_to_create", true);
        c1259950imc.LIZLLL("cold_boot_application_create_duration", true);
        c1259950imc.LJIIJ = System.currentTimeMillis();
        C1241500iIr.LJ("cold_boot_application_attach_to_create");
        C1241500iIr.LIZIZ("cold_boot_application_create_duration");
        SlowLaunchTracer.LIZIZ.LIZJ("cold_boot_application_create_duration");
    }
}
