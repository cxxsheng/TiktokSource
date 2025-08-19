package Y;

import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.lynx.react.bridge.Callback;
import com.relax.relaxui.behaviors.scroll.UIScrollView;

/* loaded from: classes46.dex */
public class ARunnableS0S0200010_49 implements Runnable {
    public final int $t;
    public double d2;
    public Object l0;
    public Object l1;

    public static final void run$0(ARunnableS0S0200010_49 aRunnableS0S0200010_49) {
        LynxFoldViewNG.m568scrollBy$lambda0((LynxFoldViewNG) aRunnableS0S0200010_49.l0, aRunnableS0S0200010_49.d2, (Callback) aRunnableS0S0200010_49.l1);
    }

    public static final void run$1(ARunnableS0S0200010_49 aRunnableS0S0200010_49) {
        ((UIScrollView) aRunnableS0S0200010_49.l0).lambda$scrollBy$0(aRunnableS0S0200010_49.d2, (Callback) aRunnableS0S0200010_49.l1);
    }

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

    public ARunnableS0S0200010_49(Object obj, double d, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.d2 = d;
        this.l1 = obj2;
    }
}
