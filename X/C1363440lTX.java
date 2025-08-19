package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363440lTX extends RecyclerView.EdgeEffectFactory {
    public boolean LIZ;
    public final float LIZIZ = 200.0f;
    public final C1363320lTL LIZJ = new C1363320lTL();

    @Override // androidx.recyclerview.widget.RecyclerView.EdgeEffectFactory
    public final EdgeEffect createEdgeEffect(final RecyclerView recyclerView, final int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final Context context = recyclerView.getContext();
        return new EdgeEffect(context) { // from class: X.0laY
            public ValueAnimator LIZ;

            @Override // android.widget.EdgeEffect
            public final boolean draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                return false;
            }

            @Override // android.widget.EdgeEffect
            public final boolean isFinished() {
                ValueAnimator valueAnimator = this.LIZ;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return true;
                }
                return false;
            }

            public final boolean LIZJ() {
                int i2 = i;
                if (i2 == 0 || (i2 == 2 && !this.LIZ)) {
                    return true;
                }
                return false;
            }

            public final ValueAnimator LIZ() {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(recyclerView.getTranslationX(), 0.0f);
                RecyclerView recyclerView2 = recyclerView;
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) recyclerView2, 365));
                return valueAnimatorOfFloat;
            }

            @Override // android.widget.EdgeEffect
            public final void onRelease() {
                super.onRelease();
                if (!LIZJ()) {
                    return;
                }
                int i2 = i;
                if ((i2 != 0 && i2 != 2) || recyclerView.getTranslationX() == 0.0f) {
                    return;
                }
                ValueAnimator valueAnimatorLIZ = LIZ();
                valueAnimatorLIZ.start();
                this.LIZ = valueAnimatorLIZ;
            }

            @Override // android.widget.EdgeEffect
            public final void onPull(float f) {
                super.onPull(f);
                LIZIZ(f);
            }

            @Override // android.widget.EdgeEffect
            public final void onAbsorb(int i2) {
                super.onAbsorb(i2);
                if (!LIZJ()) {
                    return;
                }
                ValueAnimator valueAnimator = this.LIZ;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorLIZ = LIZ();
                valueAnimatorLIZ.start();
                this.LIZ = valueAnimatorLIZ;
            }

            public final void LIZIZ(float f) {
                if (!LIZJ()) {
                    return;
                }
                int i2 = i;
                if (i2 == 0 || i2 == 2) {
                    C1363440lTX c1363440lTX = this;
                    float translationX = recyclerView.getTranslationX();
                    c1363440lTX.getClass();
                    int i3 = 1;
                    float fMax = Math.max(0.05f, (float) (1 - Math.pow(Math.abs(translationX) / c1363440lTX.LIZIZ, 0.05d)));
                    int i4 = i;
                    if (i4 != 0 && i4 == 2) {
                        i3 = -1;
                    }
                    float fMin = i3 * Math.min(recyclerView.getHeight() * f * fMax, this.LIZIZ);
                    RecyclerView recyclerView2 = recyclerView;
                    recyclerView2.setTranslationX(recyclerView2.getTranslationX() + fMin);
                }
                ValueAnimator valueAnimator = this.LIZ;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }

            @Override // android.widget.EdgeEffect
            public final void onPull(float f, float f2) {
                super.onPull(f, f2);
                LIZIZ(f);
            }
        };
    }

    public final void onTouchEvent(RecyclerView recyclerView, MotionEvent e) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(e, "e");
        this.LIZJ.onTouchEvent(recyclerView, e);
    }
}
