package X;

import X.AbstractC1287560jV9;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.apm.thread.AsyncEventManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jV7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1287540jV7<T extends AbstractC1287560jV9> extends AbstractC1287520jV5<T> {
    public volatile int LJ;
    public long LJFF;
    public int LJI;
    public long LJII;

    public abstract void LJIIIZ(double d, double d2);

    public abstract void LJIIJ(T t2, long j);

    @Override // X.C0H5V
    public final void LIZ() {
        if (this.LJ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJII(jCurrentTimeMillis - this.LJII, this.LIZJ);
            this.LJII = jCurrentTimeMillis;
        }
        this.LIZJ = true;
    }

    public final synchronized void LJIIIIZZ() {
        this.LJ--;
        if (this.LJ == 0) {
            LJII(System.currentTimeMillis() - this.LJII, this.LIZJ);
            this.LJII = -1L;
        }
    }

    @Override // X.C0H5V
    public final void onBack() {
        if (this.LJ > 0 && this.LJII > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJII(jCurrentTimeMillis - this.LJII, this.LIZJ);
            this.LJII = jCurrentTimeMillis;
        }
        this.LIZJ = false;
    }

    public AbstractC1287540jV7(String str) {
        super(str);
    }

    public final void LJII(final long j, final boolean z) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jV8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0H5R.LIZ.LIZLLL(new BatteryLogEntity(z, System.currentTimeMillis(), this.c.LIZ, j));
            }
        });
    }

    @Override // X.AbstractC1287520jV5
    public final void LJI(long j, long j2) {
        this.LJI = 0;
        this.LJFF = 0L;
        if (this.LJ > 0 && this.LJII > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJII(jCurrentTimeMillis - this.LJII, this.LIZJ);
            this.LJII = jCurrentTimeMillis;
        }
        super.LJI(j, j2);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        double d = this.LJFF;
        long j3 = this.LIZIZ;
        LJIIIZ((d / (jCurrentTimeMillis2 - j3)) * 60000.0d * 10.0d, (this.LJI / (jCurrentTimeMillis2 - j3)) * 60000.0d * 10.0d);
    }

    @Override // X.AbstractC1287520jV5
    public final void LJFF(T t2, long j, long j2) {
        this.LJI++;
        long j3 = t2.LIZ;
        if (j3 >= j) {
            j = j3;
        }
        long j4 = t2.LIZIZ;
        if (j4 > 0 && j2 >= j4) {
            j2 = j4;
        }
        LJIIJ(t2, j2 - j3);
        long j5 = j2 - j;
        if (j5 > 0) {
            this.LJFF += j5;
        }
    }
}
