package Y;

import X.C14SL;
import X.C171O;
import X.C17HH;
import X.C17HI;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.revlink.impl.pk.feedview.FeedPkLynxWidget;

/* loaded from: classes39.dex */
public class ARunnableS92S0300000_43 implements Runnable {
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

    public static final void run$0(ARunnableS92S0300000_43 aRunnableS92S0300000_43) {
        C17HI c17hi = (C17HI) aRunnableS92S0300000_43.l0;
        c17hi.LIZ.LIZJ((C17HH) aRunnableS92S0300000_43.l1, (C14SL) aRunnableS92S0300000_43.l2);
    }

    public static final void run$1(ARunnableS92S0300000_43 aRunnableS92S0300000_43) {
        FeedPkLynxWidget feedPkLynxWidget = (FeedPkLynxWidget) aRunnableS92S0300000_43.l0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aRunnableS92S0300000_43.l1;
        View view = (View) aRunnableS92S0300000_43.l2;
        C171O.LIZ(feedPkLynxWidget.v, layoutParams, feedPkLynxWidget.a.getWidth(), feedPkLynxWidget.a.getHeight());
        feedPkLynxWidget.LJFF(feedPkLynxWidget.v, layoutParams, feedPkLynxWidget.a, view);
    }

    public ARunnableS92S0300000_43(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
