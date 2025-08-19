package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrInnerRefineExperiment;
import com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl;
import com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z2Z, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2Z extends C0Z3R<SearchInnerReRankModel, C897550Z2w> implements InterfaceC1351280l9v {
    public final SearchInnerReRankModel a;

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 9;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean isLoadMoreWhileDelete() {
        return true;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.a.a != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    public final boolean LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isNewDislikeInteractiveMode()) {
            return true;
        }
        return false;
    }

    public C0Z2Z(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        SearchInnerReRankModel searchInnerReRankModel;
        if (abstractC1023460cdB != null && (abstractC1023460cdB instanceof SearchInnerReRankModel)) {
            searchInnerReRankModel = (SearchInnerReRankModel) abstractC1023460cdB;
        } else {
            searchInnerReRankModel = new SearchInnerReRankModel();
        }
        this.a = searchInnerReRankModel;
        this.mModel = searchInnerReRankModel;
        this.mPresenter = new C897550Z2w();
        if (SearchAdCCrInnerRefineExperiment.LIZ()) {
            SearchAdCCRServiceImpl.LIZ().setReRankInnerListFetch(new InterfaceC890820YqL(this) { // from class: X.0Z2b
                public final WeakReference<C897550Z2w> LIZ;

                @Override // X.InterfaceC890820YqL
                public final List<Aweme> LIZ() {
                    C897550Z2w c897550Z2w;
                    C897550Z2w c897550Z2w2 = this.LIZ.get();
                    if (c897550Z2w2 == null || c897550Z2w2.getModel() == 0 || (c897550Z2w = this.LIZ.get()) == null) {
                        return null;
                    }
                    return c897550Z2w.getAwemeList();
                }

                {
                    this.LIZ = new WeakReference<>(this.mPresenter);
                }
            });
        }
    }

    public final void LIZJ(Aweme aweme) {
        if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn() || LIZIZ(aweme)) {
            PRESENTER presenter = this.mPresenter;
            if (presenter.mView instanceof IDetailPageOperatorViewHolder) {
                C0XH9 c0xh9 = (C0XH9) presenter.mView;
                Intrinsics.checkNotNull(c0xh9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder");
                ((IDetailPageOperatorViewHolder) c0xh9).getView().deleteItem(aweme);
                return;
            }
            presenter.LJJJJLL(aweme);
        }
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        Object next;
        HotListStruct hotListStruct;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            return false;
        }
        Iterator it = ((ArrayList) ((C0Z3F) this.mPresenter).getAwemeList()).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Aweme) next).getAid(), aid));
        Aweme aweme = (Aweme) next;
        if (LIZIZ(aweme)) {
            LIZJ(aweme);
            return true;
        }
        if (aweme != null && !aweme.isHotSearchAweme() && !StringUtilsKt.isNonNullOrEmpty(aweme.getHotSpot()) && ((hotListStruct = aweme.getHotListStruct()) == null || Boolean.valueOf(hotListStruct.isLocalHot()) == null)) {
            SearchFeedbackDislikeV2 searchFeedbackDislikeV2 = SearchFeedbackDislikeV2.INSTANCE;
            if (searchFeedbackDislikeV2.get().isSceneTriggerIn() && aweme != null && ((aweme.isNormalVideo() || C21629519e6.LJJJJI(aweme) || C21629519e6.LJJJIL(aweme) || aweme.isAwemeFromXiGua() || aweme.isAwemeFromDongCheDi()) && searchFeedbackDislikeV2.get().canDeleteInCurrentAty())) {
                List<Aweme> awemeList = ((C0Z3F) this.mPresenter).getAwemeList();
                if (awemeList != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = ((ArrayList) awemeList).iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        Integer num = (Integer) ((Aweme) next2).getOtherParam("search_doc_type");
                        if (num != null && num.intValue() == 342) {
                            arrayList.add(next2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((Aweme) it3.next()).getAid());
                        }
                        if (CollectionsKt___CollectionsKt.toMutableSet(arrayList2).contains(aid)) {
                            return false;
                        }
                    }
                }
                LIZJ(aweme);
                return true;
            }
        }
        return false;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (i == 1) {
            this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getSearchKeyword());
        } else {
            this.mPresenter.sendRequest(Integer.valueOf(i));
        }
    }
}
