package Y;

import X.C090Q;
import X.C092D;
import X.C1048150dH0;
import X.C1071240dsF;
import X.C1074500dxV;
import X.C1075890dzk;
import X.C1076240e0J;
import X.C1077430e2E;
import X.C1092300eQD;
import X.C1653190t0s;
import X.C1657060t77;
import X.C1686330tsK;
import X.C1689120twp;
import X.C1694610u5g;
import X.C788780Uq9;
import X.C816770VuC;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.feed.presenter.FeedPhotosCoverPresenter;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentWrapperFragment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.FeedExposureStatusManager;
import com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.bottom.DPPBottomSharePresenter;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomPresenter;
import com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomTempPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSlidesHotAreaPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.feedguide.FeedExposureStatusPresenter;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.interaction.comment.presenter.CommentBottomAnimationPresenter;
import com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedDiggListPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedEpisodeActionPresenter;
import com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabDanmakuHelper;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSubtitlePresenter;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMob4ServerPresenter;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS200S1100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class AObserverS254S0100000_24 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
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
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
        }
    }

    public AObserverS254S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$27(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        UnreadShareIMReplyPresenter unreadShareIMReplyPresenter = (UnreadShareIMReplyPresenter) aObserverS254S0100000_24.l0;
        unreadShareIMReplyPresenter.L = zBooleanValue;
        unreadShareIMReplyPresenter.n0();
    }

    public static final void onChanged$29(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        ((Boolean) obj).booleanValue();
        ((CommentBottomInputPresenter) aObserverS254S0100000_24.l0).getClass();
    }

    public static final void onChanged$31(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((CommentBottomAnimationPresenter) aObserverS254S0100000_24.l0).reset();
        }
    }

    public static final void onChanged$34(AObserverS254S0100000_24 aObserverS254S0100000_24, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PadBottomTabDanmakuHelper) aObserverS254S0100000_24.l0).LIZJ();
    }

    public static final void onChanged$35(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        ((C1092300eQD) aObserverS254S0100000_24.l0).LIZJ(5, ((Boolean) obj).booleanValue());
    }

    public static final void onChanged$1(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        final FeedPhotosCoverPresenter feedPhotosCoverPresenter;
        SmartImageView smartImageView;
        if (((Boolean) obj).booleanValue() && (smartImageView = (feedPhotosCoverPresenter = (FeedPhotosCoverPresenter) aObserverS254S0100000_24.l0).f7794m) != null) {
            TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0e51
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    feedPhotosCoverPresenter.V(8);
                }
            }, 5000L);
        }
    }

    public static final void onChanged$10(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        C1077430e2E c1077430e2E = (C1077430e2E) aObserverS254S0100000_24.l0;
        c1077430e2E.getClass();
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LJ(c1077430e2E.N);
    }

    public static final void onChanged$11(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        C090Q it = (C090Q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((ActionsManager) aObserverS254S0100000_24.l0).b;
        if (aweme != null) {
            aweme.setMixInfo(it.LIZIZ);
        }
    }

    public static final void onChanged$28(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CommentBottomInputPresenter commentBottomInputPresenter = (CommentBottomInputPresenter) aObserverS254S0100000_24.l0;
        commentBottomInputPresenter.A = zBooleanValue;
        commentBottomInputPresenter.tryMobFeedButtonShow(true);
    }

    public static final void onChanged$30(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CrashlyticsWrapper.log(3, "playerOptimize", "KEY_ON_REFRESH");
        if (zBooleanValue) {
            ((CommentBottomInputPresenter) aObserverS254S0100000_24.l0).getClass();
        }
    }

    public static final void onChanged$36(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PinchSubtitlePresenter pinchSubtitlePresenter = (PinchSubtitlePresenter) aObserverS254S0100000_24.l0;
        pinchSubtitlePresenter.l = zBooleanValue;
        if (zBooleanValue) {
            pinchSubtitlePresenter.k.setVisibility(8);
        }
    }

    public static final void onChanged$4(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        TextView textView = ((DPPBottomSharePresenter) aObserverS254S0100000_24.l0).v;
        if (textView != null) {
            if (charSequence == null || charSequence.length() == 0) {
                charSequence = "分享";
            }
            textView.setText(charSequence);
        }
    }

    public static final void onChanged$5(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        C090Q it = (C090Q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((LongPressPanelDelegate) aObserverS254S0100000_24.l0).b.getAweme();
        if (aweme != null) {
            aweme.setMixInfo(it.LIZIZ);
        }
    }

    public static final void onChanged$7(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        Rect it = (Rect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        QPadFeedBottomPresenter qPadFeedBottomPresenter = (QPadFeedBottomPresenter) aObserverS254S0100000_24.l0;
        qPadFeedBottomPresenter.j.setValue(qPadFeedBottomPresenter, QPadFeedBottomPresenter.l[0], Integer.valueOf(it.width()));
    }

    public static final void onChanged$8(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        Rect it = (Rect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        QPadFeedBottomTempPresenter qPadFeedBottomTempPresenter = (QPadFeedBottomTempPresenter) aObserverS254S0100000_24.l0;
        qPadFeedBottomTempPresenter.k.setValue(qPadFeedBottomTempPresenter, QPadFeedBottomTempPresenter.n[0], Integer.valueOf(it.width()));
    }

    public static final void onChanged$13(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ && Intrinsics.areEqual(it.LIZ, ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).videoItemParams.getAweme().getAid())) {
            FriendFeedImInteractionPresenter.Z((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0, "digg");
        }
    }

    public static final void onChanged$14(AObserverS254S0100000_24 aObserverS254S0100000_24, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it, ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).videoItemParams.getAweme().getAid())) {
            FriendFeedImInteractionPresenter.Z((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0, "playComplete");
        }
    }

    public static final void onChanged$16(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderFirstFrame,observe: ");
        sb.append(it);
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        long jLIZIZ = C1653190t0s.LIZIZ.LIZIZ();
        if (jLIZIZ > 0) {
            Task.delay(jLIZIZ).continueWith(new AContinuationS672S0100000_24((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0, 7), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final void onChanged$17(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedViewPagerPageSelected,change=");
        sb.append(zBooleanValue);
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).i = true;
    }

    public static final void onChanged$18(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageSelectedLiveData,change: ");
        sb.append(zBooleanValue);
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        FriendFeedImInteractionPresenter friendFeedImInteractionPresenter = (FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0;
        friendFeedImInteractionPresenter.i = zBooleanValue;
        if (friendFeedImInteractionPresenter.a != null) {
            friendFeedImInteractionPresenter.k = zBooleanValue;
            friendFeedImInteractionPresenter.tryMobFeedButtonShow(true);
        }
        if (!zBooleanValue) {
            ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).onLeavePage();
        } else {
            ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).onEnterPage();
        }
    }

    public static final void onChanged$2(AObserverS254S0100000_24 aObserverS254S0100000_24, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity activity = ((CommentWrapperFragment) aObserverS254S0100000_24.l0).getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1686330tsK value = C092D.LIZIZ(activity).d.getValue();
        if (value != null) {
            CommentWrapperFragment commentWrapperFragment = (CommentWrapperFragment) aObserverS254S0100000_24.l0;
            Aweme aweme = value.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, it)) {
                commentWrapperFragment.xV(value);
            }
        }
    }

    public static final void onChanged$20(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefresh,isFirstPosition=");
        sb.append(zBooleanValue);
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).i = true;
        }
    }

    public static final void onChanged$21(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ && Intrinsics.areEqual(it.LIZ, ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).videoItemParams.getAweme().getAid())) {
            FriendFeedImInteractionPresenter.Z((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0, "newStrategy_digg");
        }
    }

    public static final void onChanged$22(AObserverS254S0100000_24 aObserverS254S0100000_24, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it, ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).videoItemParams.getAweme().getAid())) {
            FriendFeedImInteractionPresenter.Z((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0, "newStrategy_playComplete");
        }
    }

    public static final void onChanged$23(AObserverS254S0100000_24 aObserverS254S0100000_24, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it, ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).videoItemParams.getAweme().getAid())) {
            FriendFeedImInteractionPresenter.Z((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0, "newStrategy_playComplete-photos");
        }
    }

    public static final void onChanged$24(AObserverS254S0100000_24 aObserverS254S0100000_24, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long jLIZIZ = C1653190t0s.LIZIZ.LIZIZ();
        if (jLIZIZ > 0) {
            Task.delay(jLIZIZ).continueWith(new AContinuationS672S0100000_24((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0, 6), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final void onChanged$25(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedViewPagerPageSelected,change=");
        sb.append(zBooleanValue);
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).i = true;
    }

    public static final void onChanged$26(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageSelectedLiveData,change: ");
        sb.append(zBooleanValue);
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        FriendFeedImInteractionPresenter friendFeedImInteractionPresenter = (FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0;
        friendFeedImInteractionPresenter.i = zBooleanValue;
        if (friendFeedImInteractionPresenter.a != null) {
            friendFeedImInteractionPresenter.k = zBooleanValue;
            friendFeedImInteractionPresenter.tryMobFeedButtonShow(true);
        }
        if (!zBooleanValue) {
            ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).onLeavePage();
        } else {
            ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).onEnterPage();
        }
    }

    public static final void onChanged$32(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        String aid;
        C1074500dxV event = (C1074500dxV) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        Aweme aweme = ((Story2FeedDiggListPresenter) aObserverS254S0100000_24.l0).j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            ((Story2FeedDiggListPresenter) aObserverS254S0100000_24.l0).Z(event.LIZIZ);
            ((Story2FeedDiggListPresenter) aObserverS254S0100000_24.l0).X();
        }
    }

    public static final void onChanged$37(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        String aid;
        Aweme aweme;
        C1074500dxV event = (C1074500dxV) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        VideoItemParams videoItemParamsLJJIZ = ((FeedButtonFlashMob4ServerPresenter) aObserverS254S0100000_24.l0).LJJIZ();
        if (videoItemParamsLJJIZ != null && (aweme = videoItemParamsLJJIZ.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && event.LIZIZ) {
            FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter = (FeedButtonFlashMob4ServerPresenter) aObserverS254S0100000_24.l0;
            C816770VuC.LIZLLL(feedButtonFlashMob4ServerPresenter, feedButtonFlashMob4ServerPresenter.LJJIZ());
        }
    }

    public static final void onChanged$38(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        String aid;
        Aweme aweme;
        C1074500dxV event = (C1074500dxV) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        VideoItemParams videoItemParamsLJJIZ = ((FeedButtonFlashMobPresenter) aObserverS254S0100000_24.l0).LJJIZ();
        if (videoItemParamsLJJIZ != null && (aweme = videoItemParamsLJJIZ.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && event.LIZIZ) {
            FeedButtonFlashMobPresenter feedButtonFlashMobPresenter = (FeedButtonFlashMobPresenter) aObserverS254S0100000_24.l0;
            C816770VuC.LIZLLL(feedButtonFlashMobPresenter, feedButtonFlashMobPresenter.LJJIZ());
        }
    }

    public static final void onChanged$6(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        int[] locationArray = (int[]) obj;
        Intrinsics.checkNotNullParameter(locationArray, "locationArray");
        NestedScrollView nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObserverS254S0100000_24.l0, R.id.p3b);
        if (nestedScrollView != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(nestedScrollView, iArr);
            nestedScrollView.scrollTo(ArraysKt___ArraysKt.first(locationArray), (ArraysKt___ArraysKt.last(locationArray) - ArraysKt___ArraysKt.last(iArr)) - (nestedScrollView.getHeight() / 2));
        }
    }

    public static final void onChanged$0(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        String aid;
        if (((Boolean) obj).booleanValue()) {
            C1657060t77 c1657060t77 = (C1657060t77) aObserverS254S0100000_24.l0;
            View view = c1657060t77.K;
            if (view != null) {
                view.addOnLayoutChangeListener(c1657060t77.L);
            }
            C1657060t77 c1657060t772 = (C1657060t77) aObserverS254S0100000_24.l0;
            Aweme aweme = c1657060t772.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1657060t772.z, c1657060t772.A);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                final ALambdaS200S1100000_24 aLambdaS200S1100000_24 = new ALambdaS200S1100000_24(c1657060t772, aid, 0);
                ViewTreeObserver viewTreeObserverLIZ = C1071240dsF.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                if (viewTreeObserverLIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserverLIZ, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0dsG
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            ViewTreeObserver viewTreeObserverLIZ2 = C1071240dsF.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            if (viewTreeObserverLIZ2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverLIZ2, this);
                            }
                            aLambdaS200S1100000_24.invoke();
                        }
                    });
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
                return;
            }
            return;
        }
        C1657060t77 c1657060t773 = (C1657060t77) aObserverS254S0100000_24.l0;
        View view2 = c1657060t773.K;
        if (view2 == null) {
            return;
        }
        view2.removeOnLayoutChangeListener(c1657060t773.L);
    }

    public static final void onChanged$12(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((FeedExposureStatusPresenter) aObserverS254S0100000_24.l0).LJJIZ().getAweme();
        Object second = it.getSecond();
        if (aweme != null && Intrinsics.areEqual(second, aweme.getAid()) && ((Number) it.getFirst()).floatValue() > 50.0f) {
            Lazy lazy = FeedExposureStatusManager.LIZ;
            FeedExposureStatusManager.LIZIZ(((FeedExposureStatusPresenter) aObserverS254S0100000_24.l0).LJJIJLIJ(), ((FeedExposureStatusPresenter) aObserverS254S0100000_24.l0).LJJIZ().getEventType());
        }
    }

    public static final void onChanged$15(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("photosPlayCompleted,aid=");
        sb.append(it);
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(it, ((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).videoItemParams.getAweme().getAid())) {
            FriendFeedImInteractionPresenter.Z((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0, "playComplete-photos");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("photosPlayCompleted, aid not equal,videoItemParams.aid=");
        sb2.append(((FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0).videoItemParams.getAweme().getAid());
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb2));
    }

    public static final void onChanged$19(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        C1076240e0J c1076240e0J;
        C1075890dzk it = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyEvent,event=");
        sb.append(it.LIZ);
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(it.LIZ, "on_progress_update")) {
            Object obj2 = it.LIZIZ;
            if ((obj2 instanceof C1076240e0J) && (c1076240e0J = (C1076240e0J) obj2) != null) {
                FriendFeedImInteractionPresenter friendFeedImInteractionPresenter = (FriendFeedImInteractionPresenter) aObserverS254S0100000_24.l0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("StoryProgressParams,progress=");
                sb2.append(c1076240e0J.LIZIZ);
                IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb2));
                if (c1076240e0J.LIZIZ > 98.0f) {
                    FriendFeedImInteractionPresenter.Z(friendFeedImInteractionPresenter, "playComplete-story");
                }
            }
        }
    }

    public static final void onChanged$3(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL;
        if (((Boolean) obj).booleanValue()) {
            Task.call(new ACallableS411S0100000_24((FeedCommonBottomBarPresenter) aObserverS254S0100000_24.l0, 12), MobClickHelper.getExecutorService());
            return;
        }
        FeedCommonBottomBarPresenter feedCommonBottomBarPresenter = (FeedCommonBottomBarPresenter) aObserverS254S0100000_24.l0;
        feedCommonBottomBarPresenter.x = 0L;
        View view = feedCommonBottomBarPresenter.y;
        if (view != null && (iBottomBarProviderLJJLIIIJILLIZJL = feedCommonBottomBarPresenter.LJJLIIIJILLIZJL()) != null) {
            iBottomBarProviderLJJLIIIJILLIZJL.LIZLLL(feedCommonBottomBarPresenter.LJJIZ(), view, feedCommonBottomBarPresenter.LJJLIIIIJ());
        }
        if (!ViewLeakFixV3.LIZ()) {
            return;
        }
        Context context = feedCommonBottomBarPresenter.getQContext().context();
        if (!(context instanceof AppCompatActivity) || (componentActivity = (ComponentActivity) context) == null || (lifecycle = componentActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.removeObserver(feedCommonBottomBarPresenter);
    }

    public static final void onChanged$9(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        QLiveData<Rect> qLiveData;
        if (((Boolean) obj).booleanValue()) {
            final FeedSlidesHotAreaPresenter feedSlidesHotAreaPresenter = (FeedSlidesHotAreaPresenter) aObserverS254S0100000_24.l0;
            View viewViewNullable = feedSlidesHotAreaPresenter.getQuery().find(R.id.ig__res_0x7f0a3aac).viewNullable();
            if (viewViewNullable != null) {
                if (ViewCompat.isLaidOut(viewViewNullable) && !viewViewNullable.isLayoutRequested()) {
                    Rect rect = new Rect();
                    viewViewNullable.getGlobalVisibleRect(rect);
                    FeedItemFragmentVM feedItemFragmentVM = feedSlidesHotAreaPresenter.i;
                    if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.F6) != null) {
                        qLiveData.setValue(rect);
                        return;
                    }
                    return;
                }
                viewViewNullable.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0ds1
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        QLiveData<Rect> qLiveData2;
                        view.removeOnLayoutChangeListener(this);
                        Rect rect2 = new Rect();
                        view.getGlobalVisibleRect(rect2);
                        FeedItemFragmentVM feedItemFragmentVM2 = feedSlidesHotAreaPresenter.i;
                        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.F6) != null) {
                            qLiveData2.setValue(rect2);
                        }
                    }
                });
            }
        }
    }

    public static final void onChanged$33(AObserverS254S0100000_24 aObserverS254S0100000_24, Object obj) {
        String eventType;
        Aweme aweme;
        String eventType2;
        FeedParam feedParamLJJ;
        String previousPage;
        if (((Boolean) obj).booleanValue() && ((FeedEpisodeActionPresenter) aObserverS254S0100000_24.l0).q.isActivated()) {
            HashMap map = new HashMap();
            FeedEpisodeActionPresenter feedEpisodeActionPresenter = (FeedEpisodeActionPresenter) aObserverS254S0100000_24.l0;
            VideoItemParams videoItemParamsLJJIZ = feedEpisodeActionPresenter.LJJIZ();
            Aweme aweme2 = null;
            if (videoItemParamsLJJIZ != null) {
                eventType = videoItemParamsLJJIZ.getEventType();
            } else {
                eventType = null;
            }
            String str = "";
            if (eventType == null) {
                eventType = "";
            }
            map.put("enter_from", eventType);
            VideoItemParams videoItemParamsLJJIZ2 = feedEpisodeActionPresenter.LJJIZ();
            if (videoItemParamsLJJIZ2 != null && (feedParamLJJ = videoItemParamsLJJIZ2.LJJ()) != null && (previousPage = feedParamLJJ.getPreviousPage()) != null) {
                str = previousPage;
            }
            map.put("previous_page", str);
            ILongVideoPlusService.LIZ.getClass();
            ILongVideoPlusService iLongVideoPlusServiceLIZ = ILongVideoPlusService.Companion.LIZ();
            VideoItemParams videoItemParamsLJJIZ3 = feedEpisodeActionPresenter.LJJIZ();
            if (videoItemParamsLJJIZ3 != null) {
                aweme = videoItemParamsLJJIZ3.getAweme();
            } else {
                aweme = null;
            }
            VideoItemParams videoItemParamsLJJIZ4 = feedEpisodeActionPresenter.LJJIZ();
            if (videoItemParamsLJJIZ4 != null) {
                eventType2 = videoItemParamsLJJIZ4.getEventType();
            } else {
                eventType2 = null;
            }
            map.putAll(iLongVideoPlusServiceLIZ.LJIJJ(null, aweme, eventType2));
            C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
            VideoItemParams videoItemParamsLJJIZ5 = feedEpisodeActionPresenter.LJJIZ();
            if (videoItemParamsLJJIZ5 != null) {
                aweme2 = videoItemParamsLJJIZ5.getAweme();
            }
            map.putAll(c1694610u5g.LJIILL(aweme2));
            C1689120twp.LJFF(map);
            ((FeedEpisodeActionPresenter) aObserverS254S0100000_24.l0).q.showBtn(AFLambdaS382S0000000_24.get$arr$(99));
            ((FeedEpisodeActionPresenter) aObserverS254S0100000_24.l0).getQuery().LJJIJLIJ(0);
            return;
        }
        ((FeedEpisodeActionPresenter) aObserverS254S0100000_24.l0).q.LIZIZ();
        ((FeedEpisodeActionPresenter) aObserverS254S0100000_24.l0).getQuery().LJIIL();
    }
}
