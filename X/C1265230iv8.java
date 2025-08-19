package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.dumper.LocaleInfo;
import com.bytedance.crash.dumper.MemoryInfo;
import com.bytedance.crash.dumper.Scraps;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0iv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265230iv8 {
    public final File LIZ;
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
    public long LIZIZ = 0;
    public CrashType LIZJ = CrashType.UNKNOWN;
    public int LIZLLL = 0;

    public C1265230iv8(File file) {
        this.LIZ = file;
    }

    public final void LIZ(int i, long j, boolean z, boolean z2, boolean z3) {
        InterfaceC1264110itK bodyDumper;
        CrashType crashType = CrashType.NATIVE;
        if (j != 0) {
            long j2 = this.LIZIZ;
            if (j2 == 0 || j2 > j) {
                this.LIZIZ = j;
                this.LIZJ = crashType;
            }
        }
        this.LIZLLL = i;
        try {
            if (this.LJFF.compareAndSet(false, true)) {
                C1265500ivZ.LIZ(this.LIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.cr.CrashDumper", "dumpCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZIZ("dumpCommonParams", th);
        }
        if (this.LJI.compareAndSet(false, true)) {
            LocaleInfo.dump(this.LIZ);
        }
        if (this.LJII.compareAndSet(false, true)) {
            C1265360ivL.LIZ(this.LIZ);
            C1265360ivL.LIZIZ(this.LIZ);
        }
        if (this.LJIIIIZZ.compareAndSet(false, true)) {
            MemoryInfo.LIZ(this.LIZ);
        }
        if (this.LJIIIZ.compareAndSet(false, true)) {
            Scraps.dump(this.LIZ);
        }
        if (z3) {
            try {
                if (this.LJIIJ.compareAndSet(false, true)) {
                    C1268740j0n.LIZJ.LIZJ(this.LIZ);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.cr.CrashDumper", "dumpLooperMessages", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (this.LJIIJJI.compareAndSet(false, true)) {
            C1265400ivP.LIZ(this.LIZ);
        }
        if (this.LJIIL.compareAndSet(false, true)) {
            C1265440ivT.LIZ(this.LIZ);
        }
        if (z && this.LJIILIIL.compareAndSet(false, true)) {
            File file = this.LIZ;
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            if (!allStackTraces.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(file.getAbsolutePath());
                sb.append("/");
                sb.append("all_thread_stacks");
                sb.append(".json");
                C1265780iw1 c1265780iw1 = new C1265780iw1(StringBuilderCache.release(sb));
                c1265780iw1.LJIIIZ();
                c1265780iw1.LJII("all_thread_stacks");
                c1265780iw1.LJIIIZ();
                c1265780iw1.LJII("thread_all_count");
                c1265780iw1.LIZIZ(allStackTraces.size());
                c1265780iw1.LJIIIIZZ();
                c1265780iw1.LJII("thread_stacks");
                c1265780iw1.LIZ('[');
                boolean z4 = true;
                for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                    StackTraceElement[] value = entry.getValue();
                    if (z4) {
                        z4 = false;
                    } else {
                        c1265780iw1.LJIIIIZZ();
                    }
                    c1265780iw1.LJIIIZ();
                    Thread key = entry.getKey();
                    c1265780iw1.LJII("thread_name");
                    c1265780iw1.LIZ.LIZ('\"');
                    c1265780iw1.LIZLLL(key.getName());
                    c1265780iw1.LIZ.LIZ('(');
                    c1265780iw1.LIZ.LIZJ(key.getId());
                    c1265780iw1.LIZ.LIZ(')');
                    c1265780iw1.LIZ('\"');
                    c1265780iw1.LJIIIIZZ();
                    c1265780iw1.LJII("thread_stack");
                    c1265780iw1.LIZ('[');
                    if (value.length > 0) {
                        for (int i2 = 0; i2 < value.length; i2++) {
                            StackTraceElement stackTraceElement = value[i2];
                            c1265780iw1.LIZ.LIZ('\"');
                            c1265780iw1.LIZLLL(stackTraceElement.getClassName());
                            c1265780iw1.LIZ.LIZ('.');
                            c1265780iw1.LIZLLL(stackTraceElement.getMethodName());
                            c1265780iw1.LIZ.LIZ('(');
                            c1265780iw1.LIZLLL(stackTraceElement.getFileName());
                            c1265780iw1.LIZ.LIZ(':');
                            c1265780iw1.LIZ.LIZIZ(stackTraceElement.getLineNumber());
                            c1265780iw1.LIZ.LIZ(')');
                            c1265780iw1.LIZ('\"');
                            if (i2 != value.length - 1) {
                                c1265780iw1.LJIIIIZZ();
                            }
                        }
                    } else {
                        c1265780iw1.LIZLLL("\"(Native Method)\"");
                    }
                    c1265780iw1.LIZ(']');
                    c1265780iw1.LJIIJ();
                }
                c1265780iw1.LIZ(']');
                c1265780iw1.LJIIJ();
                c1265780iw1.LJIIJ();
                c1265780iw1.LJI();
            }
        }
        if (this.LJIILJJIL.compareAndSet(false, true)) {
            C1265620ivl.LIZ(this.LIZ);
        }
        if (z2 && this.LJIILLIIL.compareAndSet(false, true)) {
            C1265630ivm.LIZ(this.LIZ);
        }
        if (MonitorManager.getAppMonitor() != null && (bodyDumper = MonitorManager.getAppMonitor().getBodyDumper()) != null && this.LJIJJ.compareAndSet(false, true)) {
            ((C1265380ivN) bodyDumper).LIZ(this.LIZ);
        }
        if (this.LJIIZILJ.compareAndSet(false, true)) {
            C1265350ivK.LIZIZ(this.LIZ, this.LIZJ, this.LIZLLL);
        }
        if (this.LJIJ.compareAndSet(false, true)) {
            C1264600iu7.LIZ(this.LIZ, this.LIZJ);
        }
        if (this.LJIJI.compareAndSet(false, true)) {
            C1264940iuf.LIZIZ();
        }
        if (this.LJIILL.compareAndSet(false, true)) {
            C1264480itv.LIZ(this.LIZ);
        }
    }
}
