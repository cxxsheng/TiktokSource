package X;

import Y.AObserverS259S0100000_29;
import Y.ATListenerS635S0100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mPI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399250mPI extends MomentLongPressBasePresenter {
    public IPinchViewModel C;
    public boolean D;
    public final ATListenerS635S0100000_29 E;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter
    public final View.OnTouchListener a0() {
        return this.E;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter
    public final void c0() {
        QLiveData<String> qLiveData;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        if (this.D) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                iPlayerManagerLJIIJ.stopPlay();
            }
            FeedItemFragmentVM feedItemFragmentVM = this.i;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.s5) != null) {
                qLiveData.setValue("long_press_end");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1399250mPI(LegacyParams legacyParams) {
        super(legacyParams, R.id.dyb, false, false);
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.E = new ATListenerS635S0100000_29(this, 2);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void U(C1025120cfr itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        this.C = FeedPinchService.INSTANCE.getPinchViewModel(itemFragment.getActivity(), this.j);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.k) != null) {
            qLiveData2.observe(fragment, new AObserverS259S0100000_29(this, 53));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.i;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.p) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 54));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter
    public final void b0(float f, float f2) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C1400610mRU c1400610mRU;
        C1402430mUQ c1402430mUQ;
        MomentFeedPageParam value;
        String value2;
        C1402880mV9 c1402880mV9;
        QArchLiveData<String> qArchLiveData;
        QArchLiveData<String> qArchLiveData2;
        String previousPage;
        String enterMethodValue;
        QArchLiveData<MomentFeedPageParam> qArchLiveData3;
        Aweme aweme;
        QArchLiveData<Boolean> qArchLiveData4;
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        boolean zIsFromUpdateNoticeBobble = false;
        if ((c1401650mTA != null && (qArchLiveData4 = c1401650mTA.g) != null && Intrinsics.areEqual(qArchLiveData4.getValue(), Boolean.TRUE)) || (interfaceC1659530tB6 = this.d.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null) {
            return;
        }
        this.D = true;
        if (feedPlayerContext.LJIJJLI(this.l)) {
            feedPlayerContext.LJIIJ().LLIIJLIL().setLoop(true);
            return;
        }
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            C1404970mYW.LIZLLL(aweme);
        }
        feedPlayerContext.LJJIJL(this.l, false, this.d.mFeedContext.getCurrentViewHolderP());
        if (!Intrinsics.areEqual(this.j, "close_friends_moment") || (c1402430mUQ = (c1400610mRU = this.a).LJFF) == null) {
            return;
        }
        C1402880mV9 c1402880mV92 = c1400610mRU.LIZ;
        String enterFrom = null;
        if (c1402880mV92 != null && (qArchLiveData3 = c1402880mV92.h) != null) {
            value = qArchLiveData3.getValue();
        } else {
            value = null;
        }
        if (value == null || (enterMethodValue = value.getEnterMethodValue()) == null || !enterMethodValue.equals("token_find_popup")) {
            C1402880mV9 c1402880mV93 = this.a.LIZ;
            if (c1402880mV93 != null && (qArchLiveData2 = c1402880mV93.i) != null) {
                value2 = qArchLiveData2.getValue();
            } else {
                value2 = null;
            }
            if (Intrinsics.areEqual(value2, "") || (c1402880mV9 = this.a.LIZ) == null || (qArchLiveData = c1402880mV9.i) == null || qArchLiveData.getValue() != null) {
            }
        }
        boolean zLJIIIZ = c1402430mUQ.LJIIIZ();
        if (value != null) {
            previousPage = value.getPreviousPage();
            enterFrom = value.getEnterFrom();
        } else {
            previousPage = null;
        }
        if (value != null) {
            zIsFromUpdateNoticeBobble = value.isFromUpdateNoticeBobble();
        }
        C1402410mUO.LJIIJJI(c1402430mUQ, previousPage, zLJIIIZ ? 1 : 0, enterFrom, zIsFromUpdateNoticeBobble, "longpress", null, false);
    }
}
