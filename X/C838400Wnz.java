package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.0Wnz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838400Wnz implements InterfaceC2295241Elz {
    public final Matrix a = new Matrix();
    public final RectF b = new RectF();
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ View d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ TextView g;

    @Override // X.InterfaceC2295241Elz
    public final void LIZJ(float f) {
    }

    @Override // X.InterfaceC2295241Elz
    public final void LJJJLIIL() {
        this.c.clearAnimation();
    }

    @Override // X.InterfaceC2295241Elz
    public final void LIZ() {
        RotateAnimation rotateAnimation = new RotateAnimation(360.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(750L);
        rotateAnimation.setInterpolator(PathInterpolatorCompat.create(0.48f, 0.04f, 0.52f, 0.96f));
        rotateAnimation.setRepeatCount(-1);
        this.c.startAnimation(rotateAnimation);
    }

    @Override // X.InterfaceC2295241Elz
    public final void reset() {
        this.c.setVisibility(0);
        this.c.setTranslationY(0.0f);
        this.c.setRotation(0.0f);
        this.c.clearAnimation();
        this.g.setVisibility(4);
        this.g.setTranslationY(0.0f);
        this.g.animate().cancel();
    }

    @Override // X.InterfaceC2295241Elz
    public final void setErrorText(String str) {
        this.c.animate().translationY(-this.c.getHeight()).setListener(new AnimatorListenerAdapter() { // from class: X.0Wo0
            public DelegateAnimatorListener _d_p;
            public boolean a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (!this.a) {
                    this.b.c.setVisibility(4);
                }
            }
        });
        this.g.setText(str);
        this.g.setVisibility(0);
        this.g.setTranslationY(r1.getHeight());
        this.g.animate().translationY(0.0f);
    }

    @Override // X.InterfaceC2295241Elz
    public final void LIZIZ(int i) {
        if (this.c.getVisibility() == 0) {
            float fMin = Math.min(this.d.getHeight(), i) / this.d.getHeight();
            this.c.invalidate();
            this.c.setScaleX(fMin);
            this.c.setScaleY(fMin);
            this.c.setTranslationY((-r2) + (this.e * fMin));
            this.c.setRotation(180.0f - (fMin * 180.0f));
            this.b.set(0.0f, i - this.f.getHeight(), this.f.getWidth(), i);
            this.a.setScale(fMin, fMin, this.b.centerX(), this.b.centerY());
            Matrix matrix = this.a;
            RectF rectF = this.b;
            matrix.mapRect(rectF, rectF);
            this.f.setTranslationY((i / 2) - this.b.centerY());
            return;
        }
        if (i >= this.f.getHeight()) {
            this.b.set(0.0f, i - this.f.getHeight(), this.f.getWidth(), i);
            this.f.setTranslationY((i / 2) - this.b.centerY());
        } else {
            this.f.setTranslationY(0.0f);
        }
    }

    public C838400Wnz(ImageView imageView, View view, int i, ViewGroup viewGroup, TextView textView) {
        this.c = imageView;
        this.d = view;
        this.e = i;
        this.f = viewGroup;
        this.g = textView;
    }
}
