package X;

import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateFeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M2U, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M2U extends DetailFeedQPresenter<RecentUpdateFeedParam> implements InterfaceC2287261EXx {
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
    public C0M2U(IDetailFeedContext<RecentUpdateFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        String authorUid;
        int iIntValue;
        IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
        Aweme aweme = null;
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        }
        VerticalViewPager verticalViewPagerLJFF = getDetailFeedContext().getFeedContext().feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(this);
        }
        if (aweme != null && aweme.getAwemeType() == 5000) {
            getQuery().view().setVisibility(8);
            return;
        }
        DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView = (DetailFeedUnReadVideoNumIndicatorView) getQuery().view();
        ConcurrentHashMap<String, Integer> initialUnreadCount = getFeedParam().getInitialUnreadCount();
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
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
        if (aweme != null && aweme.getAwemeType() == 5000) {
            getQuery().view().setVisibility(8);
            return;
        }
        C140Q c140q = C140Q.b;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        List<String> listLIZLLL = c140q.LIZLLL(authorUid);
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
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
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) listLIZLLL, aid);
        } else {
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) listLIZLLL, aweme.getAid()) + (iIntValue - listLIZLLL.size());
        }
        ((DetailFeedUnReadVideoNumIndicatorView) getQuery().view()).LIZJ(iIndexOf, iIntValue);
    }
}
