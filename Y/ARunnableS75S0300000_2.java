package Y;

import X.C04IE;
import X.C1420305aQ;
import X.C1420405aR;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;

/* loaded from: classes23.dex */
public class ARunnableS75S0300000_2 implements Runnable {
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
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS75S0300000_2 aRunnableS75S0300000_2) {
        C1420305aQ c1420305aQ = (C1420305aQ) aRunnableS75S0300000_2.l0;
        FrameLayout frameLayout = (FrameLayout) aRunnableS75S0300000_2.l1;
        View view = (View) aRunnableS75S0300000_2.l2;
        c1420305aQ.LJ.getClass();
        if (frameLayout.indexOfChild(view) == -1) {
            frameLayout.addView(view);
        }
    }

    public static final void run$1(ARunnableS75S0300000_2 aRunnableS75S0300000_2) {
        SmartImageView smartImageView = (SmartImageView) aRunnableS75S0300000_2.l0;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aRunnableS75S0300000_2.l1;
        Bitmap bitmap = (Bitmap) aRunnableS75S0300000_2.l2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        smartImageView.setImageDrawable(new BitmapDrawable((Resources) null, bitmap));
    }

    public static final void run$2(ARunnableS75S0300000_2 aRunnableS75S0300000_2) {
        C1420405aR c1420405aR = (C1420405aR) aRunnableS75S0300000_2.l0;
        FrameLayout frameLayout = (FrameLayout) aRunnableS75S0300000_2.l1;
        View view = (View) aRunnableS75S0300000_2.l2;
        c1420405aR.LJ.getClass();
        if (frameLayout.indexOfChild(view) == -1) {
            frameLayout.addView(view);
        }
    }

    public static final void run$3(ARunnableS75S0300000_2 aRunnableS75S0300000_2) {
        C04IE c04ie = (C04IE) aRunnableS75S0300000_2.l0;
        Object obj = aRunnableS75S0300000_2.l1;
        Runnable runnable = (Runnable) aRunnableS75S0300000_2.l2;
        if (obj == c04ie.a) {
            c04ie.LIZ();
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public ARunnableS75S0300000_2(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
