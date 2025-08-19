package X;

import android.os.Process;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265180iv3 extends AbstractC1265210iv6 {
    public final RunnableC1265200iv5 LJ;
    public final AtomicInteger LJFF;
    public long LJI;
    public long LJII;
    public volatile boolean LJIIIIZZ;

    public final void LJFF() {
        File[] fileArrListFiles;
        if (this.LJFF.decrementAndGet() > 0) {
            return;
        }
        if (this.LJII == 0) {
            C1265100iuv c1265100iuv = this.LIZ;
            int iMyPid = Process.myPid();
            long j = this.LIZJ;
            File file = null;
            if (c1265100iuv.LIZLLL.exists() && (fileArrListFiles = c1265100iuv.LIZLLL.listFiles(new C1266650ixQ())) != null) {
                int length = fileArrListFiles.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    File file2 = fileArrListFiles[i];
                    if (C1265100iuv.LIZLLL(file2.getName()) == iMyPid && Math.abs(j - C1265100iuv.LIZJ(file2.getName())) <= 35000) {
                        file = file2;
                        break;
                    }
                    i++;
                }
            }
            synchronized (this) {
                this.LJII = LIZJ(file);
            }
        }
        if (this.LJII != 0) {
            HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0iv2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1265070ius.LIZLLL(this.a);
                }
            }, 120000L);
        } else {
            if (!this.LJIIIIZZ) {
                return;
            }
            C1265070ius.LIZLLL(this);
            if (this.LJFF.decrementAndGet() >= 0) {
                return;
            }
            C1265480ivX.LJ(this.LIZIZ);
        }
    }

    @Override // X.AbstractC1265210iv6
    public final boolean LIZIZ(boolean z) {
        if (z) {
            if (this.LJI != 0) {
                return true;
            }
            return false;
        }
        if (this.LJII != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0iv5] */
    public C1265180iv3(C1265100iuv c1265100iuv, File file, long j, boolean z) {
        super(c1265100iuv, file, j, z);
        this.LJFF = new AtomicInteger(0);
        this.LJ = new Runnable() { // from class: X.0iv5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1265180iv3 c1265180iv3 = this.a;
                c1265180iv3.LJIIIIZZ = true;
                c1265180iv3.LJFF.incrementAndGet();
                c1265180iv3.LJFF();
            }
        };
    }

    @Override // X.AbstractC1265210iv6
    public final void LJ(long j, boolean z, File file, int i) {
        if (this.LJFF.incrementAndGet() <= 0) {
            return;
        }
        if (z) {
            synchronized (this) {
                this.LJI = j;
            }
            if (this.LJII == 0) {
                HandlerThreadC1252510iac.postDelayed(this.LJ, 35000L);
            }
        } else {
            if (this.LJI != 0) {
                HandlerThreadC1252510iac.removeCallbacks(this.LJ);
            }
            synchronized (this) {
                this.LJII = LIZJ(file);
            }
        }
        LIZLLL(i);
        if (file != null) {
            AbstractC1265210iv6.LIZ(file);
        }
        LJFF();
    }
}
