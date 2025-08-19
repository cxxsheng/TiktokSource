package Y;

import X.AbstractC1672280tVf;
import X.C03O8;
import X.C0XNL;
import X.C0YRL;
import X.C1044620dBJ;
import X.C1072310dty;
import X.C10L4;
import X.C1102804Cx;
import X.C1230970i1s;
import X.C1320800kMl;
import X.C13S7;
import X.C14BS;
import X.C1668800tQ3;
import X.C1668970tQK;
import X.C1668980tQL;
import X.C1669160tQd;
import X.C1672260tVd;
import X.C1679820thp;
import X.C1679840thr;
import X.C1690690tzM;
import X.C1692800u2l;
import X.C1692870u2s;
import X.C1694610u5g;
import X.C1695090u6S;
import X.C1695110u6U;
import X.C1696090u84;
import X.C1696930u9Q;
import X.C1697090u9g;
import X.C1697120u9j;
import X.C1699130uCy;
import X.C1699310uDG;
import X.C1699330uDI;
import X.C1699360uDL;
import X.C1699410uDQ;
import X.C1699630uDm;
import X.C1699660uDp;
import X.C281310Ata;
import X.C281320Atb;
import X.C649702Yq;
import X.DialogInterfaceOnShowListenerC1669010tQO;
import X.InterfaceC1362450lRw;
import X.InterfaceC1685090tqK;
import X.InterfaceC1696870u9K;
import X.InterpolatorC1218690hi4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayOptConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.OftenWatchInfoViewHolder;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity;
import com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPContentViewTransparentErrorExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.refactor.detail.CompilationDetailFragmentV2;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerActivity;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.playlet.experiment.SearchPlayletOptExperiment;
import com.ss.android.ugc.aweme.playlet.feed.bottom.FeedBottomSeriesPresenter;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoListViewHolder;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.MorePlayletButtonActionType;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerRightBottomRecommendPresenter;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletBottomBarEnterOptExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.RecommendEntranceStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ACListenerS70S0100000_33 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
        }
    }

    public ACListenerS70S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        OftenWatchInfoViewHolder oftenWatchInfoViewHolder = (OftenWatchInfoViewHolder) aCListenerS70S0100000_33.l0;
        int i = OftenWatchInfoViewHolder.s;
        oftenWatchInfoViewHolder.LJIILIIL(false);
    }

    public static final void onClick$2(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        OftenWatchInfoViewHolder oftenWatchInfoViewHolder = (OftenWatchInfoViewHolder) aCListenerS70S0100000_33.l0;
        int i = OftenWatchInfoViewHolder.s;
        oftenWatchInfoViewHolder.LJIILIIL(true);
    }

    public static final void onClick$0(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$0(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$10(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$7(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$11(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$8(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$12(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$9(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$13(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$10(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$14(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$11(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$15(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$12(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$16(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$13(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$17(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$14(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$18(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$15(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$19(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$16(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$20(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$17(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$21(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$18(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$22(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$19(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$23(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$20(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$3(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$1(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$4(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$2(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$5(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$3(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$6(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$4(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$7(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        LongPressLayout longPressLayout = (LongPressLayout) aCListenerS70S0100000_33.l0;
        View.OnClickListener onClickListener = longPressLayout.o;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        if (!longPressLayout.r) {
            longPressLayout.p.onClick(view);
        }
        longPressLayout.r = false;
    }

    public static final void onClick$8(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$5(aCListenerS70S0100000_33, view);
        }
    }

    public static final void onClick$9(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS70S0100000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS70S0100000_33.class.getName());
            LIZ$6(aCListenerS70S0100000_33, view);
        }
    }

    public static void LIZ$5(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String simpleName;
        aCListenerS70S0100000_33.getClass();
        C14BS.LIZIZ.LIZ().LIZJ(((C10L4) aCListenerS70S0100000_33.l0).c.LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.fra.FlsProfileAwemeListFragment$initView$1", "com_ss_android_ugc_aweme_feedliveshare_screen_fragment_FlsProfileAwemeListFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String simpleName;
        C1072310dty c1072310dty;
        Aweme aweme;
        PinchBasicPresenter pinchBasicPresenter;
        ViewGroup viewGroup;
        PinchBasicPresenter pinchBasicPresenter2 = (PinchBasicPresenter) aCListenerS70S0100000_33.l0;
        if (!pinchBasicPresenter2.A && (c1072310dty = pinchBasicPresenter2.z) != null && (aweme = c1072310dty.LIZ) != null && !pinchBasicPresenter2.LJJJJIZL().Su(aweme.getAid()) && (viewGroup = (pinchBasicPresenter = (PinchBasicPresenter) aCListenerS70S0100000_33.l0).l) != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewGroup, pinchBasicPresenter.C);
            TimonTransmit.android_view_View_postDelayed(viewGroup, pinchBasicPresenter.C, ViewConfiguration.getDoubleTapTimeout());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.pin.PinchBasicPresenter$clickListener$1", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_pinch_PinchBasicPresenter$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        DoubleColumnActivity doubleColumnActivity;
        C1679840thr c1679840thr;
        FragmentActivity activity = ((DoubleColumnFragment) aCListenerS70S0100000_33.l0).getActivity();
        String simpleName = null;
        if ((activity instanceof DoubleColumnActivity) && (doubleColumnActivity = (DoubleColumnActivity) activity) != null) {
            C1679820thp c1679820thp = ((DoubleColumnFragment) aCListenerS70S0100000_33.l0).r;
            if (c1679820thp != null && (c1679840thr = c1679820thp.g) != null) {
                LottieAnimationView lottieAnimationView = c1679840thr.i;
                if (lottieAnimationView != null) {
                    lottieAnimationView.cancelAnimation();
                }
                View view2 = c1679840thr.h;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            doubleColumnActivity.Y3(1);
            AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(doubleColumnActivity.c);
            if (abstractC1672280tVfLIZ != null) {
                abstractC1672280tVfLIZ.LIZIZ();
            }
            doubleColumnActivity.X3(null, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.double_column.fra.DoubleColumnFragment$onActivityCreated$7", "com_ss_android_ugc_aweme_feed_double_column_fragment_DoubleColumnFragment$onActivityCreated$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$13(Y.ACListenerS70S0100000_33 r5, android.view.View r6) {
        /*
            r5.getClass()
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r6)
            r4 = 0
            if (r0 != 0) goto L44
            java.lang.Object r2 = r5.l0
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2 r2 = (com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2) r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r2.h
            java.lang.String r0 = "mAweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = X.C1693080u3D.LJFF(r1)
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.h
            com.ss.ugc.aweme.EntertainmentUIConfig r0 = r0.entertainmentUiConfig
            if (r0 == 0) goto L44
            com.ss.ugc.aweme.EntertainmentBlockCardInfo r0 = r0.blockCardInfo
            if (r0 == 0) goto L44
            java.util.List<com.ss.ugc.aweme.EntertainmentButtonInfo> r0 = r0.flowBottomButtons
            if (r0 == 0) goto L44
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.EntertainmentButtonInfo r0 = (com.ss.ugc.aweme.EntertainmentButtonInfo) r0
            if (r0 == 0) goto L44
            java.lang.String r1 = r0.schema
        L33:
            if (r1 == 0) goto L44
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2 r0 = (com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2) r0
            r0.LIZ(r1)
            goto L44
        L3d:
            X.0u2M r0 = r2.W
            if (r0 == 0) goto L44
            java.lang.String r1 = r0.LJIIIZ
            goto L33
        L44:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L90
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L90
            if (r0 == 0) goto L9c
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L90
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L90
            if (r0 == 0) goto L9c
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L90
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L90
            r2.<init>()     // Catch: java.lang.Exception -> L90
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L90
            r2.append(r0)     // Catch: java.lang.Exception -> L90
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L90
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L90
            r2.append(r0)     // Catch: java.lang.Exception -> L90
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L90
            if (r6 == 0) goto L7d
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L90
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L90
        L7d:
            r2.append(r4)     // Catch: java.lang.Exception -> L90
            r2.append(r1)     // Catch: java.lang.Exception -> L90
            r2.append(r3)     // Catch: java.lang.Exception -> L90
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L90
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L90
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L90
            return
        L90:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pay.qp.pay.FeedPaymentCardPresenterV2$setViewsState$1$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_payment_qpresenter_payment_FeedPaymentCardPresenterV2$setViewsState$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS70S0100000_33.LIZ$13(Y.ACListenerS70S0100000_33, android.view.View):void");
    }

    public static void LIZ$16(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        Fragment pocketFragment;
        SeriesPocketDialog seriesPocketDialog;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(((SeriesVideoListViewHolder) aCListenerS70S0100000_33.l0).a)) {
            Aweme currentAwemePlaying = ((SeriesVideoListViewHolder) aCListenerS70S0100000_33.l0).b.getCurrentAwemePlaying();
            SeriesVideoListViewHolder seriesVideoListViewHolder = (SeriesVideoListViewHolder) aCListenerS70S0100000_33.l0;
            Aweme aweme = seriesVideoListViewHolder.r;
            if (aweme != null) {
                if (PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIJ()) {
                    C13S7.LJIIJ(512000L, aweme);
                }
                InterfaceC1696870u9K<Aweme, K, VM> interfaceC1696870u9K = seriesVideoListViewHolder.b;
                if (interfaceC1696870u9K != 0) {
                    pocketFragment = interfaceC1696870u9K.getPocketFragment();
                } else {
                    pocketFragment = null;
                }
                if ((pocketFragment instanceof SeriesPocketDialog) && (seriesPocketDialog = (SeriesPocketDialog) pocketFragment) != null) {
                    seriesPocketDialog.resetScale();
                }
                for (InterfaceC1362450lRw interfaceC1362450lRw : seriesVideoListViewHolder.h) {
                    Object value = seriesVideoListViewHolder.i.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    interfaceC1362450lRw.VN((View) value, aweme, "", null, currentAwemePlaying);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.SeriesVideoListViewHolder$onBind$1", "com_ss_android_ugc_aweme_playlet_pocket_SeriesVideoListViewHolder$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String simpleName;
        CommonItemView commonItemView = ((SettingPlayerManagerActivity) aCListenerS70S0100000_33.l0).g;
        if (commonItemView != null && commonItemView.LJIIIZ()) {
            CommonItemView commonItemView2 = ((SettingPlayerManagerActivity) aCListenerS70S0100000_33.l0).g;
            if (commonItemView2 != null) {
                commonItemView2.setChecked(false);
            }
            FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(false);
            C1668980tQL.LIZ(false);
        } else if (!C1669160tQd.LIZIZ()) {
            FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(true);
            SettingPlayerManagerActivity settingPlayerManagerActivity = (SettingPlayerManagerActivity) aCListenerS70S0100000_33.l0;
            settingPlayerManagerActivity.getClass();
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                C1668980tQL.LIZIZ("switch_on_fail");
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "跳转失败");
            } else {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(topActivity);
                duxAlertDialogBuilder.title("权限设置");
                duxAlertDialogBuilder.message("后台小窗播放功能需要\n在应用管理中开启悬浮窗权限");
                duxAlertDialogBuilder.negativeButton("下次再说", AFLambdaS446S0000000_33.get$arr$(48));
                duxAlertDialogBuilder.positiveButton("去开启", new ALambdaS609S0200000_33(topActivity, settingPlayerManagerActivity, 15));
                DialogInterfaceOnShowListenerC1669010tQO onShowListener = new DialogInterface.OnShowListener() { // from class: X.0tQO
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("small_window_enter_method", "setting");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_open_guide_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "mobSettingGuideShow", "(Ljava/lang/String;)V", "0");
                    }
                };
                duxAlertDialogBuilder.getClass();
                Intrinsics.checkNotNullParameter(onShowListener, "onShowListener");
                duxAlertDialogBuilder.LIZIZ = onShowListener;
                duxAlertDialogBuilder.show();
            }
        } else {
            CommonItemView commonItemView3 = ((SettingPlayerManagerActivity) aCListenerS70S0100000_33.l0).g;
            if (commonItemView3 != null) {
                commonItemView3.setChecked(true);
            }
            FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(true);
            C1668980tQL.LIZ(true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingPlayerManagerActivity$initKeepPiP$1", "com_ss_android_ugc_aweme_setting_ui_SettingPlayerManagerActivity$initKeepPiP$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String simpleName;
        ((PadPIPComponent) aCListenerS70S0100000_33.l0).LJLJJLL();
        Aweme currentAweme = ((PadPIPComponent) aCListenerS70S0100000_33.l0).getCurrentAweme();
        PadPIPHelper.LIZ.getClass();
        C1668970tQK.LJIIIZ(currentAweme, "small_window_click_back", PadPIPHelper.LJIILL.getValue());
        C1668970tQK.LJIIJ(true);
        PadPIPComponent padPIPComponent = (PadPIPComponent) aCListenerS70S0100000_33.l0;
        padPIPComponent.getClass();
        if (BgAudioPlayAutoPlayConfig.LIZIZ()) {
            padPIPComponent.LLILLIZIL(padPIPComponent.a.feedViewPagerContext().LJIIIIZZ());
        } else {
            padPIPComponent.LLILL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.PadPIPComponent$moveToPreAction$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_pip_component_PadPIPComponent$moveToPreAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$10(Y.ACListenerS70S0100000_33 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS70S0100000_33.LIZ$10(Y.ACListenerS70S0100000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$11(Y.ACListenerS70S0100000_33 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS70S0100000_33.LIZ$11(Y.ACListenerS70S0100000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$12(Y.ACListenerS70S0100000_33 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS70S0100000_33.LIZ$12(Y.ACListenerS70S0100000_33, android.view.View):void");
    }

    public static void LIZ$15(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String eventType;
        String str;
        SeriesStructV2 seriesStructV2;
        String eventType2;
        String aid;
        String authorUid;
        String eventType3;
        String eventType4;
        Aweme aweme;
        VideoItemParams videoItemParams;
        String aid2;
        VideoItemParams videoItemParams2;
        String playletFromGroupId;
        SeriesStructV2 seriesStructV22;
        String aid3;
        Long l;
        FragmentActivity fragmentActivity;
        String aid4;
        aCListenerS70S0100000_33.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            FeedBottomSeriesPresenter feedBottomSeriesPresenter = (FeedBottomSeriesPresenter) aCListenerS70S0100000_33.l0;
            Context context = feedBottomSeriesPresenter.getView().getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                QArchLiveData<String> playletBarClickLiveData = ((FeedItemFragmentVM) ViewModelProviders.of(fragmentActivity).get(FeedItemFragmentVM.class)).getPlayletBarClickLiveData();
                Aweme aweme2 = feedBottomSeriesPresenter.g;
                if (aweme2 != null) {
                    aid4 = aweme2.getAid();
                } else {
                    aid4 = null;
                }
                playletBarClickLiveData.setValue(aid4);
            }
            PlayletCenterSourceHolder.INSTANCE.updateEntrance("playlet_bottom_bar");
            Aweme aweme3 = feedBottomSeriesPresenter.g;
            VideoItemParams videoItemParams3 = feedBottomSeriesPresenter.i;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            C1695090u6S.LIZIZ(eventType, aweme3, null);
            BottomBarName bottomBarName = BottomBarName.PLAYLET;
            String str2 = "";
            if (!TextUtils.isEmpty(bottomBarName.getNameValue())) {
                String str3 = feedBottomSeriesPresenter.h;
                if (str3 == null) {
                    str3 = "";
                }
                String nameValue = bottomBarName.getNameValue();
                Aweme aweme4 = feedBottomSeriesPresenter.g;
                if (aweme4 == null || (aid3 = aweme4.getAid()) == null) {
                    aid3 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                Aweme aweme5 = feedBottomSeriesPresenter.g;
                if (aweme5 != null) {
                    l = aweme5.authorUserId;
                } else {
                    l = null;
                }
                C1320800kMl.LIZJ(str3, nameValue, aid3, String.valueOf(l), null, new ALambdaS912S0100000_28(feedBottomSeriesPresenter, 319));
            }
            Aweme aweme6 = feedBottomSeriesPresenter.g;
            if (aweme6 != null && (seriesStructV22 = aweme6.seriesInfo) != null) {
                str = seriesStructV22.seriesId;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                PlayletVideoParam playletVideoParam = new PlayletVideoParam();
                Aweme aweme7 = feedBottomSeriesPresenter.g;
                if (aweme7 != null) {
                    seriesStructV2 = aweme7.seriesInfo;
                } else {
                    seriesStructV2 = null;
                }
                playletVideoParam.setPlayletInfo(seriesStructV2);
                VideoItemParams videoItemParams4 = feedBottomSeriesPresenter.i;
                if (videoItemParams4 != null) {
                    eventType2 = videoItemParams4.getEventType();
                } else {
                    eventType2 = null;
                }
                playletVideoParam.setPreviousPage(eventType2);
                Aweme aweme8 = feedBottomSeriesPresenter.g;
                if (aweme8 != null) {
                    aid = aweme8.getAid();
                } else {
                    aid = null;
                }
                playletVideoParam.setFeedGroupIdForPlayletVideo(aid);
                Aweme aweme9 = feedBottomSeriesPresenter.g;
                if (aweme9 != null) {
                    authorUid = aweme9.getAuthorUid();
                } else {
                    authorUid = null;
                }
                playletVideoParam.setUserId(authorUid);
                playletVideoParam.setShowDialogPlayletList(true);
                Aweme aweme10 = feedBottomSeriesPresenter.g;
                if (aweme10 != null && (playletFromGroupId = aweme10.getPlayletFromGroupId()) != null) {
                    str2 = playletFromGroupId;
                }
                playletVideoParam.setSeriesFromGroupId(str2);
                playletVideoParam.setFeedPlayletBar(true);
                VideoItemParams videoItemParams5 = feedBottomSeriesPresenter.i;
                if (videoItemParams5 != null) {
                    eventType3 = videoItemParams5.getEventType();
                } else {
                    eventType3 = null;
                }
                if (TextUtils.equals(eventType3, "general_search")) {
                    if (!(feedBottomSeriesPresenter.getView().getContext() instanceof DetailActivity)) {
                        if (SearchPlayletOptExperiment.INSTANCE.getConfig().getNeedContinuePlay()) {
                            playletVideoParam.setSessionId(Integer.MIN_VALUE);
                        }
                        playletVideoParam.setEnterMethodForPerformance("native_bar");
                    } else {
                        playletVideoParam.setEnterMethodForPerformance("video_detail_page_native_bar");
                    }
                }
                playletVideoParam.setEnterMethod("feed");
                playletVideoParam.setPreviousPage(feedBottomSeriesPresenter.h);
                VideoItemParams videoItemParams6 = feedBottomSeriesPresenter.i;
                if (videoItemParams6 != null) {
                    eventType4 = videoItemParams6.getEventType();
                } else {
                    eventType4 = null;
                }
                if (TextUtils.equals(eventType4, "general_search")) {
                    if ((feedBottomSeriesPresenter.getView().getContext() instanceof DetailActivity) && PlayletBottomBarEnterOptExperiment.LIZ() && (videoItemParams2 = feedBottomSeriesPresenter.i) != null) {
                        C1696930u9Q.LIZJ(videoItemParams2);
                    }
                } else {
                    if (PlayletBottomBarEnterOptExperiment.LIZ() && (videoItemParams = feedBottomSeriesPresenter.i) != null) {
                        C1696930u9Q.LIZJ(videoItemParams);
                    }
                    VideoItemParams videoItemParams7 = feedBottomSeriesPresenter.i;
                    if (videoItemParams7 != null && (aweme = videoItemParams7.getAweme()) != null && aweme.grantByStrategyConfig != null) {
                        C1696090u84.LIZ = aweme;
                    }
                }
                IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                Context context2 = feedBottomSeriesPresenter.getQContext().context();
                Aweme aweme11 = feedBottomSeriesPresenter.g;
                if (aweme11 != null) {
                    aid2 = aweme11.getAid();
                } else {
                    aid2 = null;
                }
                iPlayletActivityStartServiceActivity.startVideoPlayActivity(context2, playletVideoParam, aid2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.FeedBottomSeriesPresenter$onSyncBind$3", "com_ss_android_ugc_aweme_playlet_feed_bottom_FeedBottomSeriesPresenter$onSyncBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String str;
        String str2;
        Context context;
        String str3;
        Object obj;
        PlayletVideoParam playletVideoParam;
        String trackParamsExtra;
        String str4;
        PlayletInnerRightBottomRecommendPresenter playletInnerRightBottomRecommendPresenter = (PlayletInnerRightBottomRecommendPresenter) aCListenerS70S0100000_33.l0;
        HashMap<String, C1697120u9j> map = playletInnerRightBottomRecommendPresenter.g;
        SeriesStructV2 seriesStructV2 = playletInnerRightBottomRecommendPresenter.f;
        String str5 = "";
        if (seriesStructV2 == null || (str = seriesStructV2.seriesId) == null) {
            str = "";
        }
        C1697120u9j c1697120u9j = map.get(str);
        String simpleName = null;
        if (c1697120u9j != null) {
            c1697120u9j.LIZIZ = true;
            PlayletInnerRightBottomRecommendPresenter playletInnerRightBottomRecommendPresenter2 = (PlayletInnerRightBottomRecommendPresenter) aCListenerS70S0100000_33.l0;
            HashMap<String, C1697120u9j> map2 = playletInnerRightBottomRecommendPresenter2.g;
            SeriesStructV2 seriesStructV22 = playletInnerRightBottomRecommendPresenter2.f;
            if (seriesStructV22 == null || (str2 = seriesStructV22.seriesId) == null) {
                str2 = "";
            }
            map2.put(str2, c1697120u9j);
            PlayletInnerRightBottomRecommendPresenter playletInnerRightBottomRecommendPresenter3 = (PlayletInnerRightBottomRecommendPresenter) aCListenerS70S0100000_33.l0;
            RecommendEntranceStruct recommendEntranceStruct = c1697120u9j.LIZ;
            View view2 = playletInnerRightBottomRecommendPresenter3.a;
            if (view2 != null) {
                context = view2.getContext();
            } else {
                context = null;
            }
            if ((context instanceof FragmentActivity) && context != null && (str3 = recommendEntranceStruct.schema) != null && str3.length() > 0) {
                C281320Atb c281320AtbLIZ = C281310Ata.LIZ(str3);
                String strValueOf = String.valueOf(context.hashCode());
                SeriesStructV2 seriesStructV23 = playletInnerRightBottomRecommendPresenter3.f;
                if (seriesStructV23 != null && (str4 = seriesStructV23.seriesId) != null) {
                    str5 = str4;
                }
                c281320AtbLIZ.LIZ("preloadDataId", C649702Yq.LIZ(recommendEntranceStruct.recommendEntranceType, strValueOf, str5));
                String string = c281320AtbLIZ.LIZLLL().toString();
                HashMap map3 = new HashMap();
                SeriesViewModel seriesViewModel = playletInnerRightBottomRecommendPresenter3.e;
                if (seriesViewModel != null && (playletVideoParam = seriesViewModel.L0) != null && (trackParamsExtra = playletVideoParam.getTrackParamsExtra()) != null && trackParamsExtra.length() > 0) {
                    AhaUtil.Companion.getClass();
                    JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(trackParamsExtra);
                    if (jSONObjectString2JSONObject != null) {
                        map3.put("play_video_type", jSONObjectString2JSONObject.optString("play_video_type"));
                    }
                }
                PlayletCenterSourceHolder.INSTANCE.getClass();
                HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
                if (mapLIZIZ != null && (obj = mapLIZIZ.get("rank_num")) != null) {
                    map3.put("rank_num", obj);
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, C1697090u9g.LJJI(string, "playlet", map3, 28));
                smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0WcQ
                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        super.onSuccess();
                        ALog.i("PlayletInnerRightBottomRecommendPresenter", "jumpToRecommendPage, onSuccess");
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onFail(String str6, String str7) {
                        super.onFail(str6, str7);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("jumpToRecommendPage, onFail: url=");
                        sb.append(str6);
                        sb.append(", error=");
                        sb.append(str7);
                        ALog.e("PlayletInnerRightBottomRecommendPresenter", StringBuilderCache.release(sb));
                    }
                });
                smartRouteBuildRoute.open();
            }
            ((PlayletInnerRightBottomRecommendPresenter) aCListenerS70S0100000_33.l0).T(MorePlayletButtonActionType.CLICK, c1697120u9j.LIZ.recommendEntranceType);
        } else {
            ALog.e("PlayletInnerRightBottomRecommendPresenter", "OnClickListener, recommendEntrance is null");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.uim.pre.PlayletInnerRightBottomRecommendPresenter$onViewCreated$1", "com_ss_android_ugc_aweme_playlet_uimodule_presenter_PlayletInnerRightBottomRecommendPresenter$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String aid;
        Integer numValueOf;
        PadPIPComponent padPIPComponent;
        FloatWinMgr floatWinMgr;
        WeakReference<View> weakReference;
        View view2;
        PadPIPComponent padPIPComponent2 = (PadPIPComponent) aCListenerS70S0100000_33.l0;
        padPIPComponent2.getClass();
        boolean z = false;
        if (((Boolean) PIPContentViewTransparentErrorExperiment.LIZ.getValue()).booleanValue() && (weakReference = padPIPComponent2.L1) != null && (view2 = weakReference.get()) != null) {
            float alpha = view2.getAlpha();
            boolean z2 = !ViewExtensionsKt.isVisibile(view2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click alpha ");
            sb.append(alpha);
            sb.append(" invisible ");
            sb.append(z2);
            ALog.i("ErrorPadPIPComponent", StringBuilderCache.release(sb));
            if (view2.getAlpha() == 0.0f || z2) {
                z = true;
            }
        }
        String simpleName = null;
        if (z) {
            PadPIPComponent padPIPComponent3 = (PadPIPComponent) aCListenerS70S0100000_33.l0;
            Bundle bundle = new Bundle();
            bundle.putString("close_type", "click_content_view_transparent");
            padPIPComponent3.LJLJL(bundle);
        } else {
            Aweme currentAweme = ((PadPIPComponent) aCListenerS70S0100000_33.l0).getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            EventBusWrapper.post(new C1668800tQ3(aid));
            ((PadPIPComponent) aCListenerS70S0100000_33.l0).j.sendEmptyMessageDelayed(60, 300L);
            if (NoDoubleClickUtils.LIZ(view, 300L)) {
                QmiHandler.removeMessages2(((PadPIPComponent) aCListenerS70S0100000_33.l0).j, 60);
                PadPIPHelper.LIZ.getClass();
                MutableLiveData<Integer> mutableLiveData = PadPIPHelper.LJIILLIIL;
                Integer value = mutableLiveData.getValue();
                if (value != null) {
                    numValueOf = Integer.valueOf(value.intValue() + 1);
                } else {
                    numValueOf = null;
                }
                mutableLiveData.setValue(numValueOf);
                Pair<Integer, Integer> pairLJLLLL = ((PadPIPComponent) aCListenerS70S0100000_33.l0).LJLLLL();
                FloatWinMgr floatWinMgr2 = ((PadPIPComponent) aCListenerS70S0100000_33.l0).A;
                if (floatWinMgr2 != null) {
                    floatWinMgr2.LJIIJJI(pairLJLLLL.getFirst().intValue(), pairLJLLLL.getSecond().intValue());
                }
                PadPIPComponent padPIPComponent4 = (PadPIPComponent) aCListenerS70S0100000_33.l0;
                FloatWinMgr floatWinMgr3 = padPIPComponent4.A;
                if (floatWinMgr3 != null) {
                    floatWinMgr3.LJIIJ(padPIPComponent4.LJLLI(), R.id.sw3);
                }
                if (BgPlayOptConfig.LIZ() && (floatWinMgr = (padPIPComponent = (PadPIPComponent) aCListenerS70S0100000_33.l0).A) != null) {
                    floatWinMgr.LJIIJ(padPIPComponent.LJLLI(), R.id.sw2);
                }
                FloatWinMgr floatWinMgr4 = ((PadPIPComponent) aCListenerS70S0100000_33.l0).A;
                if (floatWinMgr4 != null) {
                    floatWinMgr4.LIZ();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS70S0100000_33.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.PadPIPComponent$switchIntoFloatWin$config$1$3", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_pip_component_PadPIPComponent$switchIntoFloatWin$config$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        boolean zAreEqual;
        String uid;
        String str;
        User user;
        CompilationFlow compilationFlowLIZ;
        List<Aweme> listNl1;
        Aweme aweme;
        User user2;
        MixStruct mixStructZk1 = ((CompilationDetailFragmentV2) aCListenerS70S0100000_33.l0).uV().Zk1();
        int iHashCode = 0;
        if (mixStructZk1 != null && (user2 = mixStructZk1.author) != null) {
            zAreEqual = Intrinsics.areEqual(user2.isSubscribeMember, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String simpleName = null;
        if (zAreEqual) {
            C1699660uDp c1699660uDp = ((CompilationDetailFragmentV2) aCListenerS70S0100000_33.l0).z;
            if (c1699660uDp != null && (compilationFlowLIZ = c1699660uDp.LIZ()) != null && (listNl1 = compilationFlowLIZ.nl1()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl1, 0)) != null) {
                CompilationDetailFragmentV2 compilationDetailFragmentV2 = (CompilationDetailFragmentV2) aCListenerS70S0100000_33.l0;
                Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
                FragmentActivity activity = compilationDetailFragmentV2.getActivity();
                Intrinsics.checkNotNull(activity);
                C1230970i1s.LIZ(activity, CompilationInnerActivity.class);
                compilationDetailFragmentV2.wV(aweme, null);
            }
        } else {
            MixStruct value = ((CompilationDetailFragmentV2) aCListenerS70S0100000_33.l0).uV().Yk1(null).LIZJ.LIZIZ.getValue();
            if (value != null && (user = value.author) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            MixStruct value2 = ((CompilationDetailFragmentV2) aCListenerS70S0100000_33.l0).uV().Yk1(null).LIZJ.LIZIZ.getValue();
            if (value2 != null) {
                str = value2.mixId;
            } else {
                str = null;
            }
            FragmentActivity activity2 = ((CompilationDetailFragmentV2) aCListenerS70S0100000_33.l0).getActivity();
            if (activity2 != null) {
                iHashCode = activity2.hashCode();
            }
            String strValueOf = String.valueOf(iHashCode);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_redirect?entry=vip_user_homepage&url_query=anchor_id%3D");
            sb.append(uid);
            sb.append("%26content_id%3D");
            sb.append(str);
            sb.append("%26container_id%3D");
            sb.append(strValueOf);
            sb.append("%26request_page%3Dvideo_compilation");
            SmartRouter.buildRoute(((CompilationDetailFragmentV2) aCListenerS70S0100000_33.l0).getActivity(), StringBuilderCache.release(sb)).open();
        }
        C1699330uDI.onVipCompilationActionEvent(((CompilationDetailFragmentV2) aCListenerS70S0100000_33.l0).uV().Zk1(), "click", "profile", "detail");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS70S0100000_33.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.de.CompilationDetailFragmentV2$onViewCreated$1$1$2", "com_ss_android_ugc_aweme_mix_refactor_detail_CompilationDetailFragmentV2$onViewCreated$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        C1699660uDp c1699660uDpLIZJ;
        CompilationFlow compilationFlowLIZ;
        C1699630uDm c1699630uDmFl1;
        MixStruct mixStructLIZ;
        String str;
        String aid;
        CompilationFlow compilationFlowLIZ2;
        List<Aweme> listNl1;
        Aweme aweme;
        aCListenerS70S0100000_33.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (c1699660uDpLIZJ = ((C1699310uDG) aCListenerS70S0100000_33.l0).LIZJ()) != null && (compilationFlowLIZ = c1699660uDpLIZJ.LIZ()) != null && (c1699630uDmFl1 = compilationFlowLIZ.Fl1()) != null && (mixStructLIZ = c1699630uDmFl1.LIZ()) != null) {
            if (C1699130uCy.LJJ(mixStructLIZ)) {
                C1699410uDQ c1699410uDQ = ((C1699310uDG) aCListenerS70S0100000_33.l0).LJFF.r9().LJIIJJI;
                if (c1699410uDQ != null) {
                    str = c1699410uDQ.LIZLLL;
                } else {
                    str = null;
                }
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                C1699410uDQ c1699410uDQ2 = ((C1699310uDG) aCListenerS70S0100000_33.l0).LJFF.r9().LJIIJJI;
                if (c1699410uDQ2 == null || (aid = c1699410uDQ2.LIZIZ) == null) {
                    C1699660uDp c1699660uDpLIZJ2 = ((C1699310uDG) aCListenerS70S0100000_33.l0).LIZJ();
                    if (c1699660uDpLIZJ2 != null && (compilationFlowLIZ2 = c1699660uDpLIZJ2.LIZ()) != null && (listNl1 = compilationFlowLIZ2.nl1()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) listNl1)) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                }
                Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
                C1699310uDG c1699310uDG = (C1699310uDG) aCListenerS70S0100000_33.l0;
                C0YRL.LIZIZ(str, awemeById, c1699310uDG.LIZJ, c1699310uDG.LIZ, null, "click_head", null, (C1699360uDL) c1699310uDG.LJI.getValue());
            } else {
                String str2 = mixStructLIZ.mixId;
                String str3 = ((C1699310uDG) aCListenerS70S0100000_33.l0).LJFF.r9().LIZLLL;
                String str4 = ((C1699310uDG) aCListenerS70S0100000_33.l0).LIZJ;
                User user = mixStructLIZ.author;
                if (user != null) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", str4), TuplesKt.to("compilation_id", str2), TuplesKt.to("to_user_id", user.getUid()), TuplesKt.to("previous_page", str3)));
                    eventMapBuilder.appendParam("relation_tag", user.getFollowStatus());
                    eventMapBuilder.appendParam("playlist_id", str2);
                    eventMapBuilder.appendParam("game_content_collection_id", mixStructLIZ.getGameContentCollectionId());
                    eventMapBuilder.appendParam("is_playlet_compilation", C1699130uCy.LJIJ(mixStructLIZ) ? 1 : 0);
                    MixEventExportExtensionKt.LIZ(eventMapBuilder, null, mixStructLIZ, 1);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "enterPersonalDetailEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                }
                User user2 = mixStructLIZ.author;
                if (user2 != null && user2.getUid() != null) {
                    C1699310uDG c1699310uDG2 = (C1699310uDG) aCListenerS70S0100000_33.l0;
                    User user3 = mixStructLIZ.author;
                    if (user3 != null) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1699310uDG2.LIZ, "//user/profile");
                        smartRouteBuildRoute.withParam("enter_from", c1699310uDG2.LIZJ);
                        smartRouteBuildRoute.withParam("uid", user3.getUid());
                        smartRouteBuildRoute.withParam("sec_user_id", user3.getSecUid());
                        smartRouteBuildRoute.withParam("profile_enterprise_type", user3.getCommerceUserLevel());
                        smartRouteBuildRoute.open();
                    }
                } else {
                    ALog.e("CompilationDetailFragment", "no mix author uid!");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailHeaderPresenter$userClick$1", "com_ss_android_ugc_aweme_mix_refactor_detail_viewpresenter_CompilationDetailHeaderPresenter$userClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b A[PHI: r5
      0x009b: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:31:0x007d, B:29:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS70S0100000_33 r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS70S0100000_33.LIZ$8(Y.ACListenerS70S0100000_33, android.view.View):void");
    }

    public static void LIZ$14(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String simpleName;
        InterfaceC1685090tqK interfaceC1685090tqKLJJJZ;
        String previousPage;
        String fromGroupId;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        aCListenerS70S0100000_33.getClass();
        Float fValueOf = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ALog.i("PaymentCardV2", "点击关闭，隐藏付费卡片");
            FeedPaymentCardPresenterV2 feedPaymentCardPresenterV2 = (FeedPaymentCardPresenterV2) aCListenerS70S0100000_33.l0;
            if (feedPaymentCardPresenterV2.H0 && (interfaceC1685090tqKLJJJZ = feedPaymentCardPresenterV2.LJJJZ()) != null) {
                String mEventType = feedPaymentCardPresenterV2.i;
                Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(FeedPaymentTrackUtil.Companion.LJIILL(feedPaymentCardPresenterV2.h, null));
                eventMapBuilderNewBuilder.appendParam("area", "lock_card");
                eventMapBuilderNewBuilder.appendParam("enter_from", feedPaymentCardPresenterV2.i);
                VideoItemParams videoItemParams = feedPaymentCardPresenterV2.g;
                if (videoItemParams != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
                    previousPage = feedParamLJJ2.getPreviousPage();
                } else {
                    previousPage = null;
                }
                eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                VideoItemParams videoItemParams2 = feedPaymentCardPresenterV2.g;
                if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                    fromGroupId = feedParamLJJ.getFromGroupId();
                } else {
                    fromGroupId = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_group_id", fromGroupId);
                eventMapBuilderNewBuilder.appendParam("is_have_coupon", C1692800u2l.LIZ(feedPaymentCardPresenterV2.h) ? 1 : 0);
                interfaceC1685090tqKLJJJZ.LJIJ(mEventType, "inc_playlet_video_close", eventMapBuilderNewBuilder.builder());
            }
            final FeedPaymentCardPresenterV2 feedPaymentCardPresenterV22 = (FeedPaymentCardPresenterV2) aCListenerS70S0100000_33.l0;
            feedPaymentCardPresenterV22.V = true;
            if (feedPaymentCardPresenterV22.F != null && feedPaymentCardPresenterV22.E != null && feedPaymentCardPresenterV22.G != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doHideAnimation-> leftRootView.translationY=");
                sb.append(feedPaymentCardPresenterV22.E.getTranslationY());
                sb.append(", rootView.translationY=");
                View view2 = feedPaymentCardPresenterV22.G;
                if (view2 != null) {
                    fValueOf = Float.valueOf(view2.getTranslationY());
                }
                sb.append(fValueOf);
                sb.append(", paymentTagView.translationY=");
                sb.append(feedPaymentCardPresenterV22.F.getTranslationY());
                ALog.i("PaymentCardV2", StringBuilderCache.release(sb));
                InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
                View view3 = feedPaymentCardPresenterV22.F;
                Intrinsics.checkNotNull(view3);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "translationY", C1102804Cx.LIZIZ(feedPaymentCardPresenterV22.getView().getContext(), 20), 0.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
                View view4 = feedPaymentCardPresenterV22.F;
                Intrinsics.checkNotNull(view4);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi4);
                View view5 = feedPaymentCardPresenterV22.E;
                Intrinsics.checkNotNull(view5);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view5, "translationY", C1102804Cx.LIZIZ(feedPaymentCardPresenterV22.getView().getContext(), 20), 0.0f);
                objectAnimatorOfFloat3.setDuration(300L);
                objectAnimatorOfFloat3.setInterpolator(interpolatorC1218690hi4);
                View view6 = feedPaymentCardPresenterV22.E;
                Intrinsics.checkNotNull(view6);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view6, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat4.setDuration(300L);
                objectAnimatorOfFloat4.setInterpolator(interpolatorC1218690hi4);
                View view7 = feedPaymentCardPresenterV22.G;
                Intrinsics.checkNotNull(view7);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view7, "translationY", 0.0f, C1102804Cx.LIZIZ(feedPaymentCardPresenterV22.getView().getContext(), 30));
                objectAnimatorOfFloat5.setDuration(300L);
                objectAnimatorOfFloat5.setInterpolator(interpolatorC1218690hi4);
                View view8 = feedPaymentCardPresenterV22.G;
                Intrinsics.checkNotNull(view8);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view8, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat6.setDuration(300L);
                objectAnimatorOfFloat6.setInterpolator(interpolatorC1218690hi4);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0tyE
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        final FeedPaymentCardPresenterV2 feedPaymentCardPresenterV23 = feedPaymentCardPresenterV22;
                        new AnimatorListenerAdapter() { // from class: X.0tyF
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Float fValueOf2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("doHideAnimation onAnimationEnd1-> leftRootView.translationY=");
                                sb2.append(feedPaymentCardPresenterV23.E.getTranslationY());
                                sb2.append(", rootView.translationY=");
                                View view9 = feedPaymentCardPresenterV23.G;
                                Float fValueOf3 = null;
                                if (view9 != null) {
                                    fValueOf2 = Float.valueOf(view9.getTranslationY());
                                } else {
                                    fValueOf2 = null;
                                }
                                sb2.append(fValueOf2);
                                sb2.append(", paymentTagView.translationY=");
                                sb2.append(feedPaymentCardPresenterV23.F.getTranslationY());
                                ALog.i("PaymentCardV2", StringBuilderCache.release(sb2));
                                feedPaymentCardPresenterV23.LJJLIIIJJIZ();
                                feedPaymentCardPresenterV23.LJJLIIIJILLIZJL();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("doHideAnimation onAnimationEnd2-> leftRootView.translationY=");
                                sb3.append(feedPaymentCardPresenterV23.E.getTranslationY());
                                sb3.append(", rootView.translationY=");
                                View view10 = feedPaymentCardPresenterV23.G;
                                if (view10 != null) {
                                    fValueOf3 = Float.valueOf(view10.getTranslationY());
                                }
                                sb3.append(fValueOf3);
                                sb3.append(", paymentTagView.translationY=");
                                sb3.append(feedPaymentCardPresenterV23.F.getTranslationY());
                                ALog.i("PaymentCardV2", StringBuilderCache.release(sb3));
                            }
                        };
                    }
                });
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0tyD
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        View view9 = feedPaymentCardPresenterV22.G;
                        if (view9 != null) {
                            ViewExtensionsKt.makeGone(view9);
                        }
                        ViewExtensionsKt.LJIIIIZZ(feedPaymentCardPresenterV22.E);
                        feedPaymentCardPresenterV22.E.setTranslationY(C1102804Cx.LIZIZ(r0.getView().getContext(), 20));
                        ViewExtensionsKt.LJIIIIZZ(feedPaymentCardPresenterV22.F);
                        feedPaymentCardPresenterV22.F.setTranslationY(-C1102804Cx.LIZIZ(r0.getView().getContext(), 20));
                        animatorSet.start();
                    }
                });
                animatorSet2.start();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS70S0100000_33.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.pay.FeedPaymentCardPresenterV2$setViewsState$2", "com_ss_android_ugc_aweme_payment_qpresenter_payment_FeedPaymentCardPresenterV2$setViewsState$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS70S0100000_33 aCListenerS70S0100000_33, View view) {
        String simpleName;
        String aid;
        String authorUid;
        String seriesFeedGroupId;
        String seriesFromGroupId;
        HashMap<String, String> playletCenterSourceLogParams;
        String strValueOf;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        aCListenerS70S0100000_33.getClass();
        String trackParamsExtra = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) aCListenerS70S0100000_33.l0;
            seriesVideoPlayDetailPageFragment.getClass();
            String str11 = seriesVideoPlayDetailPageFragment.V0;
            Aweme aweme = seriesVideoPlayDetailPageFragment.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = seriesVideoPlayDetailPageFragment.getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            PlayletVideoParam playletVideoParam = seriesVideoPlayDetailPageFragment.P0;
            if (playletVideoParam != null) {
                seriesFeedGroupId = playletVideoParam.getSeriesFeedGroupId();
            } else {
                seriesFeedGroupId = null;
            }
            PlayletVideoParam playletVideoParam2 = seriesVideoPlayDetailPageFragment.P0;
            if (playletVideoParam2 != null) {
                seriesFromGroupId = playletVideoParam2.getSeriesFromGroupId();
            } else {
                seriesFromGroupId = null;
            }
            seriesVideoPlayDetailPageFragment.q.getPreviousPage();
            PlayletVideoParam playletVideoParam3 = seriesVideoPlayDetailPageFragment.P0;
            if (playletVideoParam3 != null) {
                playletCenterSourceLogParams = playletVideoParam3.getPlayletCenterSourceLogParams();
            } else {
                playletCenterSourceLogParams = null;
            }
            C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
            Map<String, String> mapLJIIJ = c1694610u5g.LJIIJ(seriesVideoPlayDetailPageFragment.getAweme(), null);
            PlayletVideoParam playletVideoParam4 = seriesVideoPlayDetailPageFragment.P0;
            if (playletVideoParam4 != null) {
                trackParamsExtra = playletVideoParam4.getTrackParamsExtra();
            }
            Map<String, String> mapLJII = c1694610u5g.LJII(trackParamsExtra);
            C03O8 c03o8 = new C03O8();
            c03o8.LIZ(new C1692870u2s(seriesVideoPlayDetailPageFragment.getAweme(), "episodeDialogShowEvent"));
            Map<String, String> mapLIZIZ = c03o8.LIZIZ();
            Aweme aweme3 = seriesVideoPlayDetailPageFragment.getAweme();
            String str12 = "";
            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() <= 0) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration());
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1044620dBJ.LIZ("feed_group_id", seriesFeedGroupId, eventMapBuilderNewBuilder);
            C1044620dBJ.LIZ("from_group_id", seriesFromGroupId, eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("enter_from", "playlet");
            if (str11 == null) {
                str = "";
            } else {
                str = str11;
            }
            eventMapBuilderNewBuilder.appendParam("playlet_id", str);
            if (str11 == null) {
                str2 = "";
            } else {
                str2 = str11;
            }
            eventMapBuilderNewBuilder.appendParam("ce_content_id", str2);
            if (aid == null) {
                str3 = "";
            } else {
                str3 = aid;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str3);
            if (authorUid == null) {
                str4 = "";
            } else {
                str4 = authorUid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str4);
            eventMapBuilderNewBuilder.appendParam("interact_video_progress", strValueOf);
            if (playletCenterSourceLogParams != null) {
                str5 = playletCenterSourceLogParams.get("enter_method");
            } else {
                str5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str5);
            if (playletCenterSourceLogParams != null) {
                str6 = playletCenterSourceLogParams.get("previous_page");
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", str6);
            String str13 = "lynx";
            if (C1695110u6U.LIZ()) {
                str7 = "lynx";
            } else {
                str7 = "native";
            }
            eventMapBuilderNewBuilder.appendParam("container", str7);
            if (playletCenterSourceLogParams != null) {
                for (Map.Entry<String, String> entry : playletCenterSourceLogParams.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            eventMapBuilderNewBuilder.appendParam(mapLJIIJ);
            eventMapBuilderNewBuilder.appendParam(mapLJII);
            eventMapBuilderNewBuilder.appendParam(mapLIZIZ);
            C1697090u9g.LJIILJJIL("playlet", "selection_button_click", eventMapBuilderNewBuilder.builder(), aweme3, null);
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
            C1044620dBJ.LIZ("feed_group_id", seriesFeedGroupId, eventMapBuilderNewBuilder2);
            C1044620dBJ.LIZ("from_group_id", seriesFromGroupId, eventMapBuilderNewBuilder2);
            eventMapBuilderNewBuilder2.appendParam("enter_from", "playlet");
            if (str11 == null) {
                str8 = "";
            } else {
                str8 = str11;
            }
            eventMapBuilderNewBuilder2.appendParam("playlet_id", str8);
            if (str11 == null) {
                str11 = "";
            }
            eventMapBuilderNewBuilder2.appendParam("ce_content_id", str11);
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder2.appendParam("group_id", aid);
            if (authorUid != null) {
                str12 = authorUid;
            }
            eventMapBuilderNewBuilder2.appendParam("author_id", str12);
            eventMapBuilderNewBuilder2.appendParam("interact_video_progress", strValueOf);
            if (playletCenterSourceLogParams != null) {
                str9 = playletCenterSourceLogParams.get("enter_method");
            } else {
                str9 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("enter_method", str9);
            if (playletCenterSourceLogParams != null) {
                str10 = playletCenterSourceLogParams.get("previous_page");
            } else {
                str10 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("previous_page", str10);
            if (!C1695110u6U.LIZ()) {
                str13 = "native";
            }
            eventMapBuilderNewBuilder2.appendParam("container", str13);
            if (playletCenterSourceLogParams != null) {
                for (Map.Entry<String, String> entry2 : playletCenterSourceLogParams.entrySet()) {
                    eventMapBuilderNewBuilder2.appendParam(entry2.getKey(), entry2.getValue());
                }
            }
            eventMapBuilderNewBuilder2.appendParam(mapLJIIJ);
            eventMapBuilderNewBuilder2.appendParam(mapLJII);
            eventMapBuilderNewBuilder2.appendParam(mapLIZIZ);
            C1697090u9g.LJIILJJIL("playlet", "playlet_video_button_click", eventMapBuilderNewBuilder2.builder(), aweme3, null);
            ((SeriesVideoPlayDetailPageFragment) aCListenerS70S0100000_33.l0).oW(PocketDialogShowType.BY_HAND);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS70S0100000_33.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.SeriesVideoPlayDetailPageFragment$setBottomViewClickListener$1", "com_ss_android_ugc_aweme_playlet_pocket_SeriesVideoPlayDetailPageFragment$setBottomViewClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x024b A[PHI: r18
      0x024b: PHI (r18v1 java.lang.Long) = (r18v0 java.lang.Long), (r18v6 java.lang.Long), (r18v6 java.lang.Long) binds: [B:146:0x0247, B:62:0x00cb, B:64:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0251 A[PHI: r18 r19
      0x0251: PHI (r18v2 java.lang.Long) = (r18v1 java.lang.Long), (r18v5 java.lang.Long) binds: [B:149:0x024d, B:67:0x00db] A[DONT_GENERATE, DONT_INLINE]
      0x0251: PHI (r19v1 java.lang.Long) = (r19v0 java.lang.Long), (r19v4 java.lang.Long) binds: [B:149:0x024d, B:67:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x025e A[PHI: r13
      0x025e: PHI (r13v1 java.lang.Boolean) = (r13v0 java.lang.Boolean), (r13v3 java.lang.Boolean) binds: [B:155:0x025a, B:52:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d7 A[PHI: r18 r19
      0x00d7: PHI (r18v5 java.lang.Long) = (r18v1 java.lang.Long), (r18v6 java.lang.Long) binds: [B:149:0x024d, B:65:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r19v4 java.lang.Long) = (r19v0 java.lang.Long), (r19v5 java.lang.Long) binds: [B:149:0x024d, B:65:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$18(Y.ACListenerS70S0100000_33 r30, android.view.View r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS70S0100000_33.LIZ$18(Y.ACListenerS70S0100000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS70S0100000_33 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS70S0100000_33.LIZ$2(Y.ACListenerS70S0100000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a8 A[PHI: r2
      0x02a8: PHI (r2v28 java.lang.String) = (r2v4 java.lang.String), (r2v29 java.lang.String) binds: [B:54:0x017e, B:52:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$9(Y.ACListenerS70S0100000_33 r41, android.view.View r42) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS70S0100000_33.LIZ$9(Y.ACListenerS70S0100000_33, android.view.View):void");
    }
}
