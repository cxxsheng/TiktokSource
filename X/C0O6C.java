package X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import com.bytedance.android.ec.window.base.common.uiext.WindowAnimationProvider;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KFunction;

/* renamed from: X.0O6C, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O6C {
    public static final Integer[] LIZ = {1, 2, 4};

    public static final Animation LIZIZ(boolean z, boolean z2) {
        float f;
        if (z2) {
            f = 0.8f;
        } else {
            f = 1.2f;
        }
        if (z) {
            return new ScaleAnimation(f, 1.0f, f, 1.0f, 1, 0.5f, 1, 0.5f);
        }
        return new ScaleAnimation(1.0f, f, 1.0f, f, 1, 0.5f, 1, 0.5f);
    }

    public static final void LIZ(int i, long j, final View view, boolean z) {
        final int i2;
        Animation animation;
        if ((i & 7) == 0) {
            return;
        }
        view.clearAnimation();
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setDuration(j);
        Integer[] numArr = LIZ;
        int i3 = 0;
        do {
            int iIntValue = numArr[i3].intValue();
            if ((i & iIntValue) == iIntValue) {
                Map<Integer, KFunction<Animation>> map = WindowAnimationProvider.LIZ;
                KFunction<Animation> kFunction = WindowAnimationProvider.LIZ.get(Integer.valueOf(iIntValue));
                if (kFunction != null) {
                    animation = (Animation) ((Function1) kFunction).invoke(Boolean.valueOf(z));
                } else {
                    animation = null;
                }
                animationSet.addAnimation(animation);
            }
            i3++;
        } while (i3 < 3);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(0);
        view.startAnimation(animationSet);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0O6D
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation2) {
                view.setVisibility(i2);
            }
        });
    }
}
