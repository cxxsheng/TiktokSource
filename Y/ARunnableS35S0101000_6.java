package Y;

import X.C0B2A;
import X.C1450070njG;
import X.C1450620nk9;
import X.C304780BqL;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;

/* loaded from: classes52.dex */
public class ARunnableS35S0101000_6 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS35S0101000_6 aRunnableS35S0101000_6) {
        C0B2A c0b2a = (C0B2A) aRunnableS35S0101000_6.l0;
        int i = aRunnableS35S0101000_6.i1;
        ViewGroup viewGroup = c0b2a.LIZIZ;
        if (viewGroup != null) {
            c0b2a.LJIILIIL = viewGroup.getRight();
            c0b2a.LJII(i);
        }
    }

    public static final void run$0(ARunnableS35S0101000_6 aRunnableS35S0101000_6) {
        C304780BqL c304780BqL = (C304780BqL) aRunnableS35S0101000_6.l0;
        int i = aRunnableS35S0101000_6.i1;
        if (c304780BqL.c != null) {
            c304780BqL.b.lambda$put$1("cmd_stop_live_broadcast", Integer.valueOf(i));
            ((C1450070njG) c304780BqL.c).vV(i);
        }
        LiveBroadcastBaseMonitor.LJ(0, null, true);
        LiveBroadcastBaseMonitor.LJFF(null, i, 6);
        C1450620nk9.LIZJ(c304780BqL.f1424t, 2);
    }

    public ARunnableS35S0101000_6(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
