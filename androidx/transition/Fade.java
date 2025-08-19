package androidx.transition;

import X.C0IU1;
import X.C2215481Bgd;
import X.C2215491Bge;
import X.C2231881CGx;
import X.C2232091CHs;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.transition.Transition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class Fade extends Visibility {
    public Fade() {
    }

    public Fade(int i) {
        setMode(i);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(C0IU1 c0iu1) {
        super.captureStartValues(c0iu1);
        Map<String, Object> map = c0iu1.LIZ;
        HashMap map2 = (HashMap) map;
        map2.put("android:fade:transitionAlpha", Float.valueOf(C2215481Bgd.LIZ.LIZ(c0iu1.LIZIZ)));
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2231881CGx.LJ);
        setMode(C2232091CHs.LIZLLL(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "fadingMode", 0, getMode()));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float getStartAlpha(C0IU1 c0iu1, float f) {
        Float f2;
        if (c0iu1 != null && (f2 = (Float) ((HashMap) c0iu1.LIZ).get("android:fade:transitionAlpha")) != null) {
            return f2.floatValue();
        }
        return f;
    }

    private Animator createAnimation(final View view, float f, float f2) throws NoSuchMethodException, SecurityException {
        if (f == f2) {
            return null;
        }
        C2215481Bgd.LIZJ(f, view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, C2215481Bgd.LIZLLL, f2);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter(view) { // from class: X.1Bk1
            public DelegateAnimatorListener _d_p;
            public final View a;
            public boolean b;

            {
                this.a = view;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) throws NoSuchMethodException, SecurityException {
                C2215481Bgd.LIZJ(1.0f, this.a);
                if (this.b) {
                    this.a.setLayerType(0, null);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                if (ViewCompat.hasOverlappingRendering(this.a) && this.a.getLayerType() == 0) {
                    this.b = true;
                    this.a.setLayerType(2, null);
                }
            }
        });
        addListener(new TransitionListenerAdapter() { // from class: X.1CGq
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public final void onTransitionEnd(Transition transition) throws NoSuchMethodException, SecurityException {
                C2215481Bgd.LIZJ(1.0f, view);
                transition.removeListener(this);
            }
        });
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, C0IU1 c0iu1, C0IU1 c0iu12) {
        C2215491Bge c2215491Bge = C2215481Bgd.LIZ;
        return createAnimation(view, getStartAlpha(c0iu1, 1.0f), 0.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, C0IU1 c0iu1, C0IU1 c0iu12) {
        float f = 0.0f;
        float startAlpha = getStartAlpha(c0iu1, 0.0f);
        if (startAlpha != 1.0f) {
            f = startAlpha;
        }
        return createAnimation(view, f, 1.0f);
    }
}
