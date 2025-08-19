package Y;

import X.C2366721Hdz;
import X.ChoreographerFrameCallbackC2368171HgK;
import android.animation.ValueAnimator;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.seekbar.RangeSeekBar;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.seekbar.SeekBar;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.lottie.LottieDrawable;

/* loaded from: classes49.dex */
public class AUListenerS234S0100000_52 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public AUListenerS234S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS234S0100000_52 aUListenerS234S0100000_52, ValueAnimator valueAnimator) {
        ((SeekBar) aUListenerS234S0100000_52.l0).LJJII = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        RangeSeekBar rangeSeekBar = ((SeekBar) aUListenerS234S0100000_52.l0).LJJIJL;
        if (rangeSeekBar != null) {
            rangeSeekBar.invalidate();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS234S0100000_52 aUListenerS234S0100000_52, ValueAnimator valueAnimator) {
        ((com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar) aUListenerS234S0100000_52.l0).LJJIII = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar rangeSeekBar = ((com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar) aUListenerS234S0100000_52.l0).LJJIJLIJ;
        if (rangeSeekBar != null) {
            rangeSeekBar.invalidate();
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS234S0100000_52 aUListenerS234S0100000_52, ValueAnimator valueAnimator) {
        float f;
        LottieDrawable lottieDrawable = (LottieDrawable) aUListenerS234S0100000_52.l0;
        C2366721Hdz c2366721Hdz = lottieDrawable.j;
        if (c2366721Hdz != null) {
            ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = lottieDrawable.c;
            LottieComposition lottieComposition = choreographerFrameCallbackC2368171HgK.j;
            if (lottieComposition == null) {
                f = 0.0f;
            } else {
                float f2 = choreographerFrameCallbackC2368171HgK.f;
                float f3 = lottieComposition.LJIIIZ;
                f = (f2 - f3) / (lottieComposition.LJIIJ - f3);
            }
            c2366721Hdz.LJIIIZ(f);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS234S0100000_52 aUListenerS234S0100000_52, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.aweme.views.seekbar.SeekBar) aUListenerS234S0100000_52.l0).LJJII = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.ss.android.ugc.aweme.views.seekbar.RangeSeekBar rangeSeekBar = ((com.ss.android.ugc.aweme.views.seekbar.SeekBar) aUListenerS234S0100000_52.l0).LJJIJL;
        if (rangeSeekBar != null) {
            rangeSeekBar.invalidate();
        }
    }
}
