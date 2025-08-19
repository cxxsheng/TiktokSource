package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2DetailGuideComponent$setUpDetailGuide$1;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2DetailGuideComponent$setUpDetailGuide$2;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2DetailGuideComponent$setUpDetailGuide$3;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedC2InternalGuideModule;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.19d4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21623119d4 extends C0LOB implements InterfaceC551290Lcy {
    public boolean b;
    public C21623219d5 c;
    public final C554150Lha d = new InterfaceC21624819dL() { // from class: X.0Lha
        @Override // X.InterfaceC21624819dL
        public final void LIZ(Float f, Float f2, Integer num) {
            VerticalViewPager verticalViewPagerLJIL;
            if (this.LIZ.LJIILL().Iw().LJIJJLI() == 0 && num != null) {
                if (num.intValue() == 0) {
                    this.LIZ.b = true;
                } else {
                    if ((num.intValue() != 1 && num.intValue() != 2) || (verticalViewPagerLJIL = this.LIZ.LJIILL().kV().LJIL()) == null) {
                        return;
                    }
                    verticalViewPagerLJIL.LJJIJIIJIL(this);
                }
            }
        }
    };

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        ScrollableViewPager scrollableViewPager;
        C21623219d5 c21623219d5 = new C21623219d5(LJIILL().getActivity(), LJIILL().kV().LJIL(), new C2DetailGuideComponent$setUpDetailGuide$1(this), new C2DetailGuideComponent$setUpDetailGuide$2(this), new C2DetailGuideComponent$setUpDetailGuide$3(this));
        FeedC2InternalGuideModule.a.getClass();
        if (!C21623519d8.LIZ()) {
            FragmentActivity fragmentActivity = c21623219d5.LIZ;
            if (fragmentActivity != null && (scrollableViewPager = (ScrollableViewPager) fragmentActivity.findViewById(R.id.viewpager)) != null) {
                scrollableViewPager.y4.add(c21623219d5.LJIIIZ);
            } else {
                scrollableViewPager = null;
            }
            c21623219d5.LJI = scrollableViewPager;
            VerticalViewPager verticalViewPager = c21623219d5.LIZIZ;
            if (verticalViewPager != null) {
                verticalViewPager.LJIIIZ(c21623219d5.LJIIIIZZ);
            }
            VerticalViewPager verticalViewPager2 = c21623219d5.LIZIZ;
            if (verticalViewPager2 != null) {
                verticalViewPager2.setOnHierarchyChangeListener(c21623219d5.LJIIJ);
            }
        }
        this.c = c21623219d5;
        VerticalViewPager verticalViewPagerLJIL = LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL != null) {
            verticalViewPagerLJIL.LJIIIIZZ(this.d);
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        AnimatorSet animatorSet;
        Intrinsics.checkNotNullParameter(type, "type");
        VerticalViewPager verticalViewPagerLJIL = LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL != null) {
            verticalViewPagerLJIL.LJJIJIIJIL(this.d);
        }
        C21623219d5 c21623219d5 = this.c;
        if (c21623219d5 != null) {
            VerticalViewPager verticalViewPager = c21623219d5.LIZIZ;
            if (verticalViewPager != null) {
                TimonTransmit.android_view_View_removeCallbacks(verticalViewPager, c21623219d5.LJIIJJI);
            }
            ScrollableViewPager scrollableViewPager = c21623219d5.LJI;
            if (scrollableViewPager != null) {
                scrollableViewPager.y4.remove(c21623219d5.LJIIIZ);
            }
            VerticalViewPager verticalViewPager2 = c21623219d5.LIZIZ;
            if (verticalViewPager2 != null) {
                verticalViewPager2.setOnHierarchyChangeListener(null);
            }
            C2353341GxV c2353341GxV = c21623219d5.LJII;
            if (c2353341GxV != null && (animatorSet = c2353341GxV.LJIIIZ) != null) {
                animatorSet.cancel();
            }
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
