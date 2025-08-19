package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.LifeSearch7PageRestoreBackButtonEnabled;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.partshow.experiment.SearchPartShowAlphaAnimFix;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177580gdl extends AbstractC1178090gea implements InterfaceC1178200gel {
    public DelegateAnimatorListener _d_p;
    public SearchPartShowLayout b;
    public View c;
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2988m;
    public boolean n;
    public boolean o;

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
        if (!this.n) {
            this.d = this.a.findViewById(R.id.zuy);
            this.e = this.a.findViewById(R.id._002_res_0x7f0aafba);
            this.h = this.a.findViewById(R.id.xc__res_0x7f0a98f3);
            this.f = this.a.findViewById(R.id.jww);
            this.g = this.a.findViewById(R.id.wbb);
            this.n = true;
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
    public C1177580gdl(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.f2988m = -1;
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

    public final void LIZLLL(int i) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        View view;
        if (!((Boolean) SearchPartShowAlphaAnimFix.LIZ.getValue()).booleanValue()) {
            return;
        }
        View view2 = this.g;
        if (view2 != null && i == view2.getVisibility()) {
            return;
        }
        if (i != 0) {
            if (i == 8 && (view = this.g) != null) {
                view.setVisibility(8);
            }
        } else {
            View view3 = this.g;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            C864730XpM.LIZLLL(this.k, this.f);
        }
        View view4 = this.f;
        if (view4 != null && (layoutParams = view4.getLayoutParams()) != null) {
            this.j = layoutParams.height;
        }
        View view5 = this.e;
        if (view5 != null) {
            this.l = C0YN2.LJI(view5).LIZIZ;
        }
        int i3 = this.i;
        int i4 = this.l;
        if (i3 > i4) {
            this.f2988m = this.j + (i3 - i4);
        } else if (i3 <= i4 && i3 > (i2 = this.j)) {
            this.f2988m = i2 + (i3 - i4);
        } else {
            int i5 = this.j;
            this.f2988m = i5 - (i5 - i3);
        }
        C864730XpM.LIZLLL(this.f2988m, this.f);
    }

    @Override // X.InterfaceC1178200gel
    public final void LJIILIIL(Animator animation, View view) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel
    public final void onScroll(int i, int i2) {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout;
        C1178010geS searchPartShowGestureHandleManager2;
        MutableLiveData<Boolean> mutableLiveData;
        SearchPartShowLayout searchPartShowLayout2;
        C1178010geS searchPartShowGestureHandleManager3;
        MutableLiveData<Boolean> mutableLiveData2;
        ViewGroup.LayoutParams layoutParams;
        int i3;
        ViewGroup.LayoutParams layoutParams2;
        SearchPartShowLayout searchPartShowLayout3 = this.b;
        if (searchPartShowLayout3 != null && (searchPartShowGestureHandleManager = searchPartShowLayout3.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            int i4 = searchPartShowScrollHelper.LJII;
            if (!this.o) {
                if (!((Boolean) SearchPartShowAlphaAnimFix.LIZ.getValue()).booleanValue()) {
                    View view = this.c;
                    if (view != null) {
                        this.i = C0YN2.LJI(view).LIZIZ;
                    }
                    View view2 = this.f;
                    if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
                        this.j = layoutParams2.height;
                    }
                    View view3 = this.e;
                    if (view3 != null) {
                        this.l = C0YN2.LJI(view3).LIZIZ;
                    }
                    int i5 = this.i;
                    int i6 = this.l;
                    if (i5 > i6) {
                        this.f2988m = this.j + (i5 - i6);
                    } else if (i5 <= i6 && i5 > (i3 = this.j)) {
                        this.f2988m = i3 + (i5 - i6);
                    } else {
                        int i7 = this.j;
                        this.f2988m = i7 - (i7 - i5);
                    }
                    C864730XpM.LIZLLL(this.f2988m, this.f);
                    this.o = true;
                } else {
                    View view4 = this.c;
                    if (view4 != null) {
                        this.i = C0YN2.LJI(view4).LIZIZ;
                    }
                    View view5 = this.f;
                    if (view5 != null && (layoutParams = view5.getLayoutParams()) != null) {
                        this.k = layoutParams.height;
                    }
                    LIZLLL(8);
                    this.o = true;
                }
            }
            if (i2 >= i4) {
                View view6 = this.h;
                if (view6 != null) {
                    view6.setVisibility(8);
                }
                LIZLLL(8);
                View view7 = this.d;
                if (view7 != null) {
                    view7.setAlpha(0.0f);
                }
                View view8 = this.e;
                if (view8 != null) {
                    view8.setAlpha(0.0f);
                }
                View view9 = this.c;
                if (view9 != null) {
                    C864730XpM.LIZLLL(this.i, view9);
                }
                View view10 = this.e;
                if (view10 != null) {
                    view10.setVisibility(4);
                }
                View view11 = this.c;
                if (view11 != null) {
                    view11.setVisibility(0);
                    return;
                }
                return;
            }
            View view12 = this.h;
            if (view12 != null) {
                view12.setVisibility(0);
            }
            LIZLLL(0);
            float f = 1;
            float f2 = f - (i2 / i4);
            int i8 = this.j - this.f2988m;
            View view13 = this.d;
            if (view13 != null) {
                view13.setAlpha(f2);
            }
            View view14 = this.e;
            if (view14 != null) {
                view14.setAlpha(f2);
            }
            View view15 = this.f;
            if (view15 != null) {
                view15.setAlpha(f2);
                C864730XpM.LIZLLL((int) (this.f2988m + (i8 * f2)), view15);
            }
            View view16 = this.c;
            if (view16 != null) {
                view16.setAlpha(f - f2);
            }
            SearchPartShowLayout searchPartShowLayout4 = this.b;
            if (searchPartShowLayout4 != null) {
                C0YN2.LJIIJ(searchPartShowLayout4, (int) (20 * (f - f2)), true, true, false, false);
            }
            View view17 = this.e;
            if (view17 != null) {
                view17.setVisibility(0);
            }
            View view18 = this.c;
            if (view18 != null) {
                view18.setVisibility(0);
            }
            if (f2 == 1.0f) {
                View view19 = this.c;
                if (view19 != null) {
                    view19.setVisibility(4);
                }
                if (LifeSearch7PageRestoreBackButtonEnabled.LIZ() && (searchPartShowLayout = this.b) != null && (searchPartShowGestureHandleManager2 = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager2.LIZJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (searchPartShowLayout2 = this.b) != null && (searchPartShowGestureHandleManager3 = searchPartShowLayout2.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData2 = searchPartShowGestureHandleManager3.LIZJ) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
            }
            if (SearchAmbientRefactorAB.LIZ()) {
                C893090Yu0.LIZ(this.a).zl1();
            } else {
                int i9 = ScrollHeadBgHelper.N;
                C893100Yu1.LIZ(this.a).Bl1();
            }
        }
    }
}
