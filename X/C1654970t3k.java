package X;

import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.component.BaseStoryItemComponent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654970t3k extends BaseStoryItemComponent {

    /* renamed from: m, reason: collision with root package name */
    public boolean f3550m;

    @Override // X.InterfaceC1652680t03
    public final int getViewHolderType() {
        return 9;
    }

    @Override // com.ss.android.ugc.aweme.aggregation.component.BaseStoryItemComponent, X.InterfaceC1652680t03
    public final void onPlayCompleted(String str) {
        Aweme aweme = this.g;
        if (aweme != null && aweme.getAwemeType() == 68) {
            return;
        }
        LJI(new C1075890dzk("on_play_completed", str));
    }

    @Override // com.ss.android.ugc.aweme.aggregation.component.BaseStoryItemComponent
    public final void LJFF(Fragment fragment) {
        int iHashCode;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<Integer> qLiveData3;
        QLiveData<Integer> qLiveData4;
        QLiveData<Boolean> qLiveData5;
        QLiveData<Boolean> qLiveData6;
        QLiveData<Boolean> qLiveData7;
        QLiveData<Boolean> qLiveData8;
        QLiveData<Boolean> qLiveData9;
        QLiveData<String> qLiveData10;
        QLiveData<Integer> qLiveData11;
        QLiveData<Integer> qLiveData12;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.LJFF(fragment);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryVideoItemComponent observeVM ");
        IFeedViewHolder currentViewHolderP = this.a.LIZLLL.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            iHashCode = currentViewHolderP.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        StringBuilderCache.release(sb);
        FeedItemFragmentVM feedItemFragmentVM = this.h;
        if (feedItemFragmentVM != null && (qLiveData12 = feedItemFragmentVM.e) != null) {
            qLiveData12.observe(fragment, new AObserverS263S0100000_33(this, 62));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.h;
        if (feedItemFragmentVM2 != null && (qLiveData11 = feedItemFragmentVM2.f) != null) {
            qLiveData11.observe(fragment, new AObserverS263S0100000_33(this, 63));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.h;
        if (feedItemFragmentVM3 != null && (qLiveData10 = feedItemFragmentVM3.k) != null) {
            qLiveData10.observe(fragment, new AObjectS170S0100000_33(this, 56));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.h;
        if (feedItemFragmentVM4 != null && (qLiveData9 = feedItemFragmentVM4.U) != null) {
            qLiveData9.observe(fragment, new AObjectS170S0100000_33(this, 57));
        }
        C1655810t56 c1655810t56 = this.i;
        if (c1655810t56 != null && (qLiveData8 = c1655810t56.a) != null) {
            qLiveData8.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0t3l
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    this.a.LJI(new C1075890dzk("show_familiar_follow_btn_widget", Boolean.valueOf(bool.booleanValue())));
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.h;
        if (feedItemFragmentVM5 != null && (qLiveData7 = feedItemFragmentVM5.V2) != null) {
            qLiveData7.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0t3m
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    this.a.LJI(new C1075890dzk("show_recommend_follow_btn_widget", Boolean.valueOf(bool.booleanValue())));
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.h;
        if (feedItemFragmentVM6 != null && (qLiveData6 = feedItemFragmentVM6.b) != null) {
            qLiveData6.observe(fragment, new AObjectS170S0100000_33(this, 58));
        }
        C1655810t56 c1655810t562 = this.i;
        if (c1655810t562 != null && (qLiveData5 = c1655810t562.c) != null) {
            qLiveData5.observe(fragment, new AObjectS170S0100000_33(this, 59));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.h;
        if (feedItemFragmentVM7 != null && (qLiveData4 = feedItemFragmentVM7.H3) != null) {
            qLiveData4.observe(fragment, new AObjectS170S0100000_33(this, 60));
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.h;
        if (feedItemFragmentVM8 != null && (qLiveData3 = feedItemFragmentVM8.L0) != null) {
            qLiveData3.observe(fragment, new AObjectS170S0100000_33(this, 53));
        }
        FeedItemFragmentVM feedItemFragmentVM9 = this.h;
        if (feedItemFragmentVM9 != null && (qLiveData2 = feedItemFragmentVM9.i) != null) {
            qLiveData2.observe(fragment, new AObjectS170S0100000_33(this, 54));
        }
        FeedItemFragmentVM feedItemFragmentVM10 = this.h;
        if (feedItemFragmentVM10 != null && (qLiveData = feedItemFragmentVM10.h) != null) {
            qLiveData.observe(fragment, new AObjectS170S0100000_33(this, 55));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1654970t3k(VideoViewHolderProducerParams params, InterfaceC1653480t1L interfaceC1653480t1L) {
        super(params, interfaceC1653480t1L);
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
