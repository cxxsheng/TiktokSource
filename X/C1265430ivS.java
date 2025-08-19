package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0ivS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265430ivS {
    public static volatile boolean LJJIIJZLJL;
    public final File LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final AtomicBoolean LJI = new AtomicBoolean(false);
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIJ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIJJI = new AtomicBoolean(false);
    public final AtomicBoolean LJIIL = new AtomicBoolean(false);
    public final AtomicBoolean LJIILIIL = new AtomicBoolean(false);
    public final AtomicBoolean LJIILJJIL = new AtomicBoolean(false);
    public final AtomicBoolean LJIILL = new AtomicBoolean(false);
    public final AtomicBoolean LJIILLIIL = new AtomicBoolean(false);
    public final AtomicBoolean LJIIZILJ = new AtomicBoolean(false);
    public final AtomicBoolean LJIJ = new AtomicBoolean(false);
    public final AtomicBoolean LJIJI = new AtomicBoolean(false);
    public final AtomicBoolean LJIJJ = new AtomicBoolean(false);
    public final AtomicBoolean LJIJJLI = new AtomicBoolean(false);
    public final AtomicBoolean LJIL = new AtomicBoolean(false);
    public final AtomicBoolean LJJ = new AtomicBoolean(false);
    public final AtomicBoolean LJJI = new AtomicBoolean(false);
    public final AtomicBoolean LJJIFFI = new AtomicBoolean(false);
    public boolean LJJII = false;
    public final AtomicBoolean LJJIII = new AtomicBoolean(false);
    public final AtomicBoolean LJJIIJ = new AtomicBoolean(false);

    public final void finalize() {
        NativeBridge.LIZLLL(this.LIZLLL);
    }

    public final void LIZ(boolean z) {
        if (z) {
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iw0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (this.a.LJIIJJI.compareAndSet(false, true)) {
                            C1268740j0n.LIZJ.LIZJ(this.a.LIZ);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrDumper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C1263980it7.LIZIZ("dumpLooperMessages", th);
                    }
                }
            });
            return;
        }
        try {
            if (!this.LJIIJJI.compareAndSet(false, true)) {
                return;
            }
            C1268740j0n.LIZJ.LIZJ(this.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrDumper", "dumpLooperMessages", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZIZ("dumpLooperMessages", th);
        }
    }

    public C1265430ivS(long j, File file, boolean z) {
        this.LIZ = file;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = NativeBridge.LJFF(file.getAbsolutePath());
    }
}
