package X;

import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14TJ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14TJ implements Runnable {
    public static final C14TJ a = new C14TJ();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ImExceptionMonitor.LJIILLIIL.LIZ = ImExceptionMonitor.LJIILLIIL.LIZIZ | ImExceptionMonitor.LJIILLIIL.LIZLLL;
        ImExceptionMonitor.LIZ.LJII(new Runnable() { // from class: X.14TI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (ImExceptionMonitor.LJIJ == ImExceptionMonitor.LJIILLIIL.LIZ) {
                    return;
                }
                ImExceptionMonitor.LJIJ = ImExceptionMonitor.LJIILLIIL.LIZ;
                if (ImExceptionMonitor.LJIILLIIL.LIZ > 0) {
                    String string = ImExceptionMonitor.LJIILLIIL.toString();
                    Npth.addTag("im_active_state", string);
                    IMModuleTag iMModuleTag = IMModuleTag.IM_EXCEPTION_MONITOR;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateCrashImActiveStateTag add tag key:im_active_state, value:");
                    sb.append(string);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return;
                }
                Npth.removeTag("im_active_state");
                IMLog2.LJIIJ(IMModuleTag.IM_EXCEPTION_MONITOR, "updateCrashImActiveStateTag remove tag key:im_active_state", null);
            }
        });
    }
}
