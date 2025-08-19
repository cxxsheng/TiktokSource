package Y;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.LongPressPanelIconSmartCircleImageView;

/* loaded from: classes45.dex */
public class ARunnableS13S0110000_4 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1;

    public static final void run$0(ARunnableS13S0110000_4 aRunnableS13S0110000_4) throws IllegalAccessException, IllegalArgumentException {
        super/*com.facebook.drawee.view.SimpleDraweeView*/.onVisibilityAggregated(aRunnableS13S0110000_4.z1);
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException {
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

    public static final void run$1(ARunnableS13S0110000_4 aRunnableS13S0110000_4) {
        long j;
        float f;
        View view = (View) aRunnableS13S0110000_4.l0;
        boolean z = aRunnableS13S0110000_4.z1;
        int height = (int) (view.getHeight() * 0.075f);
        if (z) {
            j = 300;
        } else {
            j = 100;
        }
        float[] fArr = new float[2];
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS3S0111000_4(height, view, z, 1));
        objectAnimatorOfFloat.setInterpolator(new EaseOutInterpolator());
        objectAnimatorOfFloat.start();
    }

    public ARunnableS13S0110000_4(View view, int i) {
        this.$t = i;
        this.l0 = view;
        this.z1 = true;
    }

    public ARunnableS13S0110000_4(LongPressPanelIconSmartCircleImageView longPressPanelIconSmartCircleImageView, boolean z, int i) {
        this.$t = i;
        this.l0 = longPressPanelIconSmartCircleImageView;
        this.z1 = z;
    }
}
