package X;

import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.HeadContainerLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387091IPw {
    public final C2387041IPr LIZ;
    public final HeadContainerLayout LIZIZ;
    public final ChildNestScrollLayout LIZJ;
    public final C1IQ3 LIZLLL;
    public final C2387061IPt LJ;
    public final ParentViewScrollStateContext LJFF;
    public final C1IQ8 LJI;
    public boolean LJII;

    public C2387091IPw(C2387041IPr parentNestedScrollView, HeadContainerLayout headContainerLayout, ChildNestScrollLayout childNestScrollLayout, C1IQ3 nestedScrollProvider, C2387061IPt parentFlingHelper, ParentViewScrollStateContext sContext, C1IQ2 touchEventListener) {
        Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
        Intrinsics.checkNotNullParameter(headContainerLayout, "headContainerLayout");
        Intrinsics.checkNotNullParameter(childNestScrollLayout, "childNestScrollLayout");
        Intrinsics.checkNotNullParameter(nestedScrollProvider, "nestedScrollProvider");
        Intrinsics.checkNotNullParameter(parentFlingHelper, "parentFlingHelper");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(touchEventListener, "touchEventListener");
        this.LIZ = parentNestedScrollView;
        this.LIZIZ = headContainerLayout;
        this.LIZJ = childNestScrollLayout;
        this.LIZLLL = nestedScrollProvider;
        this.LJ = parentFlingHelper;
        this.LJFF = sContext;
        this.LJI = touchEventListener;
        this.LJII = true;
    }
}
