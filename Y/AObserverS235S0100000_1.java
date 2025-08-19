package Y;

import O.O;
import X.AbstractC21647719h2;
import X.C08YN;
import X.C1007503q2;
import X.C1138570fcq;
import X.C1140360ffj;
import X.C1141390fhO;
import X.C1141410fhQ;
import X.C1289590jYQ;
import X.C1386720m55;
import X.C14HE;
import X.C19353610gt;
import X.C21629519e6;
import X.C2208601BPj;
import X.C2299308su;
import X.C23646098f;
import X.C920003bv;
import X.C931203dj;
import X.C969503ju;
import X.C985403mT;
import X.C992003nX;
import X.C992103nY;
import X.C992203nZ;
import X.C992403nb;
import X.C992703ne;
import X.C992903ng;
import X.C994103ns;
import X.C994303nu;
import X.C994503nw;
import X.C994603nx;
import X.InterfaceC1659530tB6;
import X.InterfaceC5649022a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.PointF;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.aggregation.ui.FeedStoryHorizontalListPlayerView;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.detail.jingxuan.JxPadCleanModeComponent;
import com.ss.android.ugc.aweme.dislike.component.FeedDislikeRevocableComponent;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseChapterPresenter;
import com.ss.android.ugc.aweme.feed.helper.citycard.CityCardPresenter;
import com.ss.android.ugc.aweme.feed.helper.citycard.CityCardVideoMaskHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui.FeedPauseModeBottomAvoidPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui.FeedPauseModeBottomBarAnimationPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui.FeedPauseModeIntroPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeAnimateHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.component.FeedCommonBarPointEventUpComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter;
import com.ss.android.ugc.aweme.feed.subtitle.FeedSubtitlePresenter;
import com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFScrollGestureMobComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFPageReportComponent;
import com.ss.android.ugc.aweme.interaction.barrage.quick.BarragePresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.physical.LandscapeBrightnessIconPresenter;
import com.ss.android.ugc.aweme.memories.player.PlayerExtKt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.jingxuan.JingxuanSyncNoticeComponent;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletAdMaskPresenter;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.title.SearchAiSideBarTitlePresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share_fission.feed.feed_component.ShareFissionFeedComponent;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.bottom_share_button.BottomShareButtonPresenter;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.pendant.bottom.PendantBottomPresenter;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.pendant.click.PendantClickPresenter;
import com.ss.android.ugc.aweme.share_fission.model.PendantAwardData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class AObserverS235S0100000_1 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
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
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        ((Function1) aObserverS235S0100000_1.l0).invoke(obj);
    }

    public static final void onChanged$44(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        ((Function1) aObserverS235S0100000_1.l0).invoke(obj);
    }

    public AObserverS235S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObserverS235S0100000_1 aObserverS235S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aObserverS235S0100000_1.l0).invoke();
    }

    public static final void onChanged$2(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        ((FragmentActivity) aObserverS235S0100000_1.l0).finish();
    }

    public static final void onChanged$30(AObserverS235S0100000_1 aObserverS235S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((JingxuanSyncNoticeComponent) aObserverS235S0100000_1.l0).LJJIIJZLJL();
    }

    public static final void onChanged$31(AObserverS235S0100000_1 aObserverS235S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PlayletAdMaskPresenter) aObserverS235S0100000_1.l0).T();
    }

    public static final void onChanged$34(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((RSPresenter) aObserverS235S0100000_1.l0).U();
        }
    }

    public static final void onChanged$36(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        ((ShareFissionFeedComponent) aObserverS235S0100000_1.l0).LJJZ();
    }

    public static final void onChanged$4(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        ((FeedStoryHorizontalListPlayerView) aObserverS235S0100000_1.l0).getClass();
    }

    public static final void onChanged$41(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        PendantAwardData it = (PendantAwardData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PendantBottomPresenter) aObserverS235S0100000_1.l0).T(it);
    }

    public static final void onChanged$6(AObserverS235S0100000_1 aObserverS235S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedDislikeRevocableComponent) aObserverS235S0100000_1.l0).getClass();
    }

    public static final void onChanged$12(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((FeedPauseModeBottomAvoidPresenter) aObserverS235S0100000_1.l0).U(false);
            ((FeedPauseModeBottomAvoidPresenter) aObserverS235S0100000_1.l0).T(false, true, false);
        }
    }

    public static final void onChanged$15(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() != 0) {
            ((FeedCommonBarPointEventUpComponent) aObserverS235S0100000_1.l0).k = SystemClock.elapsedRealtime();
        }
    }

    public static final void onChanged$19(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        DuxTextView duxTextView;
        if (((Boolean) obj).booleanValue() && !C23646098f.LIZ() && (duxTextView = ((FeedSubtitlePresenter) aObserverS235S0100000_1.l0).b) != null) {
            duxTextView.setVisibility(8);
        }
    }

    public static final void onChanged$22(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                ((MFScrollGestureMobComponent) aObserverS235S0100000_1.l0).LLFZ();
                return;
            }
            return;
        }
        ((MFScrollGestureMobComponent) aObserverS235S0100000_1.l0).LLI();
    }

    public static final void onChanged$3(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        C08YN c08yn = (C08YN) aObserverS235S0100000_1.l0;
        c08yn.getClass();
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("height");
            ViewGroup.LayoutParams layoutParams = c08yn.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iOptInt;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08yn, layoutParams);
            }
        }
    }

    public static final void onChanged$35(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        TextView textView;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((SearchAiSideBarTitlePresenter) aObserverS235S0100000_1.l0).getView();
        if ((view instanceof DuxTextView) && (textView = (TextView) view) != null) {
            textView.setText(it);
        }
    }

    public static final void onChanged$38(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            boolean z = C994303nu.LIZIZ;
            C994103ns.LIZ();
            ((C994303nu) aObserverS235S0100000_1.l0).LIZ();
        }
    }

    public static final void onChanged$40(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        BottomShareButtonPresenter bottomShareButtonPresenter = (BottomShareButtonPresenter) aObserverS235S0100000_1.l0;
        bottomShareButtonPresenter.getClass();
        C992703ne c992703ne = ShareFissionFeedVM.s;
        View view = bottomShareButtonPresenter.a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void onChanged$5(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((JxPadCleanModeComponent) aObserverS235S0100000_1.l0).LJLIL();
        }
    }

    public static final void onChanged$7(AObserverS235S0100000_1 aObserverS235S0100000_1, Object aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        FeedDislikeRevocablePresenter feedDislikeRevocablePresenter = (FeedDislikeRevocablePresenter) aObserverS235S0100000_1.l0;
        feedDislikeRevocablePresenter.videoItemParams.isRevoicableDislike = true;
        feedDislikeRevocablePresenter.T(true);
        ((FeedDislikeRevocablePresenter) aObserverS235S0100000_1.l0).W();
    }

    public static final void onChanged$9(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        ((Function1) aObserverS235S0100000_1.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
    }

    public static final void onChanged$13(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue() && ((FeedPauseModeBottomBarAnimationPresenter) aObserverS235S0100000_1.l0).getView().getVisibility() != 8) {
            Lazy lazy = FeedPauseModeAnimateHelper.LIZ;
            FeedPauseModeAnimateHelper.LIZIZ(((FeedPauseModeBottomBarAnimationPresenter) aObserverS235S0100000_1.l0).getView(), false);
        }
    }

    public static final void onChanged$14(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue() && ((FeedPauseModeIntroPresenter) aObserverS235S0100000_1.l0).getView().getVisibility() != 8) {
            Lazy lazy = FeedPauseModeAnimateHelper.LIZ;
            FeedPauseModeAnimateHelper.LIZ(((FeedPauseModeIntroPresenter) aObserverS235S0100000_1.l0).c, true, false);
        }
    }

    public static final void onChanged$18(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (C23646098f.LIZ()) {
                FeedSubtitlePresenter feedSubtitlePresenter = (FeedSubtitlePresenter) aObserverS235S0100000_1.l0;
                feedSubtitlePresenter.T(feedSubtitlePresenter.videoItemParams.getAweme());
                return;
            }
            return;
        }
        Disposable disposable = ((FeedSubtitlePresenter) aObserverS235S0100000_1.l0).e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = ((FeedSubtitlePresenter) aObserverS235S0100000_1.l0).f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        DuxTextView duxTextView = ((FeedSubtitlePresenter) aObserverS235S0100000_1.l0).b;
        if (duxTextView == null) {
            return;
        }
        duxTextView.setVisibility(8);
    }

    public static final void onChanged$23(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        String strCurrentShowTab;
        int iIntValue = ((Number) obj).intValue();
        ((MFScrollGestureMobComponent) aObserverS235S0100000_1.l0).getClass();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    ((MFScrollGestureMobComponent) aObserverS235S0100000_1.l0).LLFZ();
                    return;
                }
                return;
            }
            ((MFScrollGestureMobComponent) aObserverS235S0100000_1.l0).LLI();
        }
    }

    public static final void onChanged$26(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((BarragePresenter) aObserverS235S0100000_1.l0).getQContext().getUiManager().rootView(), R.id.ik5);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (zBooleanValue) {
                i = 4;
            } else {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    public static final void onChanged$27(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            View view = ((LandscapeBrightnessIconPresenter) aObserverS235S0100000_1.l0).getView();
            final LandscapeBrightnessIconPresenter landscapeBrightnessIconPresenter = (LandscapeBrightnessIconPresenter) aObserverS235S0100000_1.l0;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.03qh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LandscapeBrightnessIconPresenter landscapeBrightnessIconPresenter2 = landscapeBrightnessIconPresenter;
                    View viewLLLIILIL = landscapeBrightnessIconPresenter2.LLLIILIL();
                    Integer numValueOf = Integer.valueOf(ScreenUtils.getScreenHeight(landscapeBrightnessIconPresenter2.getView().getContext()));
                    if (numValueOf.intValue() > 0 && 1 != 0) {
                        int iIntValue = numValueOf.intValue();
                        Integer numValueOf2 = Integer.valueOf(ScreenUtils.getScreenWidth(landscapeBrightnessIconPresenter2.getView().getContext()));
                        if (numValueOf2.intValue() > 0) {
                            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(Math.min(iIntValue, numValueOf2.intValue()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                            try {
                                int[] iArr = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLLLIILIL, iArr);
                                Integer numValueOf3 = Integer.valueOf(iArr[1]);
                                if (numValueOf3.intValue() > 0) {
                                    int iIntValue2 = numValueOf3.intValue();
                                    Integer numValueOf4 = Integer.valueOf(viewLLLIILIL.getHeight());
                                    if (numValueOf4.intValue() > 0) {
                                        int iIntValue3 = iIntValue2 + numValueOf4.intValue();
                                        if (iIntValue3 > iCoerceAtLeast) {
                                            float f = iCoerceAtLeast - iIntValue3;
                                            viewLLLIILIL.setTranslationY(f);
                                            ALog.i("LandscapeBrightnessIconPresenter", "updateTransY, diffY: " + f);
                                        } else {
                                            ALog.i("LandscapeBrightnessIconPresenter", "updateTransY, iconViewBottom <= targetBottom, return");
                                        }
                                    }
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.new5.uim.con7.phy.LandscapeBrightnessIconPresenter", "updateTransY", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }
            });
            return;
        }
        ((LandscapeBrightnessIconPresenter) aObserverS235S0100000_1.l0).LLLIILIL().setTranslationY(0.0f);
    }

    public static final void onChanged$28(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C2299308su c2299308su = (C2299308su) aObserverS235S0100000_1.l0;
            c2299308su.g = true;
            c2299308su.f.cancel();
            LinearLayout linearLayout = ((C2299308su) aObserverS235S0100000_1.l0).h;
            if (linearLayout != null) {
                linearLayout.setVisibility(4);
                return;
            }
            return;
        }
        ((C2299308su) aObserverS235S0100000_1.l0).g = false;
    }

    public static final void onChanged$29(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() != 0) {
            PlayerExtKt.LIZ((View) aObserverS235S0100000_1.l0, ((Boolean) it.getSecond()).booleanValue());
        }
    }

    public static final void onChanged$32(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        View view;
        float f;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = C14HE.LJIIL;
        if (!C920003bv.LIZ.LJIIIIZZ && (view = ((PoiDetailCardModulePresenter) aObserverS235S0100000_1.l0).D) != null) {
            if (zBooleanValue) {
                f = 0.3f;
            } else {
                f = 1.0f;
            }
            view.setAlpha(f);
        }
    }

    public static final void onChanged$33(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        LinearLayout linearLayout;
        float f;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = C14HE.LJIIL;
        if (!C920003bv.LIZ.LJIIIIZZ && (linearLayout = ((PoiDetailCardPictureExpModulePresenter) aObserverS235S0100000_1.l0).C) != null) {
            if (zBooleanValue) {
                f = 0.3f;
            } else {
                f = 1.0f;
            }
            linearLayout.setAlpha(f);
        }
    }

    public static final void onChanged$49(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        C1141390fhO it = (C1141390fhO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIL()) {
            DuxTextView duxTextView = ((C931203dj) aObserverS235S0100000_1.l0).a;
            if (duxTextView != null) {
                duxTextView.setText("分享视频赚现金");
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = ((C931203dj) aObserverS235S0100000_1.l0).a;
        if (duxTextView2 == null) {
            return;
        }
        duxTextView2.setText("");
    }

    public static final void onChanged$10(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        Aweme aweme;
        Video video;
        int iIntValue = ((Number) obj).intValue();
        if (((DPPAIParseChapterPresenter) aObserverS235S0100000_1.l0).LJJIZ().mFeedContext.feedPlayerContext().LJIJ() && (aweme = ((DPPAIParseChapterPresenter) aObserverS235S0100000_1.l0).LJJIZ().getAweme()) != null && (video = aweme.getVideo()) != null) {
            int duration = video.getDuration();
            ((DPPAIParseChapterPresenter) aObserverS235S0100000_1.l0).LJJLI((iIntValue / duration) * 100, duration);
        }
    }

    public static final void onChanged$16(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        try {
            if (((Boolean) obj).booleanValue()) {
                Fragment fragment = ((FeedBottomArticleAnchorPresenter) aObserverS235S0100000_1.l0).LJJIZ().fragment;
                if (fragment != null && (lifecycle2 = fragment.getLifecycle()) != null) {
                    lifecycle2.addObserver((FeedBottomArticleAnchorPresenter) aObserverS235S0100000_1.l0);
                }
                ((FeedBottomArticleAnchorPresenter) aObserverS235S0100000_1.l0).x = false;
                return;
            }
            Fragment fragment2 = ((FeedBottomArticleAnchorPresenter) aObserverS235S0100000_1.l0).LJJIZ().fragment;
            if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
                lifecycle.removeObserver((FeedBottomArticleAnchorPresenter) aObserverS235S0100000_1.l0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomArticleAnchorPresenter$observeVM$2", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onChanged$17(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        Fragment fragment;
        Lifecycle lifecycle;
        Fragment fragment2;
        Lifecycle lifecycle2;
        try {
            if (((Boolean) obj).booleanValue()) {
                VideoItemParams videoItemParamsLJJIZ = ((FeedBottomXiGuaRelativeVideoPresenter) aObserverS235S0100000_1.l0).LJJIZ();
                if (videoItemParamsLJJIZ != null && (fragment2 = videoItemParamsLJJIZ.fragment) != null && (lifecycle2 = fragment2.getLifecycle()) != null) {
                    lifecycle2.addObserver((FeedBottomXiGuaRelativeVideoPresenter) aObserverS235S0100000_1.l0);
                }
                ((FeedBottomXiGuaRelativeVideoPresenter) aObserverS235S0100000_1.l0).f10029t = false;
                return;
            }
            VideoItemParams videoItemParamsLJJIZ2 = ((FeedBottomXiGuaRelativeVideoPresenter) aObserverS235S0100000_1.l0).LJJIZ();
            if (videoItemParamsLJJIZ2 != null && (fragment = videoItemParamsLJJIZ2.fragment) != null && (lifecycle = fragment.getLifecycle()) != null) {
                lifecycle.removeObserver((FeedBottomXiGuaRelativeVideoPresenter) aObserverS235S0100000_1.l0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomXiGuaRelativeVideoPresenter$observeVM$2", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onChanged$20(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        String pagerNameByIndex = ((AbstractC21647719h2) aObserverS235S0100000_1.l0).getPagerNameByIndex(((Number) obj).intValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toSlidePage:");
        sb.append(pagerNameByIndex);
        ALog.i("GlobalGrayManager", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(pagerNameByIndex, "page_profile")) {
            GlobalGrayManager.INSTANCE.getClass();
            GlobalGrayManager.LJFF("page_profile");
        }
        if (Intrinsics.areEqual(pagerNameByIndex, "page_feed")) {
            GlobalGrayManager.INSTANCE.getClass();
            GlobalGrayManager.LIZ("page_profile");
        }
    }

    public static final void onChanged$21(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        String pagerNameByIndex = ((AbstractC21647719h2) aObserverS235S0100000_1.l0).getPagerNameByIndex(((Number) obj).intValue());
        C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slideToPage: ");
        sb.append(pagerNameByIndex);
        c2208601BPj.LIZLLL("Gray", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(pagerNameByIndex, "page_profile")) {
            GlobalGrayManagerOp.INSTANCE.getClass();
            GlobalGrayManagerOp.LIZLLL("page_profile");
        }
        if (Intrinsics.areEqual(pagerNameByIndex, "page_feed")) {
            GlobalGrayManagerOp.INSTANCE.getClass();
            GlobalGrayManagerOp.LIZ("page_profile");
        }
    }

    public static final void onChanged$24(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        String tabName = (String) obj;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (!Intrinsics.areEqual("USER", tabName)) {
            ((MPFPageReportComponent) aObserverS235S0100000_1.l0).getClass();
            String strLIZJ = C1289590jYQ.LIZJ(MPFPageReportComponent.LLFZ("USER"));
            FpsMonitorFactory.Companion.getClass();
            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(strLIZJ);
            if (fpsMonitorLIZ != null) {
                fpsMonitorLIZ.stop();
            }
        }
        ((MPFPageReportComponent) aObserverS235S0100000_1.l0).getClass();
        String strLLFZ = MPFPageReportComponent.LLFZ(tabName);
        if (strLLFZ != null) {
            MPFPageReportComponent mPFPageReportComponent = (MPFPageReportComponent) aObserverS235S0100000_1.l0;
            Boolean bool = mPFPageReportComponent.b.get(tabName);
            if (bool == null || bool.booleanValue()) {
                mPFPageReportComponent.a = strLLFZ;
                C19353610gt.LIZLLL(C985403mT.LIZ(strLLFZ), strLLFZ);
            }
            mPFPageReportComponent.b.put(tabName, Boolean.FALSE);
        }
        AppLaunchFpsReportHelp.LJFF = true;
    }

    public static final void onChanged$25(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        Pair state = (Pair) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((BarragePresenter) aObserverS235S0100000_1.l0).getQContext().getUiManager().rootView(), R.id.ik5);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (((Boolean) state.getFirst()).booleanValue()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().alpha(0.0f).setDuration(200L).start();
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().alpha(1.0f).setDuration(200L).start();
            }
        }
    }

    public static final void onChanged$39(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        String strLIZIZ;
        C1141390fhO it = (C1141390fhO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIL()) {
            DuxTextView duxTextView = ((BottomShareButtonPresenter) aObserverS235S0100000_1.l0).c;
            if (duxTextView != null) {
                C1141410fhQ c1141410fhQLJII = it.LJII();
                if (c1141410fhQLJII != null) {
                    strLIZIZ = c1141410fhQLJII.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                duxTextView.setText(strLIZIZ);
            }
            DuxImageView duxImageView = ((BottomShareButtonPresenter) aObserverS235S0100000_1.l0).b;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = ((BottomShareButtonPresenter) aObserverS235S0100000_1.l0).c;
        if (duxTextView2 != null) {
            duxTextView2.setText("分享视频");
        }
        DuxImageView duxImageView2 = ((BottomShareButtonPresenter) aObserverS235S0100000_1.l0).b;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setVisibility(8);
    }

    public static final void onChanged$42(AObserverS235S0100000_1 aObserverS235S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PendantClickPresenter pendantClickPresenter = (PendantClickPresenter) aObserverS235S0100000_1.l0;
        if (!pendantClickPresenter.c) {
            pendantClickPresenter.c = true;
            ShareFissionFeedVM.s.LIZ.storeBoolean("share_fission_click_guide_key", true);
            PendantClickPresenter pendantClickPresenter2 = (PendantClickPresenter) aObserverS235S0100000_1.l0;
            pendantClickPresenter2.getClass();
            ALog.i("PendantClickPresenter", "playClickGuideAnimation");
            LottieAnimationView lottieAnimationView = pendantClickPresenter2.b;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation("share_fission_click_guide_lottie.json");
            }
            LottieAnimationView lottieAnimationView2 = pendantClickPresenter2.b;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setImageAssetsFolder("share_fission_click_guide_lottie_images");
            }
            LottieAnimationView lottieAnimationView3 = pendantClickPresenter2.b;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setRepeatCount(-1);
            }
            LottieAnimationView lottieAnimationView4 = pendantClickPresenter2.b;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setRotationY(180.0f);
            }
            LottieAnimationView lottieAnimationView5 = pendantClickPresenter2.b;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView6 = pendantClickPresenter2.b;
            if (lottieAnimationView6 != null) {
                lottieAnimationView6.playAnimation();
            }
        }
    }

    public static final void onChanged$43(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() == 0) {
            if (!((Boolean) it.getSecond()).booleanValue()) {
                ((C1386720m55) aObserverS235S0100000_1.l0).getView().setAlpha(0.0f);
            } else {
                PlayerExtKt.LIZ(((C1386720m55) aObserverS235S0100000_1.l0).getView(), ((Boolean) it.getSecond()).booleanValue());
            }
        }
    }

    public static final void onChanged$46(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        C992903ng c992903ngLIZIZ;
        C1141390fhO it = (C1141390fhO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIL() && Intrinsics.areEqual(it.LJIIJ(), Boolean.TRUE) && (shareFissionFeedVMLIZ = ((C992003nX) aObserverS235S0100000_1.l0).LIZ()) != null) {
            C1141390fhO value = shareFissionFeedVMLIZ.f.getValue();
            if (value != null) {
                c992903ngLIZIZ = value.LIZIZ();
            } else {
                c992903ngLIZIZ = null;
            }
            InterfaceC5649022a.LIZ.getClass();
            InterfaceC5649022a interfaceC5649022aLIZ = C1140360ffj.LIZ();
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = ActivityStack.getTopActivity();
            }
            if (interfaceC5649022aLIZ != null && c992903ngLIZIZ != null && c992903ngLIZIZ.LIZJ()) {
                interfaceC5649022aLIZ.LIZ("share_fission_first_guide_popup", currentActivity, c992903ngLIZIZ.LIZIZ(), c992903ngLIZIZ.LIZ(), null, null, null, null);
            }
        }
    }

    public static final void onChanged$50(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        View view = ((C1007503q2) aObserverS235S0100000_1.l0).getQuery().find(R.id.idn).view();
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new C1138570fcq(0.4f, 0.8f, 0.74f, 1.0f)).start();
    }

    public static final void onChanged$8(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        Aweme currentItem;
        IFeedDataContext iFeedDataContextFeedDataContext;
        if (((Boolean) obj).booleanValue()) {
            FeedDislikeRevocablePresenter feedDislikeRevocablePresenter = (FeedDislikeRevocablePresenter) aObserverS235S0100000_1.l0;
            if (feedDislikeRevocablePresenter.videoItemParams.isRevoicableDislike) {
                if (feedDislikeRevocablePresenter.a) {
                    feedDislikeRevocablePresenter.T(false);
                }
                FeedDislikeRevocablePresenter feedDislikeRevocablePresenter2 = (FeedDislikeRevocablePresenter) aObserverS235S0100000_1.l0;
                if (!Intrinsics.areEqual(feedDislikeRevocablePresenter2.b, feedDislikeRevocablePresenter2.videoItemParams.getAweme())) {
                    ((FeedDislikeRevocablePresenter) aObserverS235S0100000_1.l0).W();
                }
            }
            ((FeedDislikeRevocablePresenter) aObserverS235S0100000_1.l0).a = false;
        }
        FeedDislikeRevocablePresenter feedDislikeRevocablePresenter3 = (FeedDislikeRevocablePresenter) aObserverS235S0100000_1.l0;
        InterfaceC1659530tB6 interfaceC1659530tB6 = feedDislikeRevocablePresenter3.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            currentItem = iFeedDataContextFeedDataContext.getCurrentItem();
        } else {
            currentItem = null;
        }
        feedDislikeRevocablePresenter3.b = currentItem;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.03YA] */
    public static final void onChanged$11(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        final CityCardVideoMaskHelper cityCardVideoMaskHelper;
        Aweme aweme;
        LinearLayout linearLayout;
        if (((Boolean) obj).booleanValue() && (aweme = (cityCardVideoMaskHelper = ((CityCardPresenter) aObserverS235S0100000_1.l0).a).LJFF) != null) {
            String currCityCollectionName = aweme.getCurrCityCollectionName();
            String nextCityCollectionName = aweme.getNextCityCollectionName();
            String str = CityCardVideoMaskHelper.LJIIIZ;
            if (str != null && currCityCollectionName != null) {
                if (!Intrinsics.areEqual(str, currCityCollectionName)) {
                    if (cityCardVideoMaskHelper.LIZJ == null) {
                        View view = cityCardVideoMaskHelper.LIZ;
                        if ((view instanceof ViewGroup) && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d09de, (ViewGroup) cityCardVideoMaskHelper.LIZ, true), R.id._27f_res_0x7f0abd53)) != null) {
                            cityCardVideoMaskHelper.LIZJ = linearLayout;
                            cityCardVideoMaskHelper.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.qjo);
                            cityCardVideoMaskHelper.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.qj5);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(cityCardVideoMaskHelper, linearLayout, 523));
                        }
                    }
                    if (Intrinsics.areEqual(nextCityCollectionName, CityCardVideoMaskHelper.LJIIIZ)) {
                        TextView textView = cityCardVideoMaskHelper.LIZLLL;
                        if (textView != null) {
                            textView.setText(cityCardVideoMaskHelper.LIZ.getContext().getString(R.string.__res_0x7f111bcb));
                        }
                        TextView textView2 = cityCardVideoMaskHelper.LJ;
                        if (textView2 != null) {
                            textView2.setText(currCityCollectionName);
                        }
                    } else {
                        TextView textView3 = cityCardVideoMaskHelper.LIZLLL;
                        if (textView3 != null) {
                            textView3.setText(cityCardVideoMaskHelper.LIZ.getContext().getString(R.string.__res_0x7f111b38));
                        }
                        TextView textView4 = cityCardVideoMaskHelper.LJ;
                        if (textView4 != null) {
                            textView4.setText(currCityCollectionName);
                        }
                    }
                    final View view2 = cityCardVideoMaskHelper.LIZJ;
                    if (view2 != null) {
                        ((LiveData) ((CityCardVideoMaskHelper.VideoMaskStatus) cityCardVideoMaskHelper.LJIIIIZZ.getValue()).a.getValue()).setValue(Boolean.TRUE);
                        view2.setVisibility(0);
                        view2.setAlpha(1.0f);
                        if (cityCardVideoMaskHelper.LJI == null) {
                            cityCardVideoMaskHelper.LJI = new Runnable() { // from class: X.03YA
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    final CityCardVideoMaskHelper cityCardVideoMaskHelper2 = cityCardVideoMaskHelper;
                                    if (cityCardVideoMaskHelper2.LJII == null) {
                                        final View view3 = view2;
                                        cityCardVideoMaskHelper2.getClass();
                                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
                                        objectAnimatorOfFloat.setDuration(400L);
                                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03Y9
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                cityCardVideoMaskHelper2.LIZ(view3);
                                            }
                                        });
                                        cityCardVideoMaskHelper2.LJII = objectAnimatorOfFloat;
                                    }
                                    Animator animator = cityCardVideoMaskHelper.LJII;
                                    if (animator != null) {
                                        animator.start();
                                    }
                                }
                            };
                        }
                        TimonTransmit.android_view_View_removeCallbacks(view2, cityCardVideoMaskHelper.LJI);
                        Animator animator = cityCardVideoMaskHelper.LJII;
                        if (animator != null) {
                            animator.cancel();
                        }
                        TimonTransmit.android_view_View_postDelayed(view2, cityCardVideoMaskHelper.LJI, 1200L);
                    }
                } else {
                    return;
                }
            }
            CityCardVideoMaskHelper.LJIIIZ = currCityCollectionName;
        }
    }

    public static final void onChanged$37(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) throws Throwable {
        VideoViewHolder videoViewHolder;
        Aweme aweme;
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        Iterator<View> it;
        View view;
        if (((Boolean) obj).booleanValue()) {
            boolean z = C994303nu.LIZIZ;
            IFeedViewHolder currentViewHolderP = ((ShareFissionFeedComponent) aObserverS235S0100000_1.l0).a.getCurrentViewHolderP();
            FragmentActivity fragmentActivityLJJLIIJ = ((ShareFissionFeedComponent) aObserverS235S0100000_1.l0).LJJLIIJ();
            if (currentViewHolderP instanceof VideoViewHolder) {
                videoViewHolder = (VideoViewHolder) currentViewHolderP;
            } else {
                videoViewHolder = null;
            }
            if (!(fragmentActivityLJJLIIJ instanceof FragmentActivity)) {
                fragmentActivityLJJLIIJ = null;
            }
            if (videoViewHolder != null) {
                aweme = videoViewHolder.getAweme();
                frameLayout = videoViewHolder.C;
            } else {
                aweme = null;
                frameLayout = null;
            }
            if ((frameLayout instanceof ViewGroup) && frameLayout != null) {
                if (C21629519e6.LJJJIL(aweme)) {
                    try {
                        it = new C994503nw(frameLayout).iterator();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha7.f.fee246.swi13", "gv", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("SwipeUpGuideView", O.C("findViewById error:", e.getMessage()));
                    }
                    do {
                        C994603nx c994603nx = (C994603nx) it;
                        if (c994603nx.hasNext()) {
                            view = (View) c994603nx.next();
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            break;
                        }
                    } while (view.getId() != R.id.vac);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jm);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.jm);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                break;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                viewGroup = null;
            }
            if (!C994303nu.LIZIZ && currentViewHolderP != null && fragmentActivityLJJLIIJ != null && viewGroup != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d14d1, viewGroup, false);
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                C994303nu c994303nu = new C994303nu(fragmentActivityLJJLIIJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                if (!C994303nu.LIZIZ) {
                    C994103ns.LIZ();
                    LottieAnimationView lottieAnimationView = c994303nu.LIZ;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setVisibility(0);
                    }
                    LottieAnimationView lottieAnimationView2 = c994303nu.LIZ;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setAnimation("share_fission_swipe_up_lottie.json");
                    }
                    LottieAnimationView lottieAnimationView3 = c994303nu.LIZ;
                    if (lottieAnimationView3 != null) {
                        lottieAnimationView3.setImageAssetsFolder("share_fission_swipe_up_lottie_images");
                    }
                    LottieAnimationView lottieAnimationView4 = c994303nu.LIZ;
                    if (lottieAnimationView4 != null) {
                        lottieAnimationView4.setRepeatCount(1);
                    }
                    LottieAnimationView lottieAnimationView5 = c994303nu.LIZ;
                    if (lottieAnimationView5 != null) {
                        lottieAnimationView5.playAnimation();
                    }
                }
            }
        }
    }

    public static final void onChanged$47(AObserverS235S0100000_1 aObserverS235S0100000_1, Object it) {
        Integer numValueOf;
        String str;
        QLiveData<PendantAwardData> qLiveData;
        PendantAwardData value;
        Intrinsics.checkNotNullParameter(it, "it");
        C969503ju c969503ju = (C969503ju) aObserverS235S0100000_1.l0;
        c969503ju.getClass();
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(c969503ju.getQContext().activity());
        String str2 = null;
        if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.e) != null && (value = qLiveData.getValue()) != null) {
            numValueOf = Integer.valueOf(value.LIZLLL);
        } else {
            numValueOf = null;
        }
        String str3 = C992103nY.LIZ;
        if (numValueOf == null) {
            str = null;
        } else {
            Pair pair = new Pair(C992103nY.LIZIZ.get(numValueOf), "share_fission_red_packet_collect_lottie_images");
            str = (String) pair.getFirst();
            str2 = (String) pair.getSecond();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playGuideAnimation, lottieJson=");
        sb.append(str);
        sb.append(", lottieFolder=");
        sb.append(str2);
        ALog.i("PendantTopPresenter", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            LottieAnimationView lottieAnimationView = c969503ju.b;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation(str);
            }
            LottieAnimationView lottieAnimationView2 = c969503ju.b;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setImageAssetsFolder(str2);
            }
            LottieAnimationView lottieAnimationView3 = c969503ju.b;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView4 = c969503ju.b;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.playAnimation();
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView5 = c969503ju.b;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setVisibility(8);
        }
        DuxImageView duxImageView = c969503ju.a;
        if (duxImageView == null) {
            return;
        }
        duxImageView.setVisibility(0);
    }

    public static final void onChanged$45(AObserverS235S0100000_1 aObserverS235S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final C992403nb c992403nb = (C992403nb) aObserverS235S0100000_1.l0;
        c992403nb.getClass();
        ALog.i("PendantFirstGuidePresenter", "playGuideAnimation");
        if (c992403nb.f == null) {
            DuxImageView duxImageView = c992403nb.a;
            DuxImageView duxImageView2 = c992403nb.b;
            DuxImageView duxImageView3 = c992403nb.c;
            DuxImageView duxImageView4 = c992403nb.d;
            DuxImageView duxImageView5 = c992403nb.e;
            if (duxImageView != null && duxImageView2 != null && duxImageView3 != null && duxImageView4 != null && duxImageView5 != null) {
                float f = 26;
                PointF pointF = new PointF((c992403nb.getView().getWidth() / 2.0f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (c992403nb.getView().getHeight() / 2.0f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                PointF pointF2 = new PointF(c992403nb.getView().getWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 76.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 136, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.12f, 0.01f, 0.52f, 0.43f);
                Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
                Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.12f, 0.01f, 0.52f, 0.43f);
                Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
                Animator animatorT = C992403nb.T(duxImageView, pointF, pointF2, interpolatorCreate, interpolatorCreate2, 0L);
                Animator animatorT2 = C992403nb.T(duxImageView2, pointF, pointF2, interpolatorCreate, interpolatorCreate2, 83L);
                Animator animatorT3 = C992403nb.T(duxImageView3, pointF, pointF2, interpolatorCreate, interpolatorCreate2, 2 * 83);
                Animator animatorT4 = C992403nb.T(duxImageView4, pointF, pointF2, interpolatorCreate, interpolatorCreate2, 3 * 83);
                Animator animatorT5 = C992403nb.T(duxImageView5, pointF, pointF2, interpolatorCreate, interpolatorCreate2, 83 * 4);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(animatorT, animatorT2, animatorT3, animatorT4, animatorT5);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03na
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        QLiveData<String> qLiveData;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C992403nb c992403nb2 = c992403nb;
                        c992403nb2.f = null;
                        C992703ne c992703ne = ShareFissionFeedVM.s;
                        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(c992403nb2.getQContext().activity());
                        if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.d) != null) {
                            qLiveData.setValue("");
                        }
                    }
                });
                animatorSet.start();
                c992403nb.f = animatorSet;
                return;
            }
            ALog.i("PendantFirstGuidePresenter", "animation fail, view null");
            return;
        }
        ALog.i("PendantFirstGuidePresenter", "animation is playing");
    }

    public static final void onChanged$48(AObserverS235S0100000_1 aObserverS235S0100000_1, Object obj) {
        Integer num;
        int iIntValue;
        boolean z;
        String str;
        PendantAwardData it = (PendantAwardData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C969503ju c969503ju = (C969503ju) aObserverS235S0100000_1.l0;
        Integer numValueOf = Integer.valueOf(it.LIZLLL);
        if (numValueOf != null && (num = c969503ju.e.get(numValueOf)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = c969503ju.f;
        }
        DuxImageView duxImageView = c969503ju.a;
        if (duxImageView != null) {
            duxImageView.setImageResource(iIntValue);
        }
        if (it.LIZ == PendantAwardData.TaskStatus.DONE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C969503ju c969503ju2 = (C969503ju) aObserverS235S0100000_1.l0;
            Integer numValueOf2 = Integer.valueOf(it.LIZLLL);
            c969503ju2.getClass();
            String str2 = C992103nY.LIZ;
            String str3 = null;
            if (numValueOf2 == null) {
                str = null;
            } else {
                Pair pair = new Pair(C992103nY.LIZJ.get(numValueOf2), "share_fission_complete_pendant_lottie_images");
                str = (String) pair.getFirst();
                str3 = (String) pair.getSecond();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playCompleteAnimation, lottieJson=");
            sb.append(str);
            sb.append(", lottieFolder=");
            sb.append(str3);
            ALog.i("PendantTopPresenter", StringBuilderCache.release(sb));
            if (str != null && str.length() != 0 && str3 != null && str3.length() != 0) {
                LottieAnimationView lottieAnimationView = c969503ju2.c;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setAnimation(str);
                }
                LottieAnimationView lottieAnimationView2 = c969503ju2.c;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setImageAssetsFolder(str3);
                }
                LottieAnimationView lottieAnimationView3 = c969503ju2.c;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setRepeatCount(-1);
                }
                LottieAnimationView lottieAnimationView4 = c969503ju2.c;
                if (lottieAnimationView4 != null) {
                    lottieAnimationView4.setVisibility(0);
                }
                DuxImageView duxImageView2 = c969503ju2.a;
                if (duxImageView2 != null) {
                    duxImageView2.setVisibility(8);
                }
                LottieAnimationView lottieAnimationView5 = c969503ju2.c;
                if (lottieAnimationView5 != null) {
                    lottieAnimationView5.playAnimation();
                    return;
                }
                return;
            }
            LottieAnimationView lottieAnimationView6 = c969503ju2.c;
            if (lottieAnimationView6 != null) {
                lottieAnimationView6.setVisibility(8);
            }
            DuxImageView duxImageView3 = c969503ju2.a;
            if (duxImageView3 == null) {
                return;
            }
            duxImageView3.setVisibility(0);
            return;
        }
        C969503ju c969503ju3 = (C969503ju) aObserverS235S0100000_1.l0;
        LottieAnimationView lottieAnimationView7 = c969503ju3.c;
        if (lottieAnimationView7 != null && lottieAnimationView7.isAnimating()) {
            ALog.i("PendantTopPresenter", "clearCompleteAnimation, clear animation");
            LottieAnimationView lottieAnimationView8 = c969503ju3.c;
            if (lottieAnimationView8 != null) {
                lottieAnimationView8.cancelAnimation();
            }
        }
        LottieAnimationView lottieAnimationView9 = c969503ju3.c;
        if (lottieAnimationView9 == null || lottieAnimationView9.getVisibility() != 0) {
            return;
        }
        LottieAnimationView lottieAnimationView10 = c969503ju3.c;
        if (lottieAnimationView10 != null) {
            lottieAnimationView10.setVisibility(8);
        }
        DuxImageView duxImageView4 = c969503ju3.a;
        if (duxImageView4 == null) {
            return;
        }
        duxImageView4.setVisibility(0);
    }
}
