package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.view.animation.AccelerateInterpolator;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0zPY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1899130zPY extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public float[] a = {0.0f, 0.0f};
    public float[] b = {0.0f, 0.0f};
    public final /* synthetic */ PreviewPinchView c;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b = new float[2];
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float[] fArr = this.a;
        float f = fArr[0] * fFloatValue;
        float f2 = fArr[1] * fFloatValue;
        this.c.getClass();
        Matrix matrix = this.c.f12466m;
        float[] fArr2 = this.b;
        matrix.postTranslate(f - fArr2[0], f2 - fArr2[1]);
        this.c.LJ();
        this.c.invalidate();
        float[] fArr3 = this.b;
        fArr3[0] = f;
        fArr3[1] = f2;
    }

    public C1899130zPY(PreviewPinchView previewPinchView) {
        this.c = previewPinchView;
        setFloatValues(0.0f, 1.0f);
        setDuration(300L);
        setInterpolator(new AccelerateInterpolator());
        addUpdateListener(this);
        TimonTransmit.android_animation_Animator_addListener(this, this);
    }
}
