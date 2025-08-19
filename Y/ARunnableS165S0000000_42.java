package Y;

import com.ss.android.common.applog.AppLog;

/* loaded from: classes38.dex */
public class ARunnableS165S0000000_42 implements Runnable {
    public final int $t;

    public static final void run$1(ARunnableS165S0000000_42 aRunnableS165S0000000_42) {
    }

    public static final void run$2(ARunnableS165S0000000_42 aRunnableS165S0000000_42) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                AppLog.flush();
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS165S0000000_42(int i) {
        this.$t = i;
    }
}
