package X;

import android.os.SystemClock;
import com.bytedance.scalpel.slowlaunch.SlowLaunchTracer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0il6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1259010il6 implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("cold_boot_application_create_duration", true);
        c1259950imc.LIZLLL("cold_boot_application_to_main", true);
        c1259950imc.LJIIJJI = System.currentTimeMillis();
        c1259950imc.LJJI = SystemClock.uptimeMillis();
        C1241500iIr.LJ("cold_boot_application_create_duration");
        C1241500iIr.LIZIZ("cold_boot_application_to_main");
        if (C19909912oQ.LIZ) {
            C19909912oQ.LJFF = System.currentTimeMillis();
        }
        SlowLaunchTracer slowLaunchTracer = SlowLaunchTracer.LIZIZ;
        slowLaunchTracer.LIZLLL();
        slowLaunchTracer.LJ("cold_boot_application_create_duration");
    }
}
