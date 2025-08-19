package Y;

import X.C094F;
import X.C09BC;
import X.C0LOB;
import X.C1302730jtc;
import X.C1305620jyH;
import X.C1309560k4d;
import X.C1311320k7T;
import X.C1311410k7c;
import X.C1311430k7e;
import X.C1319940kLN;
import X.C1325280kTz;
import X.C1333810khk;
import X.C1339660krB;
import X.C1347950l4Y;
import X.C1348690l5k;
import X.C1350630l8s;
import X.C1387960m75;
import X.C16EX;
import X.C20538015Hz;
import X.C20848816bT;
import X.InterfaceC1318170kIW;
import X.InterfaceC1333850kho;
import X.InterfaceC1339640kr9;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverGuideClickBubbleHelper;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverView;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.model.ShareRightButtonData;
import com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.landing.publish.IPublishLandingService;
import com.ss.android.ugc.aweme.main.landing.publish.PublishLandingServiceImpl;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMob4ServerPresenter;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LikeLayout;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.SingleVideoLikeLayoutHelper;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview.LikeViewHelper;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFAfterPublishComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class AObserverS258S0100000_28 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
        }
    }

    public AObserverS258S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$2(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        ((Number) obj).intValue();
        ((C1387960m75) aObserverS258S0100000_28.l0).LJIIJJI = true;
    }

    public static final void onChanged$21(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((FeedButtonFlashMob4ServerPresenter) aObserverS258S0100000_28.l0).LJJJJLI();
        }
    }

    public static final void onChanged$23(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((FeedButtonFlashMobPresenter) aObserverS258S0100000_28.l0).LJJJJLI();
        }
    }

    public static final void onChanged$3(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        ((Number) obj).intValue();
        ((C1387960m75) aObserverS258S0100000_28.l0).LJIIJJI = false;
    }

    public static final void onChanged$31(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        ((C1350630l8s) aObserverS258S0100000_28.l0).LJJJJIZL((ShareRightButtonData) obj);
    }

    public static final void onChanged$1(AObserverS258S0100000_28 aObserverS258S0100000_28, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1302730jtc c1302730jtc = ((C1387960m75) aObserverS258S0100000_28.l0).LJI;
        if (c1302730jtc != null) {
            c1302730jtc.a.setValue(it);
        }
    }

    public static final void onChanged$11(AObserverS258S0100000_28 aObserverS258S0100000_28, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper = ((FeedMusicCoverPresenterNew) aObserverS258S0100000_28.l0).Q;
        if (musicCoverGuideClickBubbleHelper != null) {
            musicCoverGuideClickBubbleHelper.LIZ();
        }
    }

    public static final void onChanged$14(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        final C1347950l4Y c1347950l4Y;
        MusicCoverView musicCoverView;
        if (((Number) obj).intValue() != 2 && (musicCoverView = (c1347950l4Y = (C1347950l4Y) aObserverS258S0100000_28.l0).LIZ) != null) {
            TimonTransmit.android_view_View_postDelayed(musicCoverView, new Runnable() { // from class: X.0l43
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1347950l4Y c1347950l4Y2 = c1347950l4Y;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holderOnResume, delay and check run layout, aweme = ");
                    sb.append(c1347950l4Y.LJFF);
                    sb.append(" isCurrentPlateInAnimation = ");
                    sb.append(c1347950l4Y.LJFF());
                    String strRelease = StringBuilderCache.release(sb);
                    c1347950l4Y2.getClass();
                    C1347950l4Y.LJI(strRelease);
                    if (c1347950l4Y.LJFF()) {
                        c1347950l4Y.LIZ("holderOnResumeDelayCheckLayout");
                    }
                }
            }, 300L);
        }
    }

    public static final void onChanged$15(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1333810khk c1333810khk = (C1333810khk) aObserverS258S0100000_28.l0;
        c1333810khk.e = zBooleanValue;
        if (zBooleanValue) {
            XGroundService xGroundService = c1333810khk.d;
            if (xGroundService != null) {
                xGroundService.LIZJ();
                return;
            }
            return;
        }
        XGroundService xGroundService2 = c1333810khk.d;
        if (xGroundService2 == null) {
            return;
        }
        xGroundService2.LIZ();
    }

    public static final void onChanged$16(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        InterfaceC1333850kho interfaceC1333850kho;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        XGroundService xGroundService = ((C1333810khk) aObserverS258S0100000_28.l0).d;
        if ((xGroundService instanceof InterfaceC1333850kho) && (interfaceC1333850kho = (InterfaceC1333850kho) xGroundService) != null) {
            interfaceC1333850kho.LIZIZ(zBooleanValue);
        }
    }

    public static final void onChanged$22(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter = (FeedButtonFlashMob4ServerPresenter) aObserverS258S0100000_28.l0;
        feedButtonFlashMob4ServerPresenter.x = zBooleanValue;
        feedButtonFlashMob4ServerPresenter.LJJJJZ(true);
    }

    public static final void onChanged$5(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        QLiveData<Boolean> qLiveData;
        ((Boolean) obj).booleanValue();
        FeedItemFragmentVM feedItemFragmentVM = ((C1387960m75) aObserverS258S0100000_28.l0).LIZLLL;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.l5) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
    }

    public static final void onChanged$6(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        C1348690l5k it = (C1348690l5k) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedCollectPresenterV2) aObserverS258S0100000_28.l0).LJJJJL(Float.valueOf(it.LIZ), it.LIZLLL);
    }

    public static final void onChanged$0(AObserverS258S0100000_28 aObserverS258S0100000_28, Object it) {
        C1302730jtc c1302730jtc;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((C1387960m75) aObserverS258S0100000_28.l0).LJIIIZ;
        if ((aweme != null && aweme.getAwemeType() == 68) || (c1302730jtc = ((C1387960m75) aObserverS258S0100000_28.l0).LJI) == null) {
            return;
        }
        c1302730jtc.a.setValue(it);
    }

    public static final void onChanged$10(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        String aid;
        C094F viewModel;
        C20848816bT c20848816bTLJIIIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ICastService.Companion companion = ICastService.LIZ;
        ICastService companion2 = companion.getInstance();
        Aweme aweme = ((ViewScalingProxyPresenter) aObserverS258S0100000_28.l0).h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion2.LJIIL(aid) && (viewModel = companion.getInstance().getViewModel()) != null && (c20848816bTLJIIIZ = viewModel.LJIIIZ()) != null) {
            c20848816bTLJIIIZ.setValue(Boolean.valueOf(zBooleanValue));
        }
    }

    public static final void onChanged$13(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        final int iIntValue = ((Number) obj).intValue();
        C1347950l4Y c1347950l4Y = (C1347950l4Y) aObserverS258S0100000_28.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("holderOnPause, mode = ");
        sb.append(iIntValue);
        sb.append(", aweme = ");
        sb.append(((C1347950l4Y) aObserverS258S0100000_28.l0).LJFF);
        String strRelease = StringBuilderCache.release(sb);
        c1347950l4Y.getClass();
        C1347950l4Y.LJI(strRelease);
        final C1347950l4Y c1347950l4Y2 = (C1347950l4Y) aObserverS258S0100000_28.l0;
        ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0l46
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!c1347950l4Y2.LJFF() && !c1347950l4Y2.LJII) {
                    C1347950l4Y.LJI("holderOnPause, current plate is not yet in opengl animation");
                    return;
                }
                C1347950l4Y c1347950l4Y3 = c1347950l4Y2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("holderOnPause, mode = ");
                sb2.append(iIntValue);
                sb2.append(", aweme = ");
                sb2.append(c1347950l4Y2.LJFF);
                String strRelease2 = StringBuilderCache.release(sb2);
                c1347950l4Y3.getClass();
                C1347950l4Y.LJI(strRelease2);
                c1347950l4Y2.LJIIIZ(true, true, true);
            }
        });
    }

    public static final void onChanged$18(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        InterfaceC1318170kIW interfaceC1318170kIW = (InterfaceC1318170kIW) aObserverS258S0100000_28.l0;
        RemindEvent remindEvent = (RemindEvent) obj;
        C20538015Hz c20538015Hz = null;
        if (remindEvent != null && remindEvent.LJIILIIL()) {
            if (remindEvent != null) {
                c20538015Hz = new C20538015Hz(remindEvent.LIZIZ(), remindEvent.LJ(), remindEvent.LJIIIZ(), remindEvent.LJIIJ(), remindEvent.LJIIJJI(), remindEvent.LJII(), remindEvent.LIZJ(), remindEvent.LJIIIIZZ(), remindEvent);
            }
            interfaceC1318170kIW.LIZ(c20538015Hz);
        }
    }

    public static final void onChanged$19(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        String str;
        String str2;
        String str3 = VideoCutDiversionTraceUtil.EXIT_TYPE_EXIT;
        C1325280kTz c1325280kTz = ((VideoCutDetailBusinessComponent) aObserverS258S0100000_28.l0).e;
        String string = null;
        if (c1325280kTz != null) {
            str = c1325280kTz.LIZIZ;
            str2 = c1325280kTz.LJII;
            string = Long.valueOf(c1325280kTz.LIZ).toString();
        } else {
            str = null;
            str2 = null;
        }
        VideoCutDiversionTraceUtil.endRecodeOnExitMiddlePage(str3, "", str, str2, string);
    }

    public static final void onChanged$24(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1311320k7T c1311320k7T = (C1311320k7T) aObserverS258S0100000_28.l0;
        if (c1311320k7T.i) {
            C1311410k7c c1311410k7c = c1311320k7T.g;
            if (c1311410k7c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
                c1311410k7c = null;
            }
            c1311410k7c.LJIILLIIL = true;
            if (zBooleanValue) {
                C1311410k7c.LJII(c1311410k7c, c1311410k7c.LJI + 1, true, 0L, false, 12);
            } else {
                int i = c1311410k7c.LJI;
                if (i >= 1) {
                    C1311410k7c.LJII(c1311410k7c, i - 1, true, 0L, false, 12);
                }
            }
            c1311410k7c.LIZLLL();
        }
    }

    public static final void onChanged$25(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        C1311320k7T c1311320k7T = (C1311320k7T) aObserverS258S0100000_28.l0;
        if (c1311320k7T.i) {
            C1311410k7c c1311410k7c = c1311320k7T.g;
            if (c1311410k7c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
                c1311410k7c = null;
            }
            C1311410k7c.LJII(c1311410k7c, iIntValue, false, 0L, true, 4);
        }
    }

    public static final void onChanged$27(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        C09BC c09bc = (C09BC) obj;
        if (C1305620jyH.LIZIZ.hasLogin()) {
            Object obj2 = c09bc.LIZIZ;
            if (obj2 == null) {
                obj2 = null;
            }
            MotionEvent motionEvent = (MotionEvent) obj2;
            if (motionEvent != null) {
                ((LikeLayout) ((SingleVideoLikeLayoutHelper) aObserverS258S0100000_28.l0).e.getValue()).LIZ(motionEvent.getX(), motionEvent.getY());
            }
        }
    }

    public static final void onChanged$28(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        Aweme aweme = ((LikeViewHelper) aObserverS258S0100000_28.l0).d;
        if (aweme != null && !ModelExtKt.LJIIIIZZ(aweme)) {
            ((LikeViewHelper) aObserverS258S0100000_28.l0).LJIIJJI().setTag(R.id.z90, "click_double_like");
            ((LikeViewHelper) aObserverS258S0100000_28.l0).LJIIJJI().performClick();
        }
    }

    public static final void onChanged$29(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        Object obj2 = ((C09BC) obj).LIZIZ;
        if (obj2 == null) {
            obj2 = null;
        }
        UiExtKt.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1309560k4d) aObserverS258S0100000_28.l0).a, R.id.yf4), new ALambdaS888S0100000_4((Boolean) obj2, 745));
    }

    public static final void onChanged$30(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        IPublishLandingService iPublishLandingServiceLJI = PublishLandingServiceImpl.LJI();
        ActivityResultCaller fragment = ((MPFAfterPublishComponent) aObserverS258S0100000_28.l0).getFragment();
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.page.IMainPageFragment");
        InterfaceC1339640kr9 interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment;
        Intent intent = ((MPFAfterPublishComponent) aObserverS258S0100000_28.l0).getActivity().getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        Object obj2 = ((C09BC) obj).LIZIZ;
        if (obj2 == null) {
            obj2 = null;
        }
        iPublishLandingServiceLJI.LIZLLL(interfaceC1339640kr9, intent, (C16EX) obj2);
    }

    public static final void onChanged$4(AObserverS258S0100000_28 aObserverS258S0100000_28, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Intrinsics.checkNotNullParameter(it, "it");
        C1387960m75 c1387960m75 = (C1387960m75) aObserverS258S0100000_28.l0;
        if (c1387960m75.LJIIJJI) {
            FeedItemFragmentVM feedItemFragmentVM2 = c1387960m75.LIZLLL;
            if ((feedItemFragmentVM2 == null || (qLiveData2 = feedItemFragmentVM2.b) == null || qLiveData2.getValue() == null) && (feedItemFragmentVM = ((C1387960m75) aObserverS258S0100000_28.l0).LIZLLL) != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.postValue(Boolean.TRUE);
            }
        }
    }

    public static final void onChanged$8(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        ((Number) obj).intValue();
        if (IPadCommonServiceDelegate.INSTANCE.LIZIZ()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ViewScalingProxyPresenter$observeVM$2_onChanged");
            final com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.ViewScalingProxyPresenter) aObserverS258S0100000_28.l0;
            transmitHandler.post(new Runnable() { // from class: X.1IlC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C21589719Um c21589719Um;
                    C21588719Uc c21588719Uc;
                    VideoItemParams videoItemParams;
                    InterfaceC1659530tB6 interfaceC1659530tB6;
                    String eventType;
                    AbstractC2396701IlF abstractC2396701IlF;
                    com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter2 = viewScalingProxyPresenter;
                    if ((viewScalingProxyPresenter2.e instanceof C2396721IlH) && (c21589719Um = viewScalingProxyPresenter2.u) != null && (c21588719Uc = viewScalingProxyPresenter2.v) != null) {
                        float f = c21589719Um.LIZ;
                        float f2 = c21589719Um.LIZIZ;
                        float f3 = c21588719Uc.LIZ;
                        if (f3 != 0.0f && (videoItemParams = viewScalingProxyPresenter2.videoItemParams) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && interfaceC1659530tB6.getContextP() != null) {
                            QContext qContext = viewScalingProxyPresenter2.getQContext();
                            C1025120cfr c1025120cfr = viewScalingProxyPresenter2.videoItemParams.feedItemFragment;
                            Intrinsics.checkNotNull(c1025120cfr);
                            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
                            AbstractC2396701IlF abstractC2396701IlF2 = viewScalingProxyPresenter2.e;
                            if (abstractC2396701IlF2 != null) {
                                abstractC2396701IlF2.LIZ();
                            }
                            AbstractC2396701IlF abstractC2396701IlF3 = viewScalingProxyPresenter2.f;
                            if (abstractC2396701IlF3 != null) {
                                abstractC2396701IlF3.LIZ();
                            }
                            AbstractC2396701IlF abstractC2396701IlF4 = viewScalingProxyPresenter2.g;
                            if (abstractC2396701IlF4 != null) {
                                abstractC2396701IlF4.LIZ();
                            }
                            viewScalingProxyPresenter2.w.LIZ();
                            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                            VideoItemParams videoItemParams2 = viewScalingProxyPresenter2.videoItemParams;
                            if (videoItemParams2 != null) {
                                eventType = videoItemParams2.getEventType();
                            } else {
                                eventType = null;
                            }
                            if (anonymousClass1454.LJIIJJI(viewScalingProxyPresenter2.h, eventType) && (abstractC2396701IlF = viewScalingProxyPresenter2.f9953J) != null) {
                                abstractC2396701IlF.LIZ();
                            }
                            MutableLiveData<C21589719Um> mutableLiveData = feedItemFragmentVM.e5;
                            c21589719Um.LIZ = f;
                            c21589719Um.LIZIZ = f2;
                            mutableLiveData.setValue(c21589719Um);
                            MutableLiveData<C21588719Uc> mutableLiveData2 = feedItemFragmentVM.f5;
                            c21588719Uc.LIZ = f3;
                            mutableLiveData2.setValue(c21588719Uc);
                        }
                    }
                }
            });
        }
    }

    public static final void onChanged$9(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        String aid;
        C094F viewModel;
        C20848816bT c20848816bTLJIIIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ICastService.Companion companion = ICastService.LIZ;
        ICastService companion2 = companion.getInstance();
        Aweme aweme = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.ViewScalingProxyPresenter) aObserverS258S0100000_28.l0).h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion2.LJIIL(aid) && (viewModel = companion.getInstance().getViewModel()) != null && (c20848816bTLJIIIZ = viewModel.LJIIIZ()) != null) {
            c20848816bTLJIIIZ.setValue(Boolean.valueOf(zBooleanValue));
        }
    }

    public static final void onChanged$17(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        HotSearchEntity data;
        List<HotSearchItem> list;
        HotSearchListResponse it = (HotSearchListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1319940kLN c1319940kLN = ((HotSpotChannelFragment) aObserverS258S0100000_28.l0).f;
        if (c1319940kLN != null && (data = it.getData()) != null && (list = data.getList()) != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<? extends HotSearchItem> listEmptyList = c1319940kLN.b;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listEmptyList);
            int size = arrayList.size();
            arrayList.addAll(list);
            c1319940kLN.b = arrayList;
            c1319940kLN.notifyItemRangeInserted(size, list.size());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$20(Y.AObserverS258S0100000_28 r2, java.lang.Object r3) {
        /*
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L4c
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent r0 = (com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent) r0
            int r1 = r3.intValue()
            kotlin.Lazy r0 = r0.e
            java.lang.Object r0 = r0.getValue()
            X.19ej r0 = (X.AbstractC21633419ej) r0
            if (r0 == 0) goto L4c
            java.lang.String r1 = r0.getPagerNameByIndex(r1)
        L1a:
            java.lang.String r0 = "page_setting"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L33
            java.lang.Object r1 = r2.l0
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent r1 = (com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LJIIIZ(r0)
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent r0 = (com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent) r0
            r0.getClass()
        L32:
            return
        L33:
            java.lang.String r0 = "page_feed"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L32
            java.lang.Object r1 = r2.l0
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent r1 = (com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent) r1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LJIIIZ(r0)
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent r0 = (com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent) r0
            r0.getClass()
            return
        L4c:
            r1 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS258S0100000_28.onChanged$20(Y.AObserverS258S0100000_28, java.lang.Object):void");
    }

    public static final void onChanged$26(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        boolean z;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1311320k7T c1311320k7T = (C1311320k7T) aObserverS258S0100000_28.l0;
        if (c1311320k7T.i) {
            C1311410k7c c1311410k7c = null;
            if (zBooleanValue) {
                C1311410k7c c1311410k7c2 = c1311320k7T.g;
                if (c1311410k7c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
                    c1311410k7c2 = null;
                }
                C1311430k7e c1311430k7e = c1311410k7c2.LJIJI;
                if (c1311430k7e.g && !c1311430k7e.h && !c1311410k7c2.LJIJ) {
                    z = true;
                } else {
                    z = false;
                }
                c1311320k7T.k = z;
                C1311410k7c c1311410k7c3 = ((C1311320k7T) aObserverS258S0100000_28.l0).g;
                if (c1311410k7c3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
                } else {
                    c1311410k7c = c1311410k7c3;
                }
                c1311410k7c.LJ();
                return;
            }
            if (!c1311320k7T.k) {
                return;
            }
            C1311410k7c c1311410k7c4 = c1311320k7T.g;
            if (c1311410k7c4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
            } else {
                c1311410k7c = c1311410k7c4;
            }
            c1311410k7c.LJI();
        }
    }

    public static final void onChanged$7(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        String pagerNameByIndex = ((ViewPagerFragmentComponent) aObserverS258S0100000_28.l0).LJIL().getPagerNameByIndex(iIntValue);
        Object objLJIILL = ((ViewPagerFragmentComponent) aObserverS258S0100000_28.l0).LJIILL();
        Intrinsics.checkNotNull(objLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
        ((C0LOB) objLJIILL).LJIJI(pagerNameByIndex);
        if (!Intrinsics.areEqual(pagerNameByIndex, "page_feed")) {
            C1339660krB.LIZIZ = String.valueOf(iIntValue);
            IFeedViewHolder iFeedViewHolderLJIL = ((ViewPagerFragmentComponent) aObserverS258S0100000_28.l0).LJIILL().Iw().LJIL();
            if (iFeedViewHolderLJIL != null) {
                iFeedViewHolderLJIL.onHolderPause(6);
            }
        }
    }

    public static final void onChanged$12(AObserverS258S0100000_28 aObserverS258S0100000_28, Object obj) {
        View viewLJJIJL;
        Set<String> linkedHashSet;
        QLiveData<Set<String>> qLiveData;
        View viewLJJIJL2;
        Set scenes = (Set) obj;
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = (FeedMusicCoverPresenterNew) aObserverS258S0100000_28.l0;
        if (!scenes.isEmpty()) {
            AsyncQuery asyncQueryQuery = feedMusicCoverPresenterNew.x.LIZ.query();
            if (asyncQueryQuery != null && (viewLJJIJL2 = asyncQueryQuery.LJIIJ(R.id.eo1).LJJIJL()) != null) {
                viewLJJIJL2.setVisibility(4);
            }
        } else {
            AsyncQuery asyncQueryQuery2 = feedMusicCoverPresenterNew.x.LIZ.query();
            if (asyncQueryQuery2 != null && (viewLJJIJL = asyncQueryQuery2.LJIIJ(R.id.eo1).LJJIJL()) != null) {
                viewLJJIJL.setVisibility(0);
            }
        }
        C1347950l4Y c1347950l4Y = ((FeedMusicCoverPresenterNew) aObserverS258S0100000_28.l0).P0;
        if (c1347950l4Y != null) {
            FeedItemFragmentVM feedItemFragmentVM = c1347950l4Y.LIZLLL;
            if (feedItemFragmentVM == null || (qLiveData = feedItemFragmentVM.U4) == null || (linkedHashSet = qLiveData.getValue()) == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            if (linkedHashSet.contains("listen_video") && c1347950l4Y.LJFF()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ListenerAweme is showing, turn off our animation, aweme = ");
                sb.append(c1347950l4Y.LJFF);
                C1347950l4Y.LJI(StringBuilderCache.release(sb));
            }
        }
    }
}
