package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.BaseAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1358370lLM {
    public final View LIZ;
    public final List<BaseAnimator> LIZIZ;
    public final boolean LIZJ;
    public Long LIZLLL;
    public Interpolator LJ;
    public Function1<? super Animator, Unit> LJFF;
    public Function1<? super Animator, Unit> LJI;
    public Function1<? super Animator, Unit> LJII;

    public final void LIZ(long j) {
        this.LIZLLL = Long.valueOf(j);
    }

    public static void LIZIZ(C1358380lLN c1358380lLN) {
        Animator animator;
        AnimatorSet animatorSet;
        ArrayList<Animator> childAnimations;
        if (c1358380lLN != null) {
            animator = c1358380lLN.LIZIZ;
        } else {
            animator = null;
        }
        if ((animator instanceof AnimatorSet) && (animatorSet = (AnimatorSet) animator) != null && (childAnimations = animatorSet.getChildAnimations()) != null) {
            Iterator<Animator> it = childAnimations.iterator();
            if (it.hasNext()) {
                it.next();
                c1358380lLN.getClass();
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1358370lLM(View view, List<? extends BaseAnimator> animators, boolean z) {
        Intrinsics.checkNotNullParameter(animators, "animators");
        this.LIZ = view;
        this.LIZIZ = animators;
        this.LIZJ = z;
    }
}
