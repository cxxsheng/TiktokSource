package Y;

import X.InterfaceC1435540nLp;
import com.bytedance.android.livesdkapi.depend.model.Sticker;

/* loaded from: classes25.dex */
public class ARunnableS39S1200000_30 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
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

    public static final void run$0(ARunnableS39S1200000_30 aRunnableS39S1200000_30) {
        ((InterfaceC1435540nLp) aRunnableS39S1200000_30.l1).LJZI((Sticker) aRunnableS39S1200000_30.l2, aRunnableS39S1200000_30.s0);
    }

    public static final void run$1(ARunnableS39S1200000_30 aRunnableS39S1200000_30) {
        ((InterfaceC1435540nLp) aRunnableS39S1200000_30.l1).LJZI((Sticker) aRunnableS39S1200000_30.l2, aRunnableS39S1200000_30.s0);
    }

    public ARunnableS39S1200000_30(InterfaceC1435540nLp interfaceC1435540nLp, Sticker sticker, String str, int i) {
        this.$t = i;
        this.l1 = interfaceC1435540nLp;
        this.s0 = str;
        this.l2 = sticker;
    }
}
