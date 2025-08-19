package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.1EmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295411EmG implements InterfaceC2295241Elz {
    public final Matrix a = new Matrix();
    public final RectF b = new RectF();
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ C2296601EoB d;
    public final /* synthetic */ View e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ TextView g;

    @Override // X.InterfaceC2295241Elz
    public final void LIZJ(float f) {
    }

    @Override // X.InterfaceC2295241Elz
    public final void LJJJLIIL() {
        this.d.stop();
    }

    @Override // X.InterfaceC2295241Elz
    public final void LIZ() {
        C2296601EoB c2296601EoB = this.d;
        c2296601EoB.stop();
        c2296601EoB.setMinFrame(30);
        c2296601EoB.playAnimation();
    }

    @Override // X.InterfaceC2295241Elz
    public final void reset() {
        this.c.setVisibility(0);
        this.c.setTranslationY(0.0f);
        this.c.animate().cancel();
        this.d.stop();
        this.g.setVisibility(4);
        this.g.setTranslationY(0.0f);
        this.g.animate().cancel();
    }

    @Override // X.InterfaceC2295241Elz
    public final void setErrorText(String str) {
        this.c.animate().translationY(-this.c.getHeight()).setListener(new AnimatorListenerAdapter() { // from class: X.1EmH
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
        if (this.c.getVisibility() == 0 && !this.d.isAnimating()) {
            float fMin = Math.min(this.e.getHeight(), i) / this.e.getHeight();
            C2296601EoB c2296601EoB = this.d;
            if (c2296601EoB.b != fMin) {
                c2296601EoB.b = fMin;
                if (c2296601EoB.getMinFrame() != 0.0f) {
                    c2296601EoB.setMinFrame(0);
                }
                c2296601EoB.setProgress((30.0f * fMin) / 90.0f);
                if (c2296601EoB.isAnimating()) {
                    c2296601EoB.stop();
                }
            }
            this.c.invalidate();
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

    public C2295411EmG(ImageView imageView, C2296601EoB c2296601EoB, View view, ViewGroup viewGroup, TextView textView) {
        this.c = imageView;
        this.d = c2296601EoB;
        this.e = view;
        this.f = viewGroup;
        this.g = textView;
    }
}
