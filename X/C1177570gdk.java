package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177570gdk extends AbstractC1178090gea implements InterfaceC1178200gel {
    public DelegateAnimatorListener _d_p;
    public SearchPartShowLayout b;
    public View c;
    public View d;
    public View e;
    public View f;
    public int g;
    public int h;
    public int i;
    public boolean j;

    @Override // X.InterfaceC1178200gel
    public final void onScrollEnd() {
    }

    @Override // X.InterfaceC1178200gel
    public final void onScrollStart() {
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onDestroy() {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout = this.b;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            ((HashSet) searchPartShowScrollHelper.LJIIIIZZ).remove(this);
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onStart() {
        if (!this.j) {
            this.d = this.a.findViewById(R.id.zuy);
            this.e = this.a.findViewById(R.id._002_res_0x7f0aafba);
            this.f = this.a.findViewById(R.id.xc__res_0x7f0a98f3);
            View view = this.d;
            if (view != null) {
                C864730XpM.LIZLLL(0, view);
            }
            View view2 = this.e;
            if (view2 != null) {
                C864730XpM.LIZLLL(0, view2);
            }
            this.j = true;
        }
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1177570gdk(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.g = -1;
        this.h = -1;
        this.i = -1;
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout = (SearchPartShowLayout) this.a.findViewById(R.id.xdp);
        this.b = searchPartShowLayout;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            searchPartShowScrollHelper.LIZLLL(this);
        }
        this.c = this.a.findViewById(R.id.xek);
        SearchPartShowLayout searchPartShowLayout2 = this.b;
        if (searchPartShowLayout2 != null) {
            C0YN2.LJIIJ(searchPartShowLayout2, 20, true, true, false, false);
        }
    }

    @Override // X.InterfaceC1178200gel
    public final void LJIILIIL(Animator animation, View view) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel
    public final void onScroll(int i, int i2) {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        View view;
        View view2;
        View view3;
        View view4;
        SearchPartShowLayout searchPartShowLayout = this.b;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            int i3 = searchPartShowScrollHelper.LJII;
            if (i2 >= i3) {
                View view5 = this.f;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
                View view6 = this.d;
                if (view6 != null) {
                    C864730XpM.LIZLLL(0, view6);
                }
                View view7 = this.e;
                if (view7 != null) {
                    C864730XpM.LIZLLL(0, view7);
                }
                if (this.i == -1 && (view4 = this.c) != null) {
                    this.i = C0YN2.LJI(view4).LIZIZ;
                }
                View view8 = this.c;
                if (view8 != null) {
                    C864730XpM.LIZLLL(this.i, view8);
                    return;
                }
                return;
            }
            View view9 = this.f;
            if (view9 != null) {
                view9.setVisibility(0);
            }
            float f = 1;
            float f2 = f - (i2 / i3);
            if (this.g == -1 && (view3 = this.d) != null) {
                this.g = C0YN2.LJI(view3).LIZIZ;
            }
            if (this.h == -1 && (view2 = this.e) != null) {
                this.h = C0YN2.LJI(view2).LIZIZ;
            }
            if (this.i == -1 && (view = this.c) != null) {
                this.i = C0YN2.LJI(view).LIZIZ;
            }
            View view10 = this.d;
            if (view10 != null) {
                C864730XpM.LIZLLL((int) (this.g * f2), view10);
            }
            View view11 = this.e;
            if (view11 != null) {
                C864730XpM.LIZLLL((int) (this.h * f2), view11);
            }
            View view12 = this.c;
            if (view12 != null) {
                C864730XpM.LIZLLL((int) (this.i * (f - f2)), view12);
            }
            SearchPartShowLayout searchPartShowLayout2 = this.b;
            if (searchPartShowLayout2 != null) {
                C0YN2.LJIIJ(searchPartShowLayout2, (int) (20 * (f - f2)), true, true, false, false);
            }
            if (SearchAmbientRefactorAB.LIZ()) {
                C893090Yu0.LIZ(this.a).zl1();
            } else {
                int i4 = ScrollHeadBgHelper.N;
                C893100Yu1.LIZ(this.a).Bl1();
            }
        }
    }
}
