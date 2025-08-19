package X;

import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0K, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0K extends DetailFeedQPresenter<FeedParam> implements InterfaceC2287261EXx {
    @Override // X.InterfaceC2287261EXx
    public final /* synthetic */ void RR() {
    }

    @Override // X.InterfaceC2287261EXx
    public final /* synthetic */ void onCurrentPageDataChanged() {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0M0K(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        ((DetailFeedUnReadVideoNumIndicatorView) getQuery().view()).LIZJ(0, getDetailFeedContext().dataContext().currentData().getData().size());
        VerticalViewPager verticalViewPagerLJFF = getDetailFeedContext().getFeedContext().feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(this);
        }
    }

    @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        ((DetailFeedUnReadVideoNumIndicatorView) getQuery().view()).LIZJ(i, getDetailFeedContext().dataContext().currentData().getData().size());
    }
}
