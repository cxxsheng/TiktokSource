package X;

import Y.AObjectS499S0100000_19;
import Y.AObserverS263S0100000_33;
import Y.AObserverS397S0200000_33;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669830tRi extends IExtendBusinessFeedSyncPresenter<InterfaceC861103Hy, InterfaceC1655200t47> {
    public final View d;
    public final Function0<View> e;
    public ImageView f;
    public final ViewGroup g;
    public C532180KnF h;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC861103Hy> U() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC1655200t47> W() {
        return InterfaceC1655200t47.class;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null) {
            return;
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        QLiveData<Boolean> qLiveData = feedItemFragmentVM.b;
        C1025120cfr feedItemFragment2 = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData.observe(feedItemFragment2, new AObserverS263S0100000_33(this, 126));
        QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.A6;
        C1025120cfr feedItemFragment3 = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
        qLiveData2.observe(feedItemFragment3, new AObserverS397S0200000_33(videoItemParams, this, 7));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
            if (r4 == 0) goto L8d
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            if (r0 == 0) goto L1e
            com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView r0 = r0.mBaseFeedPlayerView
            if (r0 == 0) goto L1e
            android.widget.ImageView r0 = r0.LJI()
            if (r0 != 0) goto L29
        L1e:
            android.view.View r1 = r5.d
            r0 = 2131376750(0x7f0a3a6e, float:1.8373685E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
        L29:
            r5.f = r0
            r1 = 8
            if (r0 == 0) goto L32
            r0.setVisibility(r1)
        L32:
            android.view.ViewGroup r0 = r5.g
            r0.setVisibility(r1)
            android.view.ViewGroup r0 = r5.g
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            java.lang.String r0 = r0.getEventType()
            if (r0 != 0) goto L46
            java.lang.String r0 = ""
        L46:
            X.0KnF r0 = r5.Y(r4, r0)
            if (r0 != 0) goto L4d
            return
        L4d:
            r5.h = r0
            java.util.List r1 = r5.X()
            boolean r0 = r1 instanceof java.util.Collection
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L70
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L70
        L62:
            X.0KnF r0 = r5.h
            if (r0 == 0) goto L68
            r0.b = r2
        L68:
            X.0KnF r0 = r5.h
            if (r0 == 0) goto L8d
            r0.LIZ(r4)
            return
        L70:
            java.util.Iterator r1 = r1.iterator()
        L74:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r1.next()
            X.0t47 r0 = (X.InterfaceC1655200t47) r0
            boolean r0 = r0.LJIL()
            if (r0 == 0) goto L74
            X.0KnF r0 = r5.h
            if (r0 == 0) goto L68
            r0.b = r3
            goto L68
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1669830tRi.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public C1669830tRi(View rootView, AObjectS499S0100000_19 getVideoView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(getVideoView, "getVideoView");
        this.d = rootView;
        this.e = getVideoView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ifd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C532180KnF Y(com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1669830tRi.Y(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):X.0KnF");
    }
}
