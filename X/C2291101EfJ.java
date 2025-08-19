package X;

import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1EfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291101EfJ implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final RecyclerView.ViewHolder e;
    public final int f;
    public final ValueAnimator g;
    public boolean h;
    public float i;
    public float j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f4834m;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f4834m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.l) {
            this.e.setIsRecyclable(true);
        }
        this.l = true;
    }

    public C2291101EfJ(RecyclerView.ViewHolder viewHolder, int i, float f, float f2, float f3, float f4) {
        this.f = i;
        this.e = viewHolder;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(this, 0));
        valueAnimatorOfFloat.setTarget(viewHolder.itemView);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, this);
        this.f4834m = 0.0f;
    }
}
