package Y;

import android.animation.ValueAnimator;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.util.LiveKtvMidiRenderElementFpsAnimator;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class AUListenerS22S0100100_15 implements ValueAnimator.AnimatorUpdateListener {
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

    public AUListenerS22S0100100_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS22S0100100_15 aUListenerS22S0100100_15, ValueAnimator valueAnimator) {
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList;
        long j = aUListenerS22S0100100_15.j1;
        LiveDegradeFpsAnimator liveDegradeFpsAnimator = (LiveDegradeFpsAnimator) aUListenerS22S0100100_15.l0;
        if (j % liveDegradeFpsAnimator.mFpsConfig == 0 && (arrayList = liveDegradeFpsAnimator.mUpdateListeners) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((LiveDegradeFpsAnimator) aUListenerS22S0100100_15.l0).mUpdateListeners.get(i).onAnimationUpdate(valueAnimator);
            }
        }
        aUListenerS22S0100100_15.j1++;
    }

    public static final void onAnimationUpdate$1(AUListenerS22S0100100_15 aUListenerS22S0100100_15, ValueAnimator valueAnimator) {
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList;
        long j = aUListenerS22S0100100_15.j1;
        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimator = (LiveKtvMidiRenderElementFpsAnimator) aUListenerS22S0100100_15.l0;
        if (j % liveKtvMidiRenderElementFpsAnimator.a == 0 && (arrayList = liveKtvMidiRenderElementFpsAnimator.b) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((LiveKtvMidiRenderElementFpsAnimator) aUListenerS22S0100100_15.l0).b.get(i).onAnimationUpdate(valueAnimator);
            }
        }
        aUListenerS22S0100100_15.j1++;
    }
}
