package X;

import android.animation.Animator;
import android.view.View;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.BaseAnimator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1358400lLP {
    public Long LIZ;
    public Function1<? super Animator, Unit> LIZIZ;
    public Function1<? super Animator, Unit> LIZJ;
    public View LIZLLL;
    public boolean LJ;

    public final C1358360lLL LIZ(BaseAnimator... animators) {
        Intrinsics.checkNotNullParameter(animators, "animators");
        List animators2 = ArraysKt___ArraysKt.toList(animators);
        Intrinsics.checkNotNullParameter(animators2, "animators");
        return new C1358360lLL(this.LIZLLL, animators2, this.LJ);
    }
}
