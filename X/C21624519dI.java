package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedC2InternalGuideModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21624519dI extends FeedKtAsyncPresenter {
    public final C21624619dJ q = new InterfaceC2287261EXx() { // from class: X.19dJ
        @Override // X.InterfaceC2287261EXx
        public final /* synthetic */ void RR() {
        }

        @Override // X.InterfaceC2287261EXx
        public final /* synthetic */ void onCurrentPageDataChanged() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            if (i == 1) {
                this.a.getQContext().getUiManager().setVisibility(FeedC2InternalGuideModule.class, 8);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            Boolean boolValueOf;
            C21624519dI c21624519dI = this.a;
            c21624519dI.getClass();
            if (i == 1) {
                VerticalViewPager verticalViewPagerLJJJJLI = c21624519dI.LJJJJLI();
                if (verticalViewPagerLJJJJLI != null) {
                    boolValueOf = Boolean.valueOf(verticalViewPagerLJJJJLI.v1);
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    return;
                }
                this.a.getQContext().getUiManager().setVisibility(FeedC2InternalGuideModule.class, 8);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (getQuery().LJIIZILJ()) {
            getQContext().getUiManager().setVisibility(FeedC2InternalGuideModule.class, 8);
        }
    }

    public final VerticalViewPager LJJJJLI() {
        VerticalViewPager verticalViewPagerLJFF;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null && (interfaceC1659530tB6 = videoItemParamsLJJIZ.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
            verticalViewPagerLJFF = feedViewPagerContext.LJFF();
        } else {
            verticalViewPagerLJFF = null;
        }
        if (!(verticalViewPagerLJFF instanceof VerticalViewPager)) {
            return null;
        }
        return verticalViewPagerLJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        VerticalViewPager verticalViewPagerLJJJJLI = LJJJJLI();
        if (verticalViewPagerLJJJJLI != null) {
            verticalViewPagerLJJJJLI.LJIIIZ(this.q);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().LJJ(new ALambdaS875S0100000_44(this, 342));
    }
}
