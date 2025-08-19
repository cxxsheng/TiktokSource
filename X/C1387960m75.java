package X;

import Y.AObjectS166S0100000_29;
import Y.AObserverS258S0100000_28;
import Y.AObserverS259S0100000_29;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.aggregation.presenter.AggregatedItemTransferPresenter$realObserve$13;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0m75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387960m75 {
    public final InterfaceC928600aAB LIZ;
    public FeedItemFragmentVM LIZIZ;
    public C1655810t56 LIZJ;
    public FeedItemFragmentVM LIZLLL;
    public C1655810t56 LJ;
    public StoryFeedViewModel LJFF;
    public C1302730jtc LJI;
    public boolean LJII;
    public Aweme LJIIIIZZ;
    public Aweme LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;

    public C1387960m75(InterfaceC928600aAB iHandlePlay) {
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        this.LIZ = iHandlePlay;
    }

    public final void LIZIZ(C1075890dzk c1075890dzk) {
        C1655810t56 c1655810t56;
        QLiveData<C1075890dzk> qLiveData;
        Object obj = c1075890dzk.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.story.model.StoryProgressParams");
        C1076240e0J c1076240e0J = (C1076240e0J) obj;
        StoryFeedViewModel storyFeedViewModel = this.LJFF;
        String aid = null;
        if (storyFeedViewModel != null) {
            Aweme awemeHk = storyFeedViewModel.hk(c1076240e0J.LIZ, this.LJIIIIZZ);
            if (awemeHk != null) {
                aid = awemeHk.getAid();
            }
        }
        if (TextUtils.equals(aid, c1076240e0J.LIZJ) && (c1655810t56 = this.LIZJ) != null && (qLiveData = c1655810t56.b) != null) {
            qLiveData.setValue(c1075890dzk);
        }
    }

    public final void LIZ(C1025120cfr c1025120cfr) {
        boolean z;
        QLiveData<C1348690l5k> qLiveData;
        QLiveData<Pair<Float, String>> qLiveData2;
        QLiveData<Object> qLiveData3;
        QLiveData<ICommonHorizonView> qLiveData4;
        QLiveData<Integer> qLiveData5;
        QLiveData<Integer> qLiveData6;
        QLiveData<Boolean> qLiveData7;
        QLiveData<String> qLiveData8;
        QLiveData<Integer> qLiveData9;
        QLiveData<Integer> qLiveData10;
        QLiveData<String> qLiveData11;
        QLiveData<String> qLiveData12;
        QLiveData<String> qLiveData13;
        if (c1025120cfr == null) {
            return;
        }
        if (c1025120cfr.getActivity() != null && c1025120cfr.isAdded()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.LIZLLL = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            this.LJ = (C1655810t56) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(C1655810t56.class);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.LIZLLL;
        if (feedItemFragmentVM == null || this.LJ == null || this.LJII) {
            return;
        }
        this.LJII = true;
        QLiveData<Boolean> qLiveData14 = feedItemFragmentVM.g5;
        if (qLiveData14 != null) {
            qLiveData14.observe(c1025120cfr, new AObserverS259S0100000_29(this, 23));
        }
        C1655810t56 c1655810t56 = this.LJ;
        if (c1655810t56 != null && (qLiveData13 = c1655810t56.v) != null) {
            qLiveData13.observe(c1025120cfr, new AObserverS258S0100000_28(this, 0));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.LIZLLL;
        if (feedItemFragmentVM2 != null && (qLiveData12 = feedItemFragmentVM2.P3) != null) {
            qLiveData12.observe(c1025120cfr, new AObserverS258S0100000_28(this, 1));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.LIZLLL;
        if (feedItemFragmentVM3 != null && (qLiveData11 = feedItemFragmentVM3.f10066m) != null) {
            qLiveData11.observe(c1025120cfr, new AbstractC1321470kNq<String>() { // from class: X.0m0m
                @Override // X.AbstractC1321470kNq
                public final void LIZ(String data) {
                    QLiveData<String> qLiveData15;
                    Intrinsics.checkNotNullParameter(data, "data");
                    FeedItemFragmentVM feedItemFragmentVM4 = this.a.LIZIZ;
                    if (feedItemFragmentVM4 != null && (qLiveData15 = feedItemFragmentVM4.f10066m) != null) {
                        qLiveData15.postValue(data);
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.LIZLLL;
        if (feedItemFragmentVM4 != null && (qLiveData10 = feedItemFragmentVM4.e) != null) {
            qLiveData10.observe(c1025120cfr, new AObserverS258S0100000_28(this, 2));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.LIZLLL;
        if (feedItemFragmentVM5 != null && (qLiveData9 = feedItemFragmentVM5.f) != null) {
            qLiveData9.observe(c1025120cfr, new AObserverS258S0100000_28(this, 3));
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.LIZLLL;
        if (feedItemFragmentVM6 != null && (qLiveData8 = feedItemFragmentVM6.k) != null) {
            qLiveData8.observe(c1025120cfr, new AObserverS258S0100000_28(this, 4));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.LIZLLL;
        if (feedItemFragmentVM7 != null && (qLiveData7 = feedItemFragmentVM7.b) != null) {
            qLiveData7.observe(c1025120cfr, new AObserverS258S0100000_28(this, 5));
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.LIZLLL;
        if (feedItemFragmentVM8 != null && (qLiveData6 = feedItemFragmentVM8.H3) != null) {
            qLiveData6.observe(c1025120cfr, new AObserverS259S0100000_29(this, 24));
        }
        C1655810t56 c1655810t562 = this.LJ;
        if (c1655810t562 != null && (qLiveData5 = c1655810t562.z) != null) {
            qLiveData5.observe(c1025120cfr, new AObserverS259S0100000_29(this, 19));
        }
        C1655810t56 c1655810t563 = this.LJ;
        if (c1655810t563 != null && (qLiveData4 = c1655810t563.K) != null) {
            qLiveData4.observe(c1025120cfr, new AObserverS259S0100000_29(this, 20));
        }
        C1655810t56 c1655810t564 = this.LJ;
        if (c1655810t564 != null && (qLiveData3 = c1655810t564.f3554J) != null) {
            qLiveData3.observe(c1025120cfr, new AObserverS259S0100000_29(this, 21));
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AggregatedItemTransferPresenter$realObserve$13(this, null), 3, null);
        FeedItemFragmentVM feedItemFragmentVM9 = this.LIZLLL;
        if (feedItemFragmentVM9 != null && (qLiveData2 = feedItemFragmentVM9.v2) != null) {
            qLiveData2.observe(c1025120cfr, new AObjectS166S0100000_29(this, 37));
        }
        C1655810t56 c1655810t565 = this.LJ;
        if (c1655810t565 != null && (qLiveData = c1655810t565.B) != null) {
            qLiveData.observe(c1025120cfr, new AObserverS259S0100000_29(this, 22));
        }
    }
}
