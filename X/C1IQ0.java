package X;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IQ0, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IQ0 {
    public final C2387041IPr LIZ;
    public final ParentPullDownView LIZIZ;
    public final C1IQ3 LIZJ;
    public final ParentViewScrollStateContext LIZLLL;
    public ValueAnimator LJ;

    public C1IQ0(C1IQ3 nestedScrollProvider, C2387041IPr parentNestedScrollView, ParentViewScrollStateContext stateContext, ParentPullDownView pullDownView) {
        Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
        Intrinsics.checkNotNullParameter(pullDownView, "pullDownView");
        Intrinsics.checkNotNullParameter(nestedScrollProvider, "nestedScrollProvider");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        this.LIZ = parentNestedScrollView;
        this.LIZIZ = pullDownView;
        this.LIZJ = nestedScrollProvider;
        this.LIZLLL = stateContext;
    }
}
