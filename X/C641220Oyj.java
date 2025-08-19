package X;

import android.content.Context;
import com.bytedance.android.livelinksdk.statistic.RemoteUserStatistics;
import com.ss.bytertc.engine.type.LocalVideoStats;
import java.lang.ref.WeakReference;

/* renamed from: X.0Oyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C641220Oyj implements InterfaceC640380OxN {
    public final C641280Oyp LIZ;
    public final RemoteUserStatistics LIZIZ;
    public final C641430Oz4 LIZJ;
    public final boolean LIZLLL;

    public final void LIZJ() {
        C641280Oyp c641280Oyp = this.LIZ;
        if (c641280Oyp != null) {
            synchronized (c641280Oyp) {
            }
        }
    }

    public final void LIZ() {
        C641660OzR c641660OzRLIZIZ = LIZIZ();
        if (c641660OzRLIZIZ != null && c641660OzRLIZIZ.LIZIZ == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c641660OzRLIZIZ.LIZIZ = jCurrentTimeMillis;
            long j = c641660OzRLIZIZ.LIZ;
            if (j != 0) {
                c641660OzRLIZIZ.LIZJ = jCurrentTimeMillis - j;
            }
        }
    }

    public final C641660OzR LIZIZ() {
        if (!this.LIZLLL) {
            return null;
        }
        C641280Oyp c641280Oyp = this.LIZ;
        if (c641280Oyp.LJIILLIIL == null) {
            c641280Oyp.LJIILLIIL = new C641660OzR();
        }
        return c641280Oyp.LJIILLIIL;
    }

    public final void LJFF(WeakReference<InterfaceC641770Ozc> weakReference) {
        C641280Oyp c641280Oyp = this.LIZ;
        if (c641280Oyp != null) {
            synchronized (c641280Oyp) {
                c641280Oyp.LJIILL = weakReference;
            }
        }
    }

    public final void LJ(LocalVideoStats localVideoStats) {
        C641280Oyp c641280Oyp = this.LIZ;
        if (c641280Oyp != null) {
            synchronized (c641280Oyp) {
                float f = localVideoStats.sentFrameRate;
                float f2 = c641280Oyp.LJIIIIZZ;
                int i = c641280Oyp.LJII;
                float f3 = i;
                int i2 = i + 1;
                float f4 = i2;
                c641280Oyp.LJIIIIZZ = (f + (f2 * f3)) / f4;
                c641280Oyp.LJIIIZ = (localVideoStats.encoderOutputFrameRate + (c641280Oyp.LJIIIZ * f3)) / f4;
                c641280Oyp.LJII = i2;
            }
        }
    }

    public final void LIZLLL(int i, int i2) {
        C641280Oyp c641280Oyp = this.LIZ;
        if (c641280Oyp != null) {
            synchronized (c641280Oyp) {
                c641280Oyp.LJIIJJI = i;
                c641280Oyp.LJIIL = i2;
                c641280Oyp.LJIILIIL++;
            }
        }
    }

    public C641220Oyj(Context context, C641020OyP c641020OyP) {
        this.LIZLLL = c641020OyP.LJJL;
        boolean z = c641020OyP.LJJLI;
        boolean z2 = c641020OyP.LJJLIIIIJ;
        this.LIZ = new C641280Oyp();
        if (z) {
            this.LIZIZ = new RemoteUserStatistics();
        }
        if (z2) {
            this.LIZJ = new C641430Oz4(context);
        }
    }
}
