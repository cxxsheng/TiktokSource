package Y;

import X.C11NB;
import X.C11NV;
import X.C11UO;
import X.C19550511Ue;
import X.RunnableC19536811Ox;
import com.ss.android.downloadlib.TTDownloader;

/* loaded from: classes35.dex */
public class ARunnableS42S1000000_39 implements Runnable {
    public final int $t;
    public String s0;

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

    public static final void run$0(ARunnableS42S1000000_39 aRunnableS42S1000000_39) {
        TTDownloader.inst(C11NB.LIZ()).cancel(aRunnableS42S1000000_39.s0, true);
    }

    public static final void run$1(ARunnableS42S1000000_39 aRunnableS42S1000000_39) {
        String str = aRunnableS42S1000000_39.s0;
        C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(C11NV.LIZ());
        c19550511UeLIZLLL.getClass();
        C11UO.LIZ(new RunnableC19536811Ox(c19550511UeLIZLLL, str));
    }

    public ARunnableS42S1000000_39(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
