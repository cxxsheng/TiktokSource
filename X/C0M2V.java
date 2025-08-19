package X;

import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedFeedParam;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M2V, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M2V extends DetailFeedQPresenter<HPFreqVisitedFeedParam> implements InterfaceC2287261EXx {
    public boolean a;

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
    public C0M2V(IDetailFeedContext<HPFreqVisitedFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        Aweme aweme;
        IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
        if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null) {
            T(aweme);
        } else {
            this.a = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Aweme aweme;
        super.onBind(qModel);
        IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        if (this.a && aweme != null) {
            T(aweme);
            this.a = false;
        }
    }

    public final void T(Aweme aweme) {
        int iIntValue;
        VerticalViewPager verticalViewPagerLJFF = getDetailFeedContext().getFeedContext().feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(this);
        }
        if (aweme.getAwemeType() == 8000) {
            getQuery().view().setVisibility(8);
            return;
        }
        DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView = (DetailFeedUnReadVideoNumIndicatorView) getQuery().view();
        ConcurrentHashMap<String, Integer> initialUnreadCount = getFeedParam().getInitialUnreadCount();
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        Integer num = initialUnreadCount.get(authorUid);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        detailFeedUnReadVideoNumIndicatorView.LIZJ(0, iIntValue);
    }

    @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        Aweme aweme;
        String authorUid;
        String authorUid2;
        int iIndexOf;
        String authorUid3;
        IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
        String aid = null;
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        int iIntValue = 0;
        if (aweme != null && aweme.getAwemeType() == 8000) {
            getQuery().view().setVisibility(8);
            return;
        }
        C140R c140r = C140R.b;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        c140r.getClass();
        List<String> listLJIIJ = c140r.a.LJIIJ(authorUid);
        if (listLJIIJ == null) {
            listLJIIJ = CollectionsKt__CollectionsKt.emptyList();
        }
        ConcurrentHashMap<String, Integer> initialUnreadCount = getFeedParam().getInitialUnreadCount();
        if (aweme != null && (authorUid3 = aweme.getAuthorUid()) != null) {
            str = authorUid3;
        }
        Integer num = initialUnreadCount.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        }
        String latestUid = getFeedParam().getLatestUid();
        if (aweme != null) {
            authorUid2 = aweme.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        if (!Intrinsics.areEqual(latestUid, authorUid2)) {
            if (aweme != null) {
                aid = aweme.getAid();
            }
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) listLJIIJ, aid);
        } else {
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) listLJIIJ, aweme.getAid()) + (iIntValue - listLJIIJ.size());
        }
        ((DetailFeedUnReadVideoNumIndicatorView) getQuery().view()).LIZJ(iIndexOf, iIntValue);
    }
}
