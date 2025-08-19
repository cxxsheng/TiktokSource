package X;

import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387121IPz {
    public final C2387041IPr LIZ;
    public final ParentPullDownView LIZIZ;
    public final C1IQ3 LIZJ;
    public final ParentViewScrollStateContext LIZLLL;

    public C2387121IPz(C1IQ3 nestedScrollProvider, C2387041IPr parentNestedScrollView, ParentViewScrollStateContext sContext, ParentPullDownView pullDownView) {
        Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
        Intrinsics.checkNotNullParameter(pullDownView, "pullDownView");
        Intrinsics.checkNotNullParameter(nestedScrollProvider, "nestedScrollProvider");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.LIZ = parentNestedScrollView;
        this.LIZIZ = pullDownView;
        this.LIZJ = nestedScrollProvider;
        this.LIZLLL = sContext;
        C1AA0 c1aa0 = new C1AA0() { // from class: X.1IPy
            @Override // X.C1AA0
            public final void LIZ(ParentViewScrollStateContext.State state, boolean z) {
                Intrinsics.checkNotNullParameter(state, "state");
                if (this.LIZ.LIZIZ.getPullDownHeight() > 0) {
                    C2387121IPz c2387121IPz = this.LIZ;
                    if (!c2387121IPz.LIZLLL.LJIJI && ((state == ParentViewScrollStateContext.State.NESTED_SCROLL_TOUCH || state == ParentViewScrollStateContext.State.PARENT_TOUCH || state == ParentViewScrollStateContext.State.CHILD_UN_NESTED_TOUCH) && !z)) {
                        c2387121IPz.LIZIZ.LIZLLL();
                    }
                    if (state == ParentViewScrollStateContext.State.NESTED_SCROLL_FLING && z) {
                        this.LIZ.LIZ.stopNestedScroll(1);
                    }
                }
            }
        };
        sContext.getClass();
        sContext.LJIJJLI.add(c1aa0);
    }
}
