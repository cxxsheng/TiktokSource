package Y;

import X.C1603090ri4;
import X.C1610850rua;
import X.C1610890rue;
import X.C1639130seC;
import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class ARunnableS41S0101000_32 implements Runnable {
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

    public static final void run$1(ARunnableS41S0101000_32 aRunnableS41S0101000_32) {
        C1603090ri4 c1603090ri4 = (C1603090ri4) aRunnableS41S0101000_32.l0;
        int scrollX = aRunnableS41S0101000_32.i1;
        if (c1603090ri4.c.getScrollX() != 0 && C1639130seC.LIZ(c1603090ri4.getContext())) {
            scrollX = c1603090ri4.c.getScrollX() - scrollX;
        }
        ObjectAnimator duration = ObjectAnimator.ofInt(c1603090ri4.c, "scrollX", scrollX).setDuration(1200L);
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
    }

    public static final void run$0(ARunnableS41S0101000_32 aRunnableS41S0101000_32) {
        C1610850rua c1610850rua = (C1610850rua) aRunnableS41S0101000_32.l0;
        int scrollX = aRunnableS41S0101000_32.i1;
        if (c1610850rua.a.isViewValid()) {
            if (c1610850rua.a.c.getScrollX() != 0 && C1639130seC.LIZ(c1610850rua.a.context)) {
                scrollX = c1610850rua.a.c.getScrollX() - scrollX;
            }
            ObjectAnimator duration = ObjectAnimator.ofInt(c1610850rua.a.c, "scrollX", scrollX).setDuration(2000L);
            duration.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(duration, new C1610890rue(c1610850rua));
            duration.start();
        }
    }

    public ARunnableS41S0101000_32(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
