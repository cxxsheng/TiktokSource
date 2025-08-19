package Y;

import X.C1609350rsA;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.widget.ImageView;
import com.bytedance.android.live.revenue.common.utils.LiveDegradeFpsAnimator;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes27.dex */
public class AUListenerS23S0100100_32 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public AUListenerS23S0100100_32(LiveDegradeFpsAnimator liveDegradeFpsAnimator, int i) {
        this.$t = i;
        this.l0 = liveDegradeFpsAnimator;
    }

    public static final void onAnimationUpdate$0(AUListenerS23S0100100_32 aUListenerS23S0100100_32, ValueAnimator valueAnimator) {
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList;
        long j = aUListenerS23S0100100_32.j1;
        LiveDegradeFpsAnimator liveDegradeFpsAnimator = (LiveDegradeFpsAnimator) aUListenerS23S0100100_32.l0;
        if (j % liveDegradeFpsAnimator.mFpsConfig == 0 && (arrayList = liveDegradeFpsAnimator.mUpdateListeners) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((LiveDegradeFpsAnimator) aUListenerS23S0100100_32.l0).mUpdateListeners.get(i).onAnimationUpdate(valueAnimator);
            }
        }
        aUListenerS23S0100100_32.j1++;
    }

    public static final void onAnimationUpdate$1(AUListenerS23S0100100_32 aUListenerS23S0100100_32, ValueAnimator it) {
        int alpha;
        Integer num;
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C1609350rsA) aUListenerS23S0100100_32.l0).LJFF;
        if (imageView == null) {
            return;
        }
        if (new LongRange(0L, 250L).contains(it.getCurrentPlayTime())) {
            C1609350rsA c1609350rsA = (C1609350rsA) aUListenerS23S0100100_32.l0;
            Object animatedValue = it.getAnimatedValue("iconScale");
            if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = ((C1609350rsA) aUListenerS23S0100100_32.l0).LIZJ;
            }
            c1609350rsA.LIZJ = fFloatValue;
        }
        long j = aUListenerS23S0100100_32.j1;
        if (new LongRange(j - (j / 4), j).contains(it.getCurrentPlayTime())) {
            Object animatedValue2 = it.getAnimatedValue("iconAlpha");
            if ((animatedValue2 instanceof Integer) && (num = (Integer) animatedValue2) != null) {
                alpha = num.intValue();
            } else {
                alpha = (int) (imageView.getAlpha() * 255);
            }
            imageView.setAlpha(alpha / 255.0f);
        }
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue3;
        C1609350rsA c1609350rsA2 = (C1609350rsA) aUListenerS23S0100100_32.l0;
        imageView.setTranslationX(pointF.x - (c1609350rsA2.LIZ.LIZ * 0.5f));
        imageView.setTranslationY(pointF.y - (c1609350rsA2.LIZ.LIZIZ * 0.5f));
        imageView.setScaleX(c1609350rsA2.LIZJ);
        imageView.setScaleY(c1609350rsA2.LIZJ);
    }

    public AUListenerS23S0100100_32(C1609350rsA c1609350rsA, long j, int i) {
        this.$t = i;
        this.l0 = c1609350rsA;
        this.j1 = j;
    }
}
