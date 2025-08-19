package Y;

import X.C0LMU;
import X.C1318760kJT;
import X.C1333820khl;
import X.C1653880t1z;
import X.C1656400t63;
import X.C1656410t64;
import X.C1656470t6A;
import X.C1666750tMk;
import X.C1670170tSG;
import X.C1670670tT4;
import X.C1670680tT5;
import X.C1681590tkg;
import X.C927620a8b;
import X.InterfaceC1652680t03;
import X.InterfaceC1652700t05;
import X.InterfaceC1666790tMo;
import X.InterfaceC1668730tPw;
import X.RunnableC1670410tSe;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes28.dex */
public class AObjectS338S0200000_33 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedFirstFrameParam feedFirstFrameParam = (FeedFirstFrameParam) aObjectS338S0200000_33.l1;
        BaseFeedPlayerView baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.onRenderFirstFrame(feedFirstFrameParam.LIZLLL());
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedPlayCompletedParam feedPlayCompletedParam = (FeedPlayCompletedParam) aObjectS338S0200000_33.l1;
        InterfaceC1652680t03 interfaceC1652680t03 = videoItemParams.mStoryItemComponent;
        if (interfaceC1652680t03 != null) {
            interfaceC1652680t03.onPlayCompleted(feedPlayCompletedParam.getId());
            return null;
        }
        return null;
    }

    public static final Object invoke$14(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        ((C1656400t63) aObjectS338S0200000_33.l0).g.k.postValue(((FeedFirstFrameParam) aObjectS338S0200000_33.l1).LIZLLL().getId());
        return null;
    }

    public static final Object invoke$16(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedPlayProgressParam feedPlayProgressParam = (FeedPlayProgressParam) aObjectS338S0200000_33.l1;
        InterfaceC1652700t05 interfaceC1652700t05 = videoItemParams.mUniversalActivityEntranceView;
        if (interfaceC1652700t05 != null) {
            interfaceC1652700t05.LIZ(videoItemParams.getAweme(), feedPlayProgressParam.LJFF());
            return null;
        }
        return null;
    }

    public static final Object invoke$19(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        C1653880t1z c1653880t1z = (C1653880t1z) aObjectS338S0200000_33.l0;
        if (c1653880t1z.Y((VideoItemParams) aObjectS338S0200000_33.l1) && c1653880t1z.isViewValid()) {
            C927620a8b.LIZ().LIZJ();
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        C1670680tT5 c1670680tT5 = (C1670680tT5) aObjectS338S0200000_33.l0;
        TagLayout tagLayout = (TagLayout) aObjectS338S0200000_33.l1;
        c1670680tT5.getClass();
        if (tagLayout != null) {
            tagLayout.LJIILLIIL("");
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        QArchLiveData qArchLiveData = (QArchLiveData) aObjectS338S0200000_33.l0;
        Object obj = aObjectS338S0200000_33.l1;
        TransmitHandler transmitHandler = QArchLiveData.d;
        qArchLiveData.setValue(obj);
        Function1<T, Void> function1 = qArchLiveData.c;
        if (function1 != 0) {
            function1.invoke(obj);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedPausePlayParam feedPausePlayParam = (FeedPausePlayParam) aObjectS338S0200000_33.l1;
        InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
        if (interfaceC1668730tPw != null) {
            feedPausePlayParam.getId();
            interfaceC1668730tPw.LIZ();
        }
        InterfaceC1666790tMo interfaceC1666790tMo = videoItemParams.commonVideoDelegate;
        if (interfaceC1666790tMo != null) {
            interfaceC1666790tMo.LIZ();
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedPlayBufferingParam feedPlayBufferingParam = (FeedPlayBufferingParam) aObjectS338S0200000_33.l1;
        InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
        if (interfaceC1668730tPw != null) {
            feedPlayBufferingParam.getId();
            interfaceC1668730tPw.onBuffering(feedPlayBufferingParam.LIZJ());
            return null;
        }
        return null;
    }

    public static final Object invoke$12(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedPlayProgressParam feedPlayProgressParam = (FeedPlayProgressParam) aObjectS338S0200000_33.l1;
        EventBus.getDefault().post(new C0LMU(videoItemParams.getAweme(), feedPlayProgressParam.LJFF(), feedPlayProgressParam.getListFragmentPanel()));
        return null;
    }

    public static final Object invoke$13(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        EventBus.getDefault().post(new PlayerControllerVideoStatusEvent(videoItemParams.getAweme(), videoItemParams.getEventType(), videoItemParams.getPageType(), 2, ((FeedResumePlayParam) aObjectS338S0200000_33.l1).getListFragmentPanel()));
        return null;
    }

    public static final Object invoke$15(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        EventBus.getDefault().post(new PlayerControllerVideoStatusEvent(videoItemParams.getAweme(), videoItemParams.getEventType(), videoItemParams.getPageType(), 2, ((FeedResumePlayParam) aObjectS338S0200000_33.l1).getListFragmentPanel()));
        return null;
    }

    public static final Object invoke$17(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        EventBusWrapper.post(new C1681590tkg(videoItemParams.getAweme(), videoItemParams.getEventType(), null, ((FeedResumePlayParam) aObjectS338S0200000_33.l1).getListFragmentPanel()));
        EventBusWrapper.post(new C1656470t6A());
        return null;
    }

    public static final Object invoke$20(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedPlayProgressParam feedPlayProgressParam = (FeedPlayProgressParam) aObjectS338S0200000_33.l1;
        EventBus.getDefault().post(new C0LMU(videoItemParams.getAweme(), feedPlayProgressParam.LJFF(), feedPlayProgressParam.getListFragmentPanel()));
        return null;
    }

    public static final Object invoke$21(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedFirstFrameParam feedFirstFrameParam = (FeedFirstFrameParam) aObjectS338S0200000_33.l1;
        EventBusWrapper.post(new C1681590tkg(videoItemParams.getAweme(), videoItemParams.getEventType(), feedFirstFrameParam.LIZLLL(), feedFirstFrameParam.getListFragmentPanel()));
        EventBusWrapper.post(new C1656470t6A());
        return null;
    }

    public static final Object invoke$3(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        C1670670tT4 c1670670tT4 = (C1670670tT4) aObjectS338S0200000_33.l0;
        ((TagLayout) aObjectS338S0200000_33.l1).LIZJ(c1670670tT4.b.k.getAweme(), c1670670tT4.b.k.getAweme().getVideoLabels(), TagLayout.o);
        C1333820khl.LIZ(null, "getPrivateModeChange_private");
        return null;
    }

    public static final Object invoke$7(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        EventBusWrapper.post(new C1681590tkg(videoItemParams.getAweme(), videoItemParams.getEventType(), null, ((FeedResumePlayParam) aObjectS338S0200000_33.l1).getListFragmentPanel()));
        EventBusWrapper.post(new C1656470t6A());
        return null;
    }

    public static final Object invoke$8(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l0;
        FeedFirstFrameParam feedFirstFrameParam = (FeedFirstFrameParam) aObjectS338S0200000_33.l1;
        EventBusWrapper.post(new C1681590tkg(videoItemParams.getAweme(), videoItemParams.getEventType(), feedFirstFrameParam.LIZLLL(), feedFirstFrameParam.getListFragmentPanel()));
        EventBusWrapper.post(new C1656470t6A());
        return null;
    }

    public static final Object invoke$10(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        C1666750tMk c1666750tMk = (C1666750tMk) aObjectS338S0200000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l1;
        c1666750tMk.getClass();
        c1666750tMk.n = new RunnableC1670410tSe(c1666750tMk, videoItemParams);
        if (c1666750tMk.g.F.getValue() != null && c1666750tMk.g.F.getValue().booleanValue()) {
            c1666750tMk.g.F.observe(c1666750tMk.d, new AObserverS263S0100000_33(c1666750tMk, 172));
            return null;
        }
        c1666750tMk.n.run();
        c1666750tMk.n = null;
        return null;
    }

    public static final Object invoke$11(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        C1656410t64 c1656410t64 = (C1656410t64) aObjectS338S0200000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l1;
        c1656410t64.getClass();
        C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
        FeedItemFragmentVM feedItemFragmentVM = c1656410t64.g;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "startPlayAnimation");
            feedItemFragmentVM.f10066m.postValue("startPlayAnimation");
        }
        if (!C1670170tSG.LJ(videoItemParams.getAweme())) {
            int iLJI = videoItemParams.LJI();
            boolean zLJJJJLL = videoItemParams.LJJJJLL();
            c1656410t64.qContext.context();
            videoItemParams.LJJJJI().getAid();
            C1670170tSG.LJI(iLJI, zLJJJJLL, C1670170tSG.LIZLLL(videoItemParams), c1656410t64.g);
            return null;
        }
        return null;
    }

    public static final Object invoke$18(AObjectS338S0200000_33 aObjectS338S0200000_33) {
        C1656400t63 c1656400t63 = (C1656400t63) aObjectS338S0200000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS338S0200000_33.l1;
        c1656400t63.getClass();
        C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
        FeedItemFragmentVM feedItemFragmentVM = c1656400t63.g;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "startPlayAnimation");
            feedItemFragmentVM.f10066m.postValue("startPlayAnimation");
        }
        if (!C1670170tSG.LJ(videoItemParams.getAweme())) {
            Aweme awemeLJJJJI = videoItemParams.LJJJJI();
            if (awemeLJJJJI != null) {
                awemeLJJJJI.getAid();
            }
            int iLJI = videoItemParams.LJI();
            boolean zLJJJJLL = videoItemParams.LJJJJLL();
            c1656400t63.qContext.context();
            C1670170tSG.LJI(iLJI, zLJJJJLL, C1670170tSG.LIZLLL(videoItemParams), c1656400t63.g);
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$9(Y.AObjectS338S0200000_33 r6) {
        /*
            java.lang.Object r2 = r6.l0
            X.0tMk r2 = (X.C1666750tMk) r2
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            boolean r0 = r2.isViewValid()
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r1.getAweme()
            X.08c8 r3 = r1.mFeedUGView
            X.0tQ0 r6 = r1.mECVideoViewHolder
            androidx.fragment.app.Fragment r0 = r2.d
            if (r0 != 0) goto L80
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r2.qContext
            androidx.fragment.app.FragmentActivity r0 = r0.activity()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r2.qContext
            androidx.fragment.app.FragmentActivity r0 = r0.activity()
            androidx.fragment.app.FragmentManager r5 = r0.getSupportFragmentManager()
        L2e:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r2 = r2.g
            java.lang.String r1 = r1.getEventType()
            X.0Y1L r0 = X.C0Y1L.LIZIZ()
            boolean r0 = r0.LJI
            if (r0 != 0) goto L7b
            X.0coP r0 = X.C1030420coP.LIZJ()
            r0.LIZIZ = r4
            boolean r0 = X.C1028230cks.LIZ(r4)
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService r0 = com.ss.android.ugc.aweme.downgradeimpl.ShoppingAnchorServiceDowngradeImpl.LJIIL()
            r0.LJIIJJI()
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
            X.0ci9 r0 = r0.getECPlayerControllerService()
            boolean r0 = r0.LIZ(r6, r4, r5, r1)
            if (r0 == 0) goto L7d
            java.lang.String r1 = r4.getAid()
            if (r2 == 0) goto L68
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.String> r0 = r2.P1
            r0.setValue(r1)
        L68:
            com.ss.android.ugc.aweme.feed.model.FloatingCardInfo r0 = r4.getFloatingCardInfo()
            if (r0 == 0) goto L7b
            if (r3 == 0) goto L7b
            java.lang.String r1 = r4.getAid()
            if (r2 == 0) goto L7b
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.String> r0 = r2.P1
            r0.setValue(r1)
        L7b:
            r0 = 0
            return r0
        L7d:
            if (r4 == 0) goto L7b
            goto L68
        L80:
            androidx.fragment.app.Fragment r0 = r2.d
            androidx.fragment.app.FragmentManager r5 = r0.getChildFragmentManager()
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS338S0200000_33.invoke$9(Y.AObjectS338S0200000_33):java.lang.Object");
    }

    public AObjectS338S0200000_33(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
