package X;

import Y.AObjectS87S0200000_33;
import Y.AObserverS263S0100000_33;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.aggregation.mix.model.CompilationNextVideoClickEvent;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter;
import com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t4N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655360t4N extends BaseAggregatedPresenter {
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final AObjectS87S0200000_33 LJIIJJI;

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
    public final boolean needShow() {
        return FamiliarFeedService.INSTANCE.isMixWrappedAweme(LJIIIIZZ());
    }

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                this.LJIIIZ = true;
                return;
            }
            return;
        }
        this.LJIIIZ = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1655360t4N(InterfaceC1655340t4L aggregationContext) {
        super(aggregationContext);
        Intrinsics.checkNotNullParameter(aggregationContext, "aggregationContext");
        this.LJIIJJI = new AObjectS87S0200000_33(this, aggregationContext, 3);
    }

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter
    public final void LJIIIZ(Fragment wrappedHolderFragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        Intrinsics.checkNotNullParameter(wrappedHolderFragment, "wrappedHolderFragment");
        super.LJIIIZ(wrappedHolderFragment);
        FeedItemFragmentVM feedItemFragmentVM = this.LJI;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.h) != null) {
            qLiveData3.observe(wrappedHolderFragment, this.LJIIJJI);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.LJI;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.k) != null) {
            qLiveData2.observe(wrappedHolderFragment, this.LJIIJJI);
        }
        C1655810t56 c1655810t56 = this.LJII;
        if (c1655810t56 != null && (qLiveData = c1655810t56.i) != null) {
            qLiveData.observe(wrappedHolderFragment, new AObserverS263S0100000_33(this, 66));
        }
    }

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
    public final void onPageSelected(int i) {
        String aid;
        Aweme item;
        StoryGroupStruct storyGroup;
        String str;
        String authorUid;
        String aid2;
        String str2;
        String aid3;
        String authorUid2;
        MixStruct mixInfo;
        Aweme awemeLJ = LJ();
        String str3 = "slide";
        String aid4 = null;
        if (this.LIZ.getLastSelectedViewHolder() != null) {
            Aweme awemeLJIIIIZZ = LJIIIIZZ();
            if (awemeLJIIIIZZ != null) {
                storyGroup = awemeLJIIIIZZ.getStoryGroup();
            } else {
                storyGroup = null;
            }
            MixGroupStruct mixGroupStruct = (MixGroupStruct) storyGroup;
            if (mixGroupStruct == null) {
                return;
            }
            if (this.LJIIJ) {
                str = "click";
            } else if (this.LJIIIZ) {
                str = "slide";
            } else {
                str = "auto";
            }
            CompilationNextVideoClickEvent compilationNextVideoClickEvent = new CompilationNextVideoClickEvent();
            compilationNextVideoClickEvent.LJJJJZ = LJI();
            compilationNextVideoClickEvent.LJJJJZI = str;
            if (awemeLJ != null) {
                authorUid = awemeLJ.getAuthorUid();
            } else {
                authorUid = null;
            }
            compilationNextVideoClickEvent.LJJJLIIL = authorUid;
            if (awemeLJ != null) {
                aid2 = awemeLJ.getAid();
            } else {
                aid2 = null;
            }
            compilationNextVideoClickEvent.LJJJLL = aid2;
            Aweme awemeLJIIIIZZ2 = LJIIIIZZ();
            if (awemeLJIIIIZZ2 != null && (mixInfo = awemeLJIIIIZZ2.getMixInfo()) != null) {
                str2 = mixInfo.mixId;
            } else {
                str2 = null;
            }
            compilationNextVideoClickEvent.LJJJLZIJ = str2;
            compilationNextVideoClickEvent.LJJLIIIIJ = str;
            if (awemeLJ != null) {
                aid3 = awemeLJ.getAid();
            } else {
                aid3 = null;
            }
            if (!TextUtils.equals(aid3, mixGroupStruct.getRecommendAwemeId())) {
                Aweme awemeLJIIIIZZ3 = LJIIIIZZ();
                if (awemeLJIIIIZZ3 != null) {
                    authorUid2 = awemeLJIIIIZZ3.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                compilationNextVideoClickEvent.LJJJZ = authorUid2;
                compilationNextVideoClickEvent.LJJL = mixGroupStruct.getRecommendAwemeId();
                compilationNextVideoClickEvent.LJJLI = "compilation_play_out";
            }
            compilationNextVideoClickEvent.post();
        }
        StoryFeedViewModel storyFeedViewModelLJII = LJII();
        Aweme awemeLJIIIIZZ4 = LJIIIIZZ();
        if (awemeLJIIIIZZ4 != null) {
            aid = awemeLJIIIIZZ4.getAid();
        } else {
            aid = null;
        }
        FamiliarStoryListAdapter familiarStoryListAdapterLIZLLL = LIZLLL();
        if (familiarStoryListAdapterLIZLLL != null && (item = familiarStoryListAdapterLIZLLL.getItem(i)) != null) {
            aid4 = item.getAid();
        }
        if (this.LJIIJ) {
            str3 = "click";
        } else if (!this.LJIIIZ) {
            str3 = "auto";
        }
        storyFeedViewModelLJII.ml1(aid, aid4, str3);
        this.LJIIJ = false;
    }
}
