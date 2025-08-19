package Y;

import X.AbstractC21633419ej;
import X.AbstractC21647719h2;
import X.AbstractC842700Wuv;
import X.AbstractC850240XGx;
import X.C0WDT;
import X.C0WE3;
import X.C0WG3;
import X.C0WH3;
import X.C0WR5;
import X.C0WYB;
import X.C0WYE;
import X.C0WZ0;
import X.C0X0O;
import X.C0XAI;
import X.C0XB4;
import X.C0XIK;
import X.C0XVK;
import X.C1383550lzy;
import X.C13P4;
import X.C2384121IEl;
import X.C398430Fd0;
import X.C409450Fum;
import X.C409460Fun;
import X.C780202uT;
import X.C832190Wdy;
import X.C842180Wu5;
import X.C842340WuL;
import X.C842350WuM;
import X.C842680Wut;
import X.C842690Wuu;
import X.C842710Wuw;
import X.C842850WvA;
import X.C842870WvC;
import X.C843330Wvw;
import X.C843850Wwm;
import X.C850490XHw;
import X.C850500XHx;
import X.C850510XHy;
import X.C853240XSl;
import X.C858670Xfa;
import X.InterfaceC842860WvB;
import X.InterfaceC843780Wwf;
import X.RunnableC856050XbM;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.MotionEventCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.classroom.hostapi.business.base.IBaseHostAccount;
import com.bytedance.classroom.hostapi.dependency.user.UserProfile;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.empty.ESTrackCenter;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.BottomBarPresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.PhysicalParametersControlPresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.PhysicalParametersType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.TrackType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.child.CleanSeekbarUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.child.OperationUIModules;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.vm.EPSeekbarTrackEvent;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AccountUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.view.panel.CaseInfoPanelDialog;
import com.bytedance.oscar.common.view.panel.RecordStatusEnum;
import com.bytedance.timon.permission_keeper.fragment.PermissionManagerListFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuRefreshAbility;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskV2AB;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListLandscapePanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListPortraitPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSSmartModeSwitchModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuStaticCompat;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuSurfaceViewCompat;
import com.ss.android.ugc.aweme.feed.danmaku.utils.CommercializeTrack;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanPlayWidget;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.ISwitchEpisodeChildPanel;
import com.ss.android.ugc.aweme.ml.video.panel.ISwitchEpisodeParentPanel;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.AlbumCollectPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelListMetaPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelPagerPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PayBtnPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.segment.PanelSegmentPresenter;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.search.ai.entrance.sidebar.SearchAiSideBarComponent;
import com.ss.android.ugc.aweme.search.entrance.sidebar.model.SearchAiSideBarModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarOuterEntryDotManager;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimManager;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.LanguageInfoStruct;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class AObserverS250S0100000_20 implements Observer {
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
        }
    }

    public static final void onChanged$4(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((CaseInfoPanelDialog) aObserverS250S0100000_20.l0).setStatus();
    }

    public AObserverS250S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$28(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((Number) obj).longValue();
        ((PanelListMetaPresenter) aObserverS250S0100000_20.l0).LLJL();
    }

    public static final void onChanged$35(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((Number) obj).longValue();
        ((AbstractC850240XGx) aObserverS250S0100000_20.l0).retry();
    }

    public static final void onChanged$41(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((Number) obj).intValue();
        ((SideBarEntryAnimManager) aObserverS250S0100000_20.l0).LIZ();
    }

    public static final void onChanged$13(AObserverS250S0100000_20 aObserverS250S0100000_20, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Dialog dialog = ((DanmakuListLandscapePanel) aObserverS250S0100000_20.l0).getDialog();
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public static final void onChanged$15(AObserverS250S0100000_20 aObserverS250S0100000_20, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Dialog dialog = ((DanmakuListPortraitPanel) aObserverS250S0100000_20.l0).getDialog();
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public static final void onChanged$17(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObserverS250S0100000_20.l0, R.id.fnx)).requestChildFocus(it, it);
    }

    public static final void onChanged$20(AObserverS250S0100000_20 aObserverS250S0100000_20, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DanPlayWidget danPlayWidget = ((DanmakuModule.Presenter) aObserverS250S0100000_20.l0).e;
        if (danPlayWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("danPlayWidget");
            danPlayWidget = null;
        }
        danPlayWidget.LIZIZ();
    }

    public static final void onChanged$22(AObserverS250S0100000_20 aObserverS250S0100000_20, Object it) {
        ISimPlayer iSimPlayerLLIIJLIL;
        Intrinsics.checkNotNullParameter(it, "it");
        DanmakuModule.Presenter presenter = (DanmakuModule.Presenter) aObserverS250S0100000_20.l0;
        C0XAI c0xai = presenter.q;
        if (c0xai != null) {
            iSimPlayerLLIIJLIL = c0xai.LLIIJLIL();
        } else {
            iSimPlayerLLIIJLIL = null;
        }
        presenter.h = presenter.V(iSimPlayerLLIIJLIL);
    }

    public static final void onChanged$26(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((Number) obj).intValue();
        Dialog dialog = ((MPFHomePageControllerComponent) aObserverS250S0100000_20.l0).f;
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public static final void onChanged$27(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        C850510XHy it = (C850510XHy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LJ;
        if (aweme != null) {
            ((AlbumCollectPresenter) aObserverS250S0100000_20.l0).h = aweme;
        }
    }

    public static final void onChanged$31(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        C850510XHy it = (C850510XHy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LJ;
        if (aweme != null) {
            ((PayBtnPresenter) aObserverS250S0100000_20.l0).d = aweme;
        }
    }

    public static final void onChanged$40(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        if (((Number) obj).intValue() == 1) {
            ((SideBarEntryAnimManager) aObserverS250S0100000_20.l0).LIZ();
        }
    }

    public static final void onChanged$7(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((DanmakuConfig) aObserverS250S0100000_20.l0).LJFF.setValue(new C409460Fun(((Boolean) obj).booleanValue(), null));
    }

    public static final void onChanged$8(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((DanmakuConfig) aObserverS250S0100000_20.l0).LJFF.setValue(new C409460Fun(((Boolean) obj).booleanValue(), C0WZ0.LIZ.getValue()));
    }

    public static final void onChanged$18(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DuxSwitch duxSwitch = (DuxSwitch) ((DQSSmartModeSwitchModule) aObserverS250S0100000_20.l0).LJIJJLI().find(R.id.fn8).viewNullable();
        if (duxSwitch != null) {
            duxSwitch.setCheckedWithoutFeedback(zBooleanValue);
        }
    }

    public static final void onChanged$23(AObserverS250S0100000_20 aObserverS250S0100000_20, Object it) {
        String aid;
        DanmakuSource danmakuSource;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(it, "it");
        DanmakuSource danmakuSource2 = ((DanmakuModule.Presenter) aObserverS250S0100000_20.l0).r;
        if (danmakuSource2 != null && (aweme = danmakuSource2.b) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, DanmakuRefreshAbility.d) && (danmakuSource = ((DanmakuModule.Presenter) aObserverS250S0100000_20.l0).r) != null) {
            Regex regex = DanmakuSource.s;
            danmakuSource.LIZIZ(true);
        }
    }

    public static final void onChanged$29(AObserverS250S0100000_20 aObserverS250S0100000_20, Object it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        MetaInfo2 value = ((PanelListMetaPresenter) aObserverS250S0100000_20.l0).LLJJL().d.getValue();
        if (value != null) {
            C2384121IEl albumInfo = value.getAlbumInfo();
            if (albumInfo != null) {
                str = albumInfo.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(it, str)) {
                ((C850500XHx) ((PanelListMetaPresenter) aObserverS250S0100000_20.l0).b.getValue()).j.postValue(value);
            }
        }
    }

    public static final void onChanged$33(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final BaseEzListPresenter baseEzListPresenter = (BaseEzListPresenter) aObserverS250S0100000_20.l0;
        final RecyclerView recyclerView = baseEzListPresenter.b;
        if (recyclerView != null) {
            if (baseEzListPresenter.LLLFF()) {
                baseEzListPresenter.d.postDelayed(new Runnable() { // from class: X.0XHa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseEzListPresenter baseEzListPresenter2 = baseEzListPresenter;
                        RecyclerView recyclerView2 = recyclerView;
                        boolean z = zBooleanValue;
                        baseEzListPresenter2.LLJZIJLIL(recyclerView2);
                        if (z) {
                            baseEzListPresenter2.LLJLLL();
                        }
                    }
                }, 100L);
                return;
            }
            baseEzListPresenter.LLJZIJLIL(recyclerView);
            if (!zBooleanValue) {
                return;
            }
            baseEzListPresenter.LLJLLL();
        }
    }

    public static final void onChanged$34(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            final BaseEzListPresenter baseEzListPresenter = (BaseEzListPresenter) aObserverS250S0100000_20.l0;
            if (baseEzListPresenter.b != null) {
                if (baseEzListPresenter.LLLFF()) {
                    baseEzListPresenter.d.postDelayed(new Runnable() { // from class: X.0XHb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            baseEzListPresenter.LLJLLL();
                        }
                    }, 100L);
                } else {
                    baseEzListPresenter.LLJLLL();
                }
            }
        }
    }

    public static final void onChanged$36(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((Boolean) obj).booleanValue();
        String str = ((C850500XHx) ((PanelSegmentPresenter) aObserverS250S0100000_20.l0).b.getValue()).a;
        if (str != null) {
            PanelSegmentPresenter panelSegmentPresenter = (PanelSegmentPresenter) aObserverS250S0100000_20.l0;
            panelSegmentPresenter.g = C0XIK.LIZ(panelSegmentPresenter.getQContext().activity()).sv(str);
        }
        ((PanelSegmentPresenter) aObserverS250S0100000_20.l0).LLJL();
    }

    public static final void onChanged$37(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        C0WE3 data = (C0WE3) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        SearchAiSideBarModel searchAiSideBarModel = (SearchAiSideBarModel) ((SearchAiSideBarComponent) aObserverS250S0100000_20.l0).v.getValue();
        if (searchAiSideBarModel != null) {
            SearchAiSideBarComponent searchAiSideBarComponent = (SearchAiSideBarComponent) aObserverS250S0100000_20.l0;
            C853240XSl.LIZ(searchAiSideBarComponent.p, searchAiSideBarComponent.r, data.LIZ, searchAiSideBarModel);
            searchAiSideBarComponent.LJJJJLI(data.LIZIZ, data.LIZJ);
        }
    }

    public static final void onChanged$38(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        FragmentActivity fragmentActivityActivity = ((C858670Xfa) aObserverS250S0100000_20.l0).getQContext().activity();
        if (iIntValue == 0) {
            StatusBarUtil.LJ(fragmentActivityActivity, !TiktokSkinHelper.isNightMode());
        } else {
            StatusBarUtil.LJ(fragmentActivityActivity, TiktokSkinHelper.isNightMode());
        }
    }

    public static final void onChanged$39(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) ((ProfileSideBarOuterEntryDotManager) aObserverS250S0100000_20.l0).LIZLLL.getValue();
        if (abstractC21633419ej != null && iIntValue == abstractC21633419ej.kl1("page_setting")) {
            ((ProfileSideBarOuterEntryDotManager) aObserverS250S0100000_20.l0).getClass();
            C0XVK c0xvk = ((ProfileSideBarOuterEntryDotManager) aObserverS250S0100000_20.l0).LIZJ;
            if (c0xvk != null) {
                c0xvk.E1(false);
            }
        }
    }

    public static final void onChanged$6(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        ((C0WH3) ((PermissionManagerListFragment) aObserverS250S0100000_20.l0).e.getValue()).d.clear();
        ((C0WH3) ((PermissionManagerListFragment) aObserverS250S0100000_20.l0).e.getValue()).d.addAll((List) obj);
        C0WDT c0wdt = ((PermissionManagerListFragment) aObserverS250S0100000_20.l0).d;
        if (c0wdt != null) {
            c0wdt.notifyDataSetChanged();
        }
    }

    public static final void onChanged$9(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        C409450Fum it = (C409450Fum) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DanmakuConfig danmakuConfig = (DanmakuConfig) aObserverS250S0100000_20.l0;
        danmakuConfig.LJFF.setValue(new C409460Fun(Intrinsics.areEqual(danmakuConfig.LJII().getValue(), Boolean.TRUE), it));
    }

    public static final void onChanged$0(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        C842350WuM it = (C842350WuM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == EPSeekbarTrackEvent.START_TOUCH) {
            ((BottomBarPresenter) aObserverS250S0100000_20.l0).n0().ql1(false);
            if (it.LIZIZ) {
                View view = (View) ((BottomBarPresenter) aObserverS250S0100000_20.l0).o.getValue();
                Intrinsics.checkNotNullExpressionValue(view, "access$getSeekDraggingMaskBg(...)");
                ViewExtensionsKt.LJIIIIZZ(view);
                View view2 = (View) ((BottomBarPresenter) aObserverS250S0100000_20.l0).p.getValue();
                Intrinsics.checkNotNullExpressionValue(view2, "access$getBottomCtrlMaskBg(...)");
                ViewExtensionsKt.makeGone(view2);
                return;
            }
            return;
        }
        ((BottomBarPresenter) aObserverS250S0100000_20.l0).n0().ql1(true);
        View view3 = (View) ((BottomBarPresenter) aObserverS250S0100000_20.l0).o.getValue();
        Intrinsics.checkNotNullExpressionValue(view3, "access$getSeekDraggingMaskBg(...)");
        ViewExtensionsKt.makeGone(view3);
        View view4 = (View) ((BottomBarPresenter) aObserverS250S0100000_20.l0).p.getValue();
        Intrinsics.checkNotNullExpressionValue(view4, "access$getBottomCtrlMaskBg(...)");
        ViewExtensionsKt.LJIIIIZZ(view4);
    }

    public static final void onChanged$1(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        final Course course = (Course) obj;
        if (course != null) {
            Boolean enableAntiTheaterRip = course.getEnableAntiTheaterRip();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(enableAntiTheaterRip, bool)) {
                ((C0WYB) aObserverS250S0100000_20.l0).getClass();
                IBaseHostStorage iBaseHostStorage = (IBaseHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
                if (iBaseHostStorage == null || !iBaseHostStorage.getBoolean("classroom", "classroom_ban_screen_record_tool", false)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(QPresenterKt.getActivity((C0WYB) aObserverS250S0100000_20.l0).getWindow(), 8192);
                }
            }
            if (Intrinsics.areEqual(course.getEnableWatermark(), bool)) {
                ViewExtensionsKt.LJIIIIZZ(((C0WYB) aObserverS250S0100000_20.l0).getView());
                Handler handlerF0 = ((C0WYB) aObserverS250S0100000_20.l0).f0();
                if (handlerF0 != null) {
                    final C0WYB c0wyb = (C0WYB) aObserverS250S0100000_20.l0;
                    handlerF0.postDelayed(new Runnable() { // from class: X.0WYA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            UserProfile userProfileUser;
                            String bindPhone;
                            View view = getView();
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.classroom.course.video.copyright.view.CopyRightCoverView");
                            C0WRZ c0wrz = (C0WRZ) view;
                            C0WYB c0wyb2 = c0wyb;
                            String watermark = course.getWatermark();
                            String str = "";
                            if (watermark == null) {
                                watermark = "";
                            }
                            c0wyb2.getClass();
                            IBaseHostAccount iBaseHostAccount = (IBaseHostAccount) AccountUtils.LIZ.getValue();
                            if (iBaseHostAccount != null && (userProfileUser = iBaseHostAccount.user()) != null && (bindPhone = userProfileUser.getBindPhone()) != null) {
                                str = bindPhone;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append(' ');
                            sb.append(watermark);
                            String watermarkStr = StringBuilderCache.release(sb);
                            c0wrz.getClass();
                            Intrinsics.checkNotNullParameter(watermarkStr, "watermarkStr");
                            c0wrz.a.setText(watermarkStr);
                            c0wrz.b.setText(watermarkStr);
                            c0wrz.c = c0wrz.a.getPaint().measureText(watermarkStr);
                            c0wrz.d = c0wrz.a.getPaint().getFontSpacing();
                            c0wrz.LIZIZ(c0wrz.getMeasuredWidth(), c0wrz.getMeasuredHeight());
                            c0wrz.LIZ();
                        }
                    }, 1000L);
                }
            }
        }
    }

    public static final void onChanged$14(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        int i;
        DanmakuStruct it = (DanmakuStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0WYE c0wye = new C0WYE();
        DanmakuListLandscapePanel danmakuListLandscapePanel = (DanmakuListLandscapePanel) aObserverS250S0100000_20.l0;
        c0wye.LIZIZ = danmakuListLandscapePanel.getEnterFrom();
        c0wye.LIZJ = "list";
        c0wye.LJFF = it.getShowDigg();
        c0wye.LIZ = danmakuListLandscapePanel.getVm().i;
        c0wye.LIZLLL = it.getDanmaKuId();
        c0wye.LJ = it.getUserId();
        c0wye.LJI = it.getText();
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            i = 3;
        } else {
            i = 2;
        }
        c0wye.LJII = Integer.valueOf(i);
        c0wye.LJIIIZ = it.isAd();
        CommercializeTrack.DanmakuPosition danmakuPosition = CommercializeTrack.DanmakuPosition.LIST;
        Intrinsics.checkNotNullParameter(danmakuPosition, "<set-?>");
        c0wye.LJIIJ = danmakuPosition;
        C832190Wdy c832190Wdy = C832190Wdy.LIZ;
        C832190Wdy.LIZ(((DanmakuListLandscapePanel) aObserverS250S0100000_20.l0).getActivity(), c0wye, null);
        Dialog dialog = ((DanmakuListLandscapePanel) aObserverS250S0100000_20.l0).getDialog();
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public static final void onChanged$16(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        DanmakuStruct it = (DanmakuStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0WYE c0wye = new C0WYE();
        DanmakuListPortraitPanel danmakuListPortraitPanel = (DanmakuListPortraitPanel) aObserverS250S0100000_20.l0;
        c0wye.LIZIZ = "";
        c0wye.LIZ = danmakuListPortraitPanel.getVm().i;
        c0wye.LIZJ = "list";
        c0wye.LJFF = it.getShowDigg();
        c0wye.LIZLLL = it.getDanmaKuId();
        c0wye.LJ = it.getUserId();
        c0wye.LJI = it.getText();
        c0wye.LJII = (Integer) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS318S0000000_20.get$arr$(314), AFLambdaS318S0000000_20.get$arr$(315));
        c0wye.LJIIIIZZ = danmakuListPortraitPanel.getMAccountType();
        c0wye.LJIIIZ = it.isAd();
        CommercializeTrack.DanmakuPosition danmakuPosition = CommercializeTrack.DanmakuPosition.LIST;
        Intrinsics.checkNotNullParameter(danmakuPosition, "<set-?>");
        c0wye.LJIIJ = danmakuPosition;
        C832190Wdy c832190Wdy = C832190Wdy.LIZ;
        C832190Wdy.LIZ(((DanmakuListPortraitPanel) aObserverS250S0100000_20.l0).getActivity(), c0wye, null);
    }

    public static final void onChanged$19(AObserverS250S0100000_20 aObserverS250S0100000_20, Object it) {
        String aid;
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ;
        C0XB4 c0xb4;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(it, "it");
        DanmakuModule.Presenter presenter = (DanmakuModule.Presenter) aObserverS250S0100000_20.l0;
        DanmakuConfig danmakuConfig = presenter.f;
        C0XAI c0xai = presenter.q;
        DanPlayWidget danPlayWidget = null;
        if (c0xai != null && (aweme = c0xai.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zLJFF = danmakuConfig.LJFF(aid);
        DanPlayWidget danPlayWidget2 = ((DanmakuModule.Presenter) aObserverS250S0100000_20.l0).e;
        if (danPlayWidget2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("danPlayWidget");
        } else {
            danPlayWidget = danPlayWidget2;
        }
        danPlayWidget.LJ(zLJFF);
        DanmakuSurfaceViewCompat danmakuSurfaceViewCompat = ((DanmakuModule.Presenter) aObserverS250S0100000_20.l0).v;
        if (danmakuSurfaceViewCompat != null && (danmakuSurfaceViewRenderAdapterLIZ = danmakuSurfaceViewCompat.LIZ()) != null && (c0xb4 = danmakuSurfaceViewRenderAdapterLIZ.u) != null) {
            c0xb4.LJ = zLJFF;
            c0xb4.LIZ();
        }
        ESTrackCenter.INSTANCE.onDanmakuSwitch(zLJFF);
    }

    public static final void onChanged$42(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        C780202uT it = (C780202uT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            final C843330Wvw c843330Wvw = (C843330Wvw) aObserverS250S0100000_20.l0;
            c843330Wvw.v0();
            View view = c843330Wvw.n;
            if (view != null) {
                ObjectAnimator objectAnimator = c843330Wvw.p;
                if (objectAnimator != null && objectAnimator.isRunning()) {
                    ObjectAnimator objectAnimator2 = c843330Wvw.p;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                    }
                    c843330Wvw.p = null;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.setInterpolator(new C1383550lzy());
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Wvy
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LottieAnimationView lottieAnimationView = c843330Wvw.f2409m;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.playAnimation();
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LottieAnimationView lottieAnimationView = c843330Wvw.f2409m;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.playAnimation();
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        View view2 = c843330Wvw.n;
                        if (view2 != null) {
                            ViewExtensionsKt.LJIIIIZZ(view2);
                        }
                    }
                });
                objectAnimatorOfFloat.start();
                c843330Wvw.p = objectAnimatorOfFloat;
                return;
            }
            return;
        }
        ((C843330Wvw) aObserverS250S0100000_20.l0).hide();
    }

    public static final void onChanged$5(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        RecordStatusEnum recordStatusEnum = (RecordStatusEnum) obj;
        if (recordStatusEnum == null) {
            View view = (View) aObserverS250S0100000_20.l0;
            Intrinsics.checkExpressionValueIsNotNull(view, "view");
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f06169e);
        } else {
            int i = C0WG3.LIZ[recordStatusEnum.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        View view2 = (View) aObserverS250S0100000_20.l0;
                        Intrinsics.checkExpressionValueIsNotNull(view2, "view");
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view2.getResources(), R.color.__res_0x7f0616a0);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    View view3 = (View) aObserverS250S0100000_20.l0;
                    Intrinsics.checkExpressionValueIsNotNull(view3, "view");
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view3.getResources(), R.color.__res_0x7f06169e);
                }
            } else {
                View view4 = (View) aObserverS250S0100000_20.l0;
                Intrinsics.checkExpressionValueIsNotNull(view4, "view");
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view4.getResources(), R.color.__res_0x7f0616a0);
            }
        }
        View view5 = (View) aObserverS250S0100000_20.l0;
        Intrinsics.checkExpressionValueIsNotNull(view5, "view");
        Drawable background = view5.getBackground();
        if (!(background instanceof GradientDrawable)) {
            background = null;
        }
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$12(Y.AObserverS250S0100000_20 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r7 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r7
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = r7.getUserId()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.feed.danmaku.model.DeleteDanmakuUserType r0 = com.ss.android.ugc.aweme.feed.danmaku.model.DeleteDanmakuUserType.DanmakuAuthor
        L1b:
            int r3 = r0.getValue()
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel r0 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZIZ()
            r1 = 0
            if (r0 == 0) goto La4
            java.lang.String r0 = r0.getAuthorUid()
            if (r0 == 0) goto La4
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel r0 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZIZ()
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.getAuthorUid()
        L3e:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La4
            r2 = 1
        L4d:
            java.lang.Object r5 = r6.l0
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel r5 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel) r5
            X.0Fd0 r0 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi r1 = X.C398430Fd0.LIZ()
            java.lang.String r0 = r7.getDanmaKuId()
            if (r0 != 0) goto L62
            java.lang.String r0 = ""
        L62:
            io.reactivex.Single r1 = r1.deleteDanmakuV2(r0, r3)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Single r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Single r4 = r1.observeOn(r0)
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel$onViewCreated$6$1 r1 = new com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel$onViewCreated$6$1
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel r0 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel) r0
            r1.<init>()
            Y.AConsumerS107S0100000_20 r3 = new Y.AConsumerS107S0100000_20
            r0 = 22
            r3.<init>(r1, r0)
            r0 = 102(0x66, float:1.43E-43)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r2 = kotlin.jvm.internal.AFLambdaS378S0000000_20.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r2 = (kotlin.jvm.internal.AFLambdaS378S0000000_20) r2
            Y.AConsumerS107S0100000_20 r1 = new Y.AConsumerS107S0100000_20
            r0 = 22
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            java.lang.String r0 = "subscribe(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.disposables.CompositeDisposable r0 = r5.j
            r0.add(r1)
            return
        La4:
            r2 = 0
            goto L4d
        La6:
            com.ss.android.ugc.aweme.feed.danmaku.model.DeleteDanmakuUserType r0 = com.ss.android.ugc.aweme.feed.danmaku.model.DeleteDanmakuUserType.VideoAuthor
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS250S0100000_20.onChanged$12(Y.AObserverS250S0100000_20, java.lang.Object):void");
    }

    public static final void onChanged$24(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        IDanmakuALog infoALog;
        Aweme aweme;
        DanmakuControlStruct danmakuControlStruct;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DanmakuModule.Presenter presenter = (DanmakuModule.Presenter) aObserverS250S0100000_20.l0;
        if (presenter.n != null) {
            DanmakuSource danmakuSource = presenter.r;
            C0XAI c0xai = presenter.q;
            if (c0xai != null) {
                aweme = c0xai.getAweme();
            } else {
                aweme = null;
            }
            if ((!DanmakuMaskV2AB.LIZ() || !C13P4.LIZ(aweme)) && ((aweme == null || (danmakuControlStruct = aweme.danmakuControl) == null || danmakuControlStruct.smartModeDecision != 0) && danmakuSource != null)) {
                danmakuSource.LIZIZ(false);
            }
        }
        DanmakuPlaybackAdapter danmakuPlaybackAdapter = ((DanmakuModule.Presenter) aObserverS250S0100000_20.l0).y;
        if (danmakuPlaybackAdapter != null && DanmakuMaskV2AB.LIZ()) {
            danmakuPlaybackAdapter.LJIILL.setValue(Boolean.valueOf(zBooleanValue));
        }
        DanmakuMaskCompat danmakuMaskCompat = ((DanmakuModule.Presenter) aObserverS250S0100000_20.l0).x;
        if (danmakuMaskCompat != null && DanmakuMaskV2AB.LIZ()) {
            danmakuMaskCompat.LJII.setValue(Boolean.valueOf(zBooleanValue));
        }
        DanmakuModule.Presenter presenter2 = (DanmakuModule.Presenter) aObserverS250S0100000_20.l0;
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("smart switch change ");
            sb.append(zBooleanValue);
            sb.append(' ');
            sb.append(presenter2.y);
            sb.append(", ");
            sb.append(presenter2.x);
            IDanmakuALog.DefaultImpls.log$default(infoALog, "lhx", StringBuilderCache.release(sb), null, 4, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final void onChanged$25(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        String strRQ;
        String pagerNameByIndex = ((AbstractC21647719h2) aObserverS250S0100000_20.l0).getPagerNameByIndex(((Number) obj).intValue());
        DialogMonitorOccasionManager.LIZ.getClass();
        switch (pagerNameByIndex.hashCode()) {
            case -1814357856:
                if (!pagerNameByIndex.equals("page_setting")) {
                    return;
                }
                break;
            case -1627700005:
                if (!pagerNameByIndex.equals("page_side_bar")) {
                    return;
                }
                break;
            case 185242617:
                if (!pagerNameByIndex.equals("page_profile")) {
                    return;
                }
                break;
            case 883457358:
                if (!pagerNameByIndex.equals("page_feed")) {
                    return;
                }
                break;
            default:
                return;
        }
        if (Intrinsics.areEqual(DialogMonitorOccasionManager.LJFF, pagerNameByIndex)) {
            return;
        }
        DialogMonitorOccasionManager.LJFF = pagerNameByIndex;
        switch (pagerNameByIndex.hashCode()) {
            case -1814357856:
                if (!pagerNameByIndex.equals("page_setting")) {
                    return;
                }
                break;
            case -1627700005:
                if (!pagerNameByIndex.equals("page_side_bar")) {
                    return;
                }
                break;
            case 185242617:
                if (!pagerNameByIndex.equals("page_profile")) {
                    return;
                }
                DialogMonitorOccasionManager.LIZLLL("others_homepage");
                return;
            case 883457358:
                if (!pagerNameByIndex.equals("page_feed")) {
                    return;
                }
                ThreadUtils.runOnUiThread(new RunnableC856050XbM(true));
                return;
            default:
                return;
        }
        String str = DialogMonitorOccasionManager.LJ;
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_sidebar");
            DialogMonitorOccasionManager.LIZLLL(StringBuilderCache.release(sb));
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
            strRQ = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRQ);
        sb2.append("_sidebar");
        DialogMonitorOccasionManager.LIZLLL(StringBuilderCache.release(sb2));
    }

    public static final void onChanged$3(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        C842350WuM event = (C842350WuM) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((C842340WuL) aObserverS250S0100000_20.l0).n0().ll1();
        if (event.LIZIZ) {
            EPSeekbarTrackEvent ePSeekbarTrackEvent = event.LIZ;
            if (ePSeekbarTrackEvent == EPSeekbarTrackEvent.START_TOUCH) {
                if (!((C842340WuL) aObserverS250S0100000_20.l0).n0().hl1().LIZIZ) {
                    C842340WuL c842340WuL = (C842340WuL) aObserverS250S0100000_20.l0;
                    c842340WuL.r = true;
                    c842340WuL.getQContext().getUiManager().setVisibility(OperationUIModules.class, 0);
                }
                if (C842180Wu5.LJI((C842340WuL) aObserverS250S0100000_20.l0)) {
                    Iterator it = ((ArrayList) ((C842340WuL) aObserverS250S0100000_20.l0).n).iterator();
                    while (it.hasNext()) {
                        ViewExtensionsKt.LJII((View) it.next());
                    }
                    return;
                } else {
                    Iterator it2 = ((ArrayList) ((C842340WuL) aObserverS250S0100000_20.l0).o).iterator();
                    while (it2.hasNext()) {
                        ViewExtensionsKt.LJII((View) it2.next());
                    }
                    return;
                }
            }
            if (ePSeekbarTrackEvent == EPSeekbarTrackEvent.END_TOUCH) {
                C842340WuL c842340WuL2 = (C842340WuL) aObserverS250S0100000_20.l0;
                if (c842340WuL2.r) {
                    if (C842180Wu5.LJI(c842340WuL2)) {
                        ((C842340WuL) aObserverS250S0100000_20.l0).getQContext().getUiManager().setVisibility(CleanSeekbarUIModule.class, 0);
                    } else {
                        ((C842340WuL) aObserverS250S0100000_20.l0).getQContext().getUiManager().setVisibility(OperationUIModules.class, 8);
                    }
                    ((C842340WuL) aObserverS250S0100000_20.l0).r = false;
                }
                C842340WuL c842340WuL3 = (C842340WuL) aObserverS250S0100000_20.l0;
                c842340WuL3.p.LIZ(new ALambdaS851S0100000_20(c842340WuL3, 115));
            }
        }
    }

    public static final void onChanged$30(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) throws Resources.NotFoundException {
        C2384121IEl albumInfo;
        List<LanguageInfoStruct> list;
        String str;
        Bundle arguments;
        EpisodePanelEnterParams episodePanelEnterParams;
        ((Boolean) obj).booleanValue();
        MetaInfo2 value = ((C850500XHx) ((PanelPagerPresenter) aObserverS250S0100000_20.l0).e.getValue()).e.getValue();
        if (value != null && (albumInfo = value.getAlbumInfo()) != null && (list = albumInfo.LJIILL) != null) {
            PanelPagerPresenter panelPagerPresenter = (PanelPagerPresenter) aObserverS250S0100000_20.l0;
            Iterator<LanguageInfoStruct> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    String str2 = it.next().albumId;
                    Intrinsics.checkNotNullParameter(panelPagerPresenter, "<this>");
                    Fragment fragment = panelPagerPresenter.getFragment();
                    if (fragment instanceof ISwitchEpisodeChildPanel) {
                        Fragment parentFragment = panelPagerPresenter.getFragment().getParentFragment();
                        if (parentFragment instanceof ISwitchEpisodeParentPanel) {
                            fragment = (ISwitchEpisodeParentPanel) parentFragment;
                        } else {
                            fragment = null;
                        }
                    }
                    if ((fragment instanceof ISwitchEpisodeParentPanel) && C850490XHw.LJ(fragment) && (arguments = fragment.getArguments()) != null && (episodePanelEnterParams = (EpisodePanelEnterParams) arguments.getParcelable("enter_params")) != null) {
                        str = episodePanelEnterParams.b;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str2, str)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() > -1) {
                PanelPagerPresenter panelPagerPresenter2 = (PanelPagerPresenter) aObserverS250S0100000_20.l0;
                int iIntValue = numValueOf.intValue();
                ViewPager viewPager = panelPagerPresenter2.b;
                if (viewPager != null) {
                    viewPager.setCurrentItem(iIntValue);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$32(Y.AObserverS250S0100000_20 r5, java.lang.Object r6) {
        /*
            X.0XHy r6 = (X.C850510XHy) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r6.LJ
            java.lang.String r2 = r6.LIZLLL
            int r1 = r2.hashCode()
            r0 = -905838985(0xffffffffca01fe77, float:-2129821.8)
            if (r1 == r0) goto L64
            r0 = 113759(0x1bc5f, float:1.5941E-40)
            if (r1 == r0) goto L54
            r0 = 97692013(0x5d2a96d, float:1.9810542E-35)
            if (r1 != r0) goto L26
            java.lang.String r0 = "frame"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6d
        L26:
            java.lang.String r4 = r6.LIZLLL
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter r0 = (com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter) r0
            java.util.Map r0 = X.C850490XHw.LJII(r0)
            r2.putAll(r0)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_select_btn"
            r2.put(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r6.LJ
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r0.<init>()
            r0.appendParam(r2)
            java.util.Map r2 = r0.builder()
            java.lang.String r1 = "selection_video_click"
            r0 = 0
            X.C1697090u9g.LJIILJJIL(r4, r1, r2, r3, r0)
            return
        L54:
            java.lang.String r0 = "seq"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L26
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter r0 = (com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter) r0
            r0.LLJL(r6)
            goto L26
        L64:
            java.lang.String r0 = "series"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6d
            goto L26
        L6d:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter r0 = (com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter) r0
            X.0XHx r0 = r0.LLJJL()
            r0.b = r3
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter r0 = (com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter) r0
            X.0XHx r0 = r0.LLJJL()
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r0.g
            java.lang.String r0 = "click_selection"
            r1.postValue(r0)
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS250S0100000_20.onChanged$32(Y.AObserverS250S0100000_20, java.lang.Object):void");
    }

    public static final void onChanged$11(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        int i;
        boolean z;
        VideoHighLightIds videoHighLightIdsLIZ;
        Context applicationContext;
        DanmakuStruct struct = (DanmakuStruct) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (struct.getDislikeType() == 1) {
            i = 0;
        } else {
            i = 1;
        }
        DanmakuListDelegatePanel danmakuListDelegatePanel = (DanmakuListDelegatePanel) aObserverS250S0100000_20.l0;
        String danmaKuId = struct.getDanmaKuId();
        if (danmaKuId != null) {
            String authorUid = null;
            ((DanmakuListDelegatePanel) aObserverS250S0100000_20.l0).LIZLLL().getData().LIZLLL(danmakuListDelegatePanel.LIZ(danmaKuId), struct.copy(struct.danmaKuId, struct.aid, struct.userId, struct.offsetTime, struct.text, struct.status, 0, i, struct.diggCount, struct.showDigg, struct.score, struct.danmakuTypeBits, struct.extra, struct.hasEmoji, struct.danmakuLogos, struct.isAd));
            if (i == 1) {
                Context context = ((DanmakuListDelegatePanel) aObserverS250S0100000_20.l0).a.getContext();
                if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, "该弹幕已在视频上隐藏", null, null, 0, true, null, false, 220, null);
                }
                if (struct.isAd()) {
                    CommercializeTrack.LIZLLL(((DanmakuListDelegatePanel) aObserverS250S0100000_20.l0).LIZIZ(), struct.getDanmaKuId(), CommercializeTrack.DanmakuPosition.LIST);
                }
            }
            String aid = struct.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            Aweme awemeLIZIZ = ((DanmakuListDelegatePanel) aObserverS250S0100000_20.l0).LIZIZ();
            String aid2 = null;
            if (awemeLIZIZ != null && (videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(awemeLIZIZ)) != null) {
                aid = videoHighLightIdsLIZ.getParentAid();
            }
            DanmakuListDelegatePanel danmakuListDelegatePanel2 = (DanmakuListDelegatePanel) aObserverS250S0100000_20.l0;
            DanmakuApi.LIZ.getClass();
            DanmakuApi danmakuApiLIZ = C398430Fd0.LIZ();
            String danmaKuId2 = struct.getDanmaKuId();
            if (danmaKuId2 != null) {
                str = danmaKuId2;
            }
            Disposable disposableSubscribe = danmakuApiLIZ.dislikeDanmaku(aid, str, i).subscribeOn(Schedulers.io()).observeOn(Schedulers.computation()).subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(100), 22), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(101), 22));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            danmakuListDelegatePanel2.j.add(disposableSubscribe);
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            Aweme awemeLIZIZ2 = ((DanmakuListDelegatePanel) aObserverS250S0100000_20.l0).LIZIZ();
            if (awemeLIZIZ2 != null) {
                authorUid = awemeLIZIZ2.getAuthorUid();
            }
            String str2 = ((DanmakuListDelegatePanel) aObserverS250S0100000_20.l0).LIZLLL().j;
            Aweme awemeLIZIZ3 = ((DanmakuListDelegatePanel) aObserverS250S0100000_20.l0).LIZIZ();
            if (awemeLIZIZ3 != null) {
                aid2 = awemeLIZIZ3.getAid();
            }
            TrackUtils.LIZIZ(authorUid, z, ((DanmakuListDelegatePanel) aObserverS250S0100000_20.l0).b, str2, aid2, struct.getDanmaKuId(), struct.getUserId(), "danmaku_list");
        }
    }

    public static final void onChanged$2(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        float fV0;
        WindowManager.LayoutParams attributes;
        long currentPlayPosition;
        boolean z4;
        String str;
        String str2;
        AbstractC842700Wuv event = (AbstractC842700Wuv) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z5 = event instanceof C842690Wuu;
        Float fValueOf = Float.valueOf(-1.0f);
        if (z5) {
            PhysicalParametersControlPresenter physicalParametersControlPresenter = (PhysicalParametersControlPresenter) aObserverS250S0100000_20.l0;
            C842690Wuu c842690Wuu = (C842690Wuu) event;
            TrackType trackType = c842690Wuu.LIZ;
            physicalParametersControlPresenter.getClass();
            if (C842180Wu5.LIZJ(physicalParametersControlPresenter)) {
                if (trackType == TrackType.VOLUME) {
                    physicalParametersControlPresenter.E0(true);
                } else if (trackType == TrackType.BRIGHTNESS) {
                    physicalParametersControlPresenter.E0(false);
                } else {
                    physicalParametersControlPresenter.z = false;
                    physicalParametersControlPresenter.A = new Pair<>(null, fValueOf);
                }
            }
            int i = C842680Wut.LIZ[c842690Wuu.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    PhysicalParametersControlPresenter physicalParametersControlPresenter2 = (PhysicalParametersControlPresenter) aObserverS250S0100000_20.l0;
                    physicalParametersControlPresenter2.z = true;
                    physicalParametersControlPresenter2.G0(PhysicalParametersType.BRIGHTNESS);
                    return;
                }
                return;
            }
            ((PhysicalParametersControlPresenter) aObserverS250S0100000_20.l0).G0(PhysicalParametersType.VOLUME_BY_TOUCH);
            return;
        }
        if (event instanceof C842710Wuw) {
            PhysicalParametersControlPresenter physicalParametersControlPresenter3 = (PhysicalParametersControlPresenter) aObserverS250S0100000_20.l0;
            physicalParametersControlPresenter3.getClass();
            if (C842180Wu5.LIZJ(physicalParametersControlPresenter3)) {
                Pair<? extends TrackType, Float> pair = physicalParametersControlPresenter3.A;
                TrackType first = pair.getFirst();
                float fFloatValue = pair.getSecond().floatValue();
                if (first != TrackType.BRIGHTNESS && first != TrackType.VOLUME) {
                    z = false;
                } else {
                    z = true;
                }
                if (0.0f <= fFloatValue && fFloatValue <= 1.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (physicalParametersControlPresenter3.z && z && z2) {
                    if (first == TrackType.VOLUME) {
                        z3 = true;
                        fV0 = physicalParametersControlPresenter3.v0() / physicalParametersControlPresenter3.w0();
                    } else {
                        z3 = false;
                        Window window = QPresenterKt.getActivity(physicalParametersControlPresenter3).getWindow();
                        if (window != null && (attributes = window.getAttributes()) != null) {
                            fV0 = attributes.screenBrightness;
                        } else {
                            fV0 = 0.0f;
                        }
                    }
                    boolean z6 = !z3;
                    InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(physicalParametersControlPresenter3);
                    if (interfaceC843780WwfLIZIZ != null) {
                        currentPlayPosition = interfaceC843780WwfLIZIZ.getCurrentPlayPosition();
                    } else {
                        currentPlayPosition = 0;
                    }
                    if (fV0 - fFloatValue >= 0.0f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    float f = 100;
                    int i2 = (int) (fFloatValue * f);
                    int i3 = (int) (fV0 * f);
                    HashMap<String, String> commonParams = physicalParametersControlPresenter3.o0().Zk1();
                    Intrinsics.checkNotNullParameter(commonParams, "commonParams");
                    C842870WvC c842870WvC = new C842870WvC();
                    if (z4) {
                        str = "up";
                    } else {
                        str = "down";
                    }
                    InterfaceC842860WvB.LIZ.getClass();
                    c842870WvC.LIZLLL("action_direction", str, C842850WvA.LIZIZ);
                    c842870WvC.LIZ(i2, "value_begin");
                    c842870WvC.LIZ(i3, "value_end");
                    c842870WvC.LIZIZ(currentPlayPosition, "video_timestamp");
                    c842870WvC.LJ(commonParams);
                    HashMap<String, String> map = c842870WvC.LIZ;
                    if (z6) {
                        str2 = "ep_video_slide_left_screen";
                    } else {
                        str2 = "ep_video_slide_right_screen";
                    }
                    C843850Wwm.LIZ(str2, map);
                }
                physicalParametersControlPresenter3.z = false;
                physicalParametersControlPresenter3.A = new Pair<>(null, fValueOf);
            }
            PhysicalParametersControlPresenter physicalParametersControlPresenter4 = (PhysicalParametersControlPresenter) aObserverS250S0100000_20.l0;
            Job job = physicalParametersControlPresenter4.y;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            physicalParametersControlPresenter4.y = null;
            PhysicalParametersControlPresenter physicalParametersControlPresenter5 = (PhysicalParametersControlPresenter) aObserverS250S0100000_20.l0;
            ViewExtensionsKt.LJII((View) physicalParametersControlPresenter5.s.getValue());
            ViewExtensionsKt.LJII((View) physicalParametersControlPresenter5.f7614t.getValue());
            ViewExtensionsKt.LJII((View) physicalParametersControlPresenter5.u.getValue());
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$21(AObserverS250S0100000_20 aObserverS250S0100000_20, Object obj) {
        String str;
        Aweme aweme;
        String aid;
        int duration;
        long j;
        String str2;
        C0WR5 it = (C0WR5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DanmakuStaticCompat danmakuStaticCompat = ((DanmakuModule.Presenter) aObserverS250S0100000_20.l0).i;
        if (danmakuStaticCompat != null && (str = it.LIZ) != null && (aweme = danmakuStaticCompat.LIZ.getAweme()) != null) {
            Aweme aweme2 = danmakuStaticCompat.LIZ.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                long videoTime = danmakuStaticCompat.LIZIZ.danmakuTime().getVideoTime();
                float f = videoTime;
                Video video = aweme.getVideo();
                boolean z = true;
                if (video != null) {
                    duration = video.getDuration();
                } else {
                    duration = 1;
                }
                String eventType = danmakuStaticCompat.LIZ.getEventType();
                String str3 = it.LIZIZ;
                String aid2 = aweme.getAid();
                String authorUid = aweme.getAuthorUid();
                int iRoundToInt = MathKt__MathJVMKt.roundToInt((f / duration) * 100);
                boolean zIsLandScape = danmakuStaticCompat.LIZ.isLandScape();
                Intrinsics.checkNotNullExpressionValue(aweme.getAuthorUid(), "getAuthorUid(...)");
                if (!(!StringsKt__StringsKt.isBlank(r1)) || !Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                    z = false;
                }
                DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
                if (danmakuControlStruct != null) {
                    j = danmakuControlStruct.danmakuCnt;
                } else {
                    j = 0;
                }
                boolean zLIZJ = FeedVideoPlayerCtrlModeManager.LIZJ(danmakuStaticCompat.LIZ.getFragment(), danmakuStaticCompat.LIZ.getEventType());
                Map<String, String> mobExtra = danmakuStaticCompat.LIZ.getMobExtra();
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", eventType);
                if (str3 != null) {
                    bundle.putString("enter_method", str3);
                }
                bundle.putString("group_id", aid2);
                bundle.putString("author_id", authorUid);
                bundle.putLong("video_time", videoTime);
                bundle.putInt("video_pct", iRoundToInt);
                bundle.putString("is_landscape_status", TrackUtils.LJIIZILJ(zIsLandScape));
                bundle.putString("is_author", TrackUtils.LJIIZILJ(z));
                bundle.putLong("danmaku_list_number", j);
                if (zLIZJ) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                bundle.putString("is_pause_mode", str2);
                if (mobExtra != null) {
                    for (Map.Entry<String, String> entry : mobExtra.entrySet()) {
                        bundle.putString(entry.getKey(), entry.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_danmaku_list", bundle, "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportClickDanmakuList", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZZJZLjava/util/Map;)V", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$10(Y.AObserverS250S0100000_20 r42, java.lang.Object r43) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS250S0100000_20.onChanged$10(Y.AObserverS250S0100000_20, java.lang.Object):void");
    }
}
