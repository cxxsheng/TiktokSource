package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iv4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265190iv4 extends AbstractC1265210iv6 {
    public RunnableC1266330iwu LJ;
    public final AtomicInteger LJFF;

    @Override // X.AbstractC1265210iv6
    public final boolean LIZIZ(boolean z) {
        return false;
    }

    public final void LJFF() {
        if (this.LJFF.get() <= 0) {
            AbstractC1265210iv6.LIZ(new File(this.LIZIZ, "anr_info.txt"));
            HandlerThreadC1252510iac.removeCallbacks(this.LJ);
            this.LJ = null;
            C1265070ius.LIZLLL(this);
        }
    }

    public C1265190iv4(C1265100iuv c1265100iuv, File file, long j, boolean z) {
        super(c1265100iuv, file, j, z);
        this.LJFF = new AtomicInteger(2);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0iwu, java.lang.Runnable] */
    @Override // X.AbstractC1265210iv6
    public final void LJ(long j, boolean z, File file, int i) {
        if (this.LJFF.decrementAndGet() < 0) {
            return;
        }
        if (this.LJ == null) {
            ?? r2 = new Runnable() { // from class: X.0iwu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF.decrementAndGet();
                    this.a.LJFF();
                }
            };
            this.LJ = r2;
            HandlerThreadC1252510iac.postDelayed(r2, 120000L);
        }
        if (file != null && file.exists()) {
            LIZJ(file);
        }
        LIZLLL(i);
        if (!new File(this.LIZIZ, "anr_info.txt").exists()) {
            C1265480ivX.LJI(new File(this.LIZIZ, "anr_info.txt"), "silent anr no anr info");
        }
        LJFF();
    }
}
