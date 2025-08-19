package Y;

import X.C2273301Drh;
import X.InterfaceC2273311Dri;
import android.app.Activity;

/* loaded from: classes25.dex */
public class ARunnableS85S0300000_30 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void run$0(ARunnableS85S0300000_30 aRunnableS85S0300000_30) {
        C2273301Drh.LIZIZ((Activity) aRunnableS85S0300000_30.l0, (InterfaceC2273311Dri) aRunnableS85S0300000_30.l1, (String[]) aRunnableS85S0300000_30.l2);
    }

    public static final void run$1(ARunnableS85S0300000_30 aRunnableS85S0300000_30) {
        C2273301Drh.LIZ((Activity) aRunnableS85S0300000_30.l0, (InterfaceC2273311Dri) aRunnableS85S0300000_30.l1, (String[]) aRunnableS85S0300000_30.l2);
    }

    public ARunnableS85S0300000_30(Activity activity, InterfaceC2273311Dri interfaceC2273311Dri, String[] strArr, int i) {
        this.$t = i;
        this.l0 = activity;
        this.l1 = interfaceC2273311Dri;
        this.l2 = strArr;
    }
}
