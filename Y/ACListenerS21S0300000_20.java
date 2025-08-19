package Y;

import X.AbstractC1002860c5x;
import X.AbstractC207579164o;
import X.AbstractC832020Wdh;
import X.AnonymousClass0528;
import X.AnonymousClass1654;
import X.C0CYJ;
import X.C0IIG;
import X.C0WEO;
import X.C0WEP;
import X.C0WEQ;
import X.C0WER;
import X.C0WP0;
import X.C0WP2;
import X.C0WR2;
import X.C0WR5;
import X.C0WR7;
import X.C0WV8;
import X.C0WXG;
import X.C0WZ0;
import X.C0XAI;
import X.C0XD3;
import X.C0XNL;
import X.C10CF;
import X.C10CJ;
import X.C10CL;
import X.C164E;
import X.C164Y;
import X.C165M;
import X.C165U;
import X.C165V;
import X.C19434410tv;
import X.C19460310y6;
import X.C1972707hK;
import X.C1AXP;
import X.C20646115js;
import X.C409450Fum;
import X.C527370KfU;
import X.C817760Vvn;
import X.C827060WPt;
import X.C828910WWw;
import X.C829080WXn;
import X.C829100WXp;
import X.C829150WXu;
import X.C829170WXw;
import X.C829490WZc;
import X.C830640WbT;
import X.C832010Wdg;
import X.C851060XKb;
import X.C851070XKc;
import X.C851080XKd;
import X.C855850Xb2;
import X.C882420Ycn;
import X.InterfaceC830620WbR;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuLineCountResearchAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSingleVideoCloseAb;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuActionBubble;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolder;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child.DDPAuthorManagementModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child.DDPCopyModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DanmakuDetailPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.frame.DanmakuDetailPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSCloseAllVideoDanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSCloseDanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSSmartModeSwitchModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuSettingPanelVM;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferActionType;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferOpenResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferOpenPanel;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferReceiveNotifyPanel;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal.PadChannelNormalSection;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl;
import com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder;
import com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder$1$1;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileBottomTipView;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.DefaultDiffViewCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.SettingCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class ACListenerS21S0300000_20 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$0(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$1(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$1(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$10(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$10(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$11(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$11(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$12(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$12(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$13(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$13(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$14(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$14(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$15(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$15(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$16(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$16(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$17(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$17(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$18(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$18(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$19(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$19(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$2(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$2(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$20(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$20(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$21(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$21(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$22(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$22(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$23(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$23(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$24(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$24(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$25(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$25(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$26(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$26(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$27(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$27(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$28(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$28(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$29(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$29(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$3(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$3(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$30(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$30(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$4(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$4(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$5(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$5(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$6(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$6(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$7(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$7(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$8(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$8(aCListenerS21S0300000_20, view);
        }
    }

    public static final void onClick$9(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS21S0300000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0300000_20.class.getName());
            LIZ$9(aCListenerS21S0300000_20, view);
        }
    }

    public static void LIZ$1(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        C0WEQ c0weq;
        if (!AnonymousClass0528.LIZ((View) aCListenerS21S0300000_20.l0) && (c0weq = ((C165M) aCListenerS21S0300000_20.l1).b) != null) {
            c0weq.LJII((C20646115js) aCListenerS21S0300000_20.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadImageViewHolder$bindData$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadImageViewHolder$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        C0WEQ c0weq;
        if (!AnonymousClass0528.LIZ((View) aCListenerS21S0300000_20.l0) && (c0weq = ((C165M) aCListenerS21S0300000_20.l1).b) != null) {
            c0weq.LJII((C20646115js) aCListenerS21S0300000_20.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadImageViewHolder$bindData$$inlined$setDebounceClickListener$2", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadImageViewHolder$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            C1AXP.LJII(((BaseTransferReceivePanel) aCListenerS21S0300000_20.l1).LJJII, "back", (TransferReceiveParams) aCListenerS21S0300000_20.l2);
            ((BaseTransferReceivePanel) aCListenerS21S0300000_20.l1).LIZ.closePanel();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.BaseTransferReceivePanel$initPanel$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_fund_transfer_panel_BaseTransferReceivePanel$initPanel$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            C1AXP.LJII(((TransferReceiveNotifyPanel) aCListenerS21S0300000_20.l1).LJJII, "再次转账", (TransferReceiveParams) aCListenerS21S0300000_20.l2);
            ((TransferReceiveNotifyPanel) aCListenerS21S0300000_20.l1).LJJIIJ.closePanel();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.TransferReceiveNotifyPanel$initPanel$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_fund_transfer_panel_TransferReceiveNotifyPanel$initPanel$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        DefaultDiffViewCellComponent defaultDiffViewCellComponent = (DefaultDiffViewCellComponent) aCListenerS21S0300000_20.l0;
        defaultDiffViewCellComponent.LJJJJLI(((C827060WPt) aCListenerS21S0300000_20.l1).LJ, (C829490WZc) aCListenerS21S0300000_20.l2);
        if (!(defaultDiffViewCellComponent instanceof SettingCellComponent)) {
            defaultDiffViewCellComponent.LJJJJLL(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.DefaultDiffViewCellComponent$compensateDiffViewCreated$2$1", "com_ss_android_ugc_aweme_sidebar_component_DefaultDiffViewCellComponent$compensateDiffViewCreated$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        C0WEQ c0weq;
        if (!AnonymousClass0528.LIZ((View) aCListenerS21S0300000_20.l0) && (c0weq = ((C165V) aCListenerS21S0300000_20.l1).b) != null) {
            c0weq.LJII((C20646115js) aCListenerS21S0300000_20.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadVideoViewHolder$bindData$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadVideoViewHolder$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        C0WEQ c0weq;
        if (!AnonymousClass0528.LIZ((View) aCListenerS21S0300000_20.l0) && (c0weq = ((C165V) aCListenerS21S0300000_20.l1).b) != null) {
            c0weq.LJII((C20646115js) aCListenerS21S0300000_20.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadVideoViewHolder$bindData$$inlined$setDebounceClickListener$2", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadVideoViewHolder$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        int adapterPosition;
        List<? extends PoiPhoto> list;
        if (!AnonymousClass0528.LIZ((View) aCListenerS21S0300000_20.l0) && (adapterPosition = ((AbstractC207579164o) aCListenerS21S0300000_20.l1).getAdapterPosition()) >= 0 && (list = ((C0WP2) aCListenerS21S0300000_20.l2).i) != null && adapterPosition < list.size()) {
            C0WP2 c0wp2 = (C0WP2) aCListenerS21S0300000_20.l2;
            AnonymousClass1654 anonymousClass1654 = c0wp2.g;
            if (anonymousClass1654 != null) {
                List<? extends PoiPhoto> list2 = c0wp2.i;
                Intrinsics.checkNotNull(list2);
                anonymousClass1654.LIZLLL(adapterPosition, list2.get(adapterPosition), ((AbstractC207579164o) aCListenerS21S0300000_20.l1).j2());
            }
            C0WEP c0wep = ((C0WP2) aCListenerS21S0300000_20.l2).h;
            if (c0wep != null) {
                c0wep.LIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadAdapter$onCreateViewHolder$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadAdapter$onCreateViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            View view2 = (View) aCListenerS21S0300000_20.l0;
            ((DanmakuListItemViewHolderLight) aCListenerS21S0300000_20.l1).m2().bl1((DanmakuStruct) aCListenerS21S0300000_20.l2, false);
            PadCommonServiceImpl.LIZJ().executeOperationInDifferentMode(new ALambdaS545S0200000_20((DanmakuListItemViewHolderLight) aCListenerS21S0300000_20.l1, (DanmakuStruct) aCListenerS21S0300000_20.l2, 47), new ALambdaS294S0300000_20((DanmakuListItemViewHolderLight) aCListenerS21S0300000_20.l1, view2, (DanmakuStruct) aCListenerS21S0300000_20.l2, 11));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuListItemViewHolderLight$onFullBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuListItemViewHolderLight$onFullBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String eventType;
        Aweme aweme;
        aCListenerS21S0300000_20.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((DanmakuActionBubble) aCListenerS21S0300000_20.l0).LIZJ();
            if (((DanmakuActionBubble) aCListenerS21S0300000_20.l0).LIZ()) {
                ((IDanmakuController) aCListenerS21S0300000_20.l1).LIZJ(IDanmakuController.Command.DELETE, (InterfaceC830620WbR) aCListenerS21S0300000_20.l2);
                DanmakuActionBubble danmakuActionBubble = (DanmakuActionBubble) aCListenerS21S0300000_20.l0;
                C0XAI c0xaiLIZIZ = danmakuActionBubble.LIZ.LIZIZ();
                if (c0xaiLIZIZ != null) {
                    eventType = c0xaiLIZIZ.getEventType();
                } else {
                    eventType = null;
                }
                if (c0xaiLIZIZ != null) {
                    aweme = c0xaiLIZIZ.getAweme();
                } else {
                    aweme = null;
                }
                TrackUtils.LJIILJJIL(eventType, "bubble", aweme, danmakuActionBubble.LIZIZ.LIZLLL(), danmakuActionBubble.LIZIZ.LJFF(), danmakuActionBubble.LIZLLL, danmakuActionBubble.LJ, danmakuActionBubble.LIZIZ.LIZIZ(), danmakuActionBubble.LIZLLL());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initDeleteAction$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initDeleteAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        Aweme aweme;
        ComponentActivity componentActivity;
        String aid;
        C0XAI c0xaiLIZ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            View view2 = (View) aCListenerS21S0300000_20.l0;
            C829080WXn c829080WXn = ((DDPAuthorManagementModule) aCListenerS21S0300000_20.l1).b;
            if (c829080WXn != null && (c0xaiLIZ = c829080WXn.LIZ()) != null) {
                aweme = c0xaiLIZ.getAweme();
            } else {
                aweme = null;
            }
            C855850Xb2 c855850Xb2 = C855850Xb2.LIZ;
            Context context = ((DanmakuDetailPanelCommonItemView) aCListenerS21S0300000_20.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c855850Xb2.getClass();
            C855850Xb2.LIZ(context, aweme, "danmaku_interact_more_panel");
            Activity activityLIZ = C0WV8.LIZ(view2.getContext());
            if (activityLIZ != null && (activityLIZ instanceof ComponentActivity) && (componentActivity = (ComponentActivity) activityLIZ) != null) {
                QLiveData<C0WR5> qLiveData = C0WR2.LIZ(componentActivity).a;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                qLiveData.postValue(new C0WR5(aid, "danmaku_interact_more_panel"));
            }
            ((DDPAuthorManagementModule) aCListenerS21S0300000_20.l1).LJIJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.de.chi.DDPAuthorManagementModule$onBind$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_detail_child_DDPAuthorManagementModule$onBind$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        Fragment fragmentLJJLIL;
        FragmentManager childFragmentManager;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            DanmakuActionBubble danmakuActionBubble = (DanmakuActionBubble) aCListenerS21S0300000_20.l1;
            DanmakuDetailPanel danmakuDetailPanel = new DanmakuDetailPanel(new C829080WXn(danmakuActionBubble.LIZ, danmakuActionBubble.LIZIZ, danmakuActionBubble.LIZLLL));
            C0XAI c0xaiLIZIZ = ((IDanmakuController) aCListenerS21S0300000_20.l2).LIZIZ();
            if (c0xaiLIZIZ != null && (fragmentLJJLIL = c0xaiLIZIZ.LJJLIL()) != null && (childFragmentManager = fragmentLJJLIL.getChildFragmentManager()) != null) {
                DanmakuActionBubble danmakuActionBubble2 = (DanmakuActionBubble) aCListenerS21S0300000_20.l1;
                C830640WbT.LIZ(danmakuActionBubble2.LIZ, danmakuActionBubble2.LIZIZ).LIZIZ(danmakuDetailPanel);
                danmakuDetailPanel.showPanel(childFragmentManager, "bubble");
                danmakuDetailPanel.setOnDismissListener(new ADListenerS429S0200000_20((DanmakuActionBubble) aCListenerS21S0300000_20.l1, danmakuDetailPanel, 2));
            }
            ((DanmakuActionBubble) aCListenerS21S0300000_20.l1).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initExpandAction$lambda$24$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initExpandAction$lambda$24$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String aid;
        String authorUid;
        String str;
        ((DuxSwitch) aCListenerS21S0300000_20.l0).setChecked(!r1.isChecked());
        DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) aCListenerS21S0300000_20.l1;
        String str2 = danmakuSettingPanelVM.c;
        Aweme aweme = danmakuSettingPanelVM.e;
        String simpleName = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((DanmakuSettingPanelVM) aCListenerS21S0300000_20.l1).e;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean zIsChecked = ((DuxSwitch) aCListenerS21S0300000_20.l0).isChecked();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (zIsChecked) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_switch_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_all_danmaku_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuSingleVideoCloseMobHelper", "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuSingleVideoCloseMobHelper", "reportCloseAllDanmakuSwitch", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
        ((DQSCloseAllVideoDanmakuModule) aCListenerS21S0300000_20.l2).LJIL(false);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context contextAppContext = ((DQSCloseAllVideoDanmakuModule) aCListenerS21S0300000_20.l2).LJIJ().appContext();
        AhaUtil.Companion.getClass();
        DuxToastV2.makeShowSystemToast$default(duxToastV2, contextAppContext, C817760Vvn.LJFF(R.string.__res_0x7f112f91), null, null, 0, false, null, false, 252, null);
        QLiveData<C409450Fum> qLiveData = C0WZ0.LIZ;
        boolean zIsChecked2 = ((DuxSwitch) aCListenerS21S0300000_20.l0).isChecked();
        C0WZ0.LIZJ = zIsChecked2;
        C829100WXp.LIZ.storeBoolean("close_all_video_danmaku", zIsChecked2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.set.DQSCloseAllVideoDanmakuModule$onBind$2$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_setting_DQSCloseAllVideoDanmakuModule$onBind$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) ((C829150WXu) aCListenerS21S0300000_20.l1).getQContext().vmOfFragment(DanmakuSettingPanelVM.class);
            if (danmakuSettingPanelVM.Zk1().LIZIZ(LongerVideoSizeUtils.isHorizontal(((C0WR7) aCListenerS21S0300000_20.l2).a))) {
                if (DanmakuLineCountResearchAB.LIZIZ || DanmakuLineCountResearchAB.LIZJ) {
                    danmakuSettingPanelVM.f9831m = danmakuSettingPanelVM.Zk1().LJIIZILJ();
                }
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                AhaUtil.Companion.getClass();
                DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, C817760Vvn.LJFF(R.string.__res_0x7f112f91), null, null, 0, false, null, false, 252, null);
                C0WR7 c0wr7 = (C0WR7) aCListenerS21S0300000_20.l2;
                TrackUtils.LJII(c0wr7.a, c0wr7.b, false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.set.DanmakuSettingPanelRootModule$presenter$1$onBind$$inlined$debounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_setting_DanmakuSettingPanelRootModule$presenter$1$onBind$$inlined$debounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            View view2 = (View) aCListenerS21S0300000_20.l0;
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            iDanmakuServiceLIZ.X(((DQSCloseDanmakuModule) aCListenerS21S0300000_20.l1).LJIIZILJ().a, ((DanmakuSettingPanelVM) aCListenerS21S0300000_20.l2).i, ((DQSCloseDanmakuModule) aCListenerS21S0300000_20.l1).LJIIZILJ().b, "danmaku_setting", MapsKt__MapsKt.emptyMap(), false, true);
            if (!DanmakuSingleVideoCloseAb.LIZ()) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context applicationContext = view2.getContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                AhaUtil.Companion.getClass();
                DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, C817760Vvn.LJFF(R.string.__res_0x7f112f8b), null, null, 0, false, null, false, 252, null);
            } else if (C0WZ0.LIZJ) {
                DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                Context applicationContext2 = view2.getContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                AhaUtil.Companion.getClass();
                DuxToastV2.makeShowSystemToast$default(duxToastV22, applicationContext2, C817760Vvn.LJFF(R.string.__res_0x7f112f91), null, null, 0, false, null, false, 252, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.set.DQSCloseDanmakuModule$plantClickListener$$inlined$debounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_setting_DQSCloseDanmakuModule$plantClickListener$$inlined$debounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (((C851060XKb) aCListenerS21S0300000_20.l0).f) {
            C851070XKc c851070XKc = (C851070XKc) aCListenerS21S0300000_20.l1;
            User user = ((C851080XKd) aCListenerS21S0300000_20.l2).LIZ;
            c851070XKc.getClass();
            String followListShopUrl = user.getFollowListShopUrl();
            if (followListShopUrl != null) {
                SmartRouter.buildRoute(c851070XKc.itemView.getContext(), followListShopUrl).open();
            }
        } else {
            C851070XKc c851070XKc2 = (C851070XKc) aCListenerS21S0300000_20.l1;
            View itemView = c851070XKc2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            User user2 = ((C851080XKd) aCListenerS21S0300000_20.l2).LIZ;
            String uid = user2.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            String secUid = user2.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(itemView.getContext(), "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", "following");
            smartRouteBuildRoute.withParam("uid", uid);
            smartRouteBuildRoute.withParam("sec_user_id", str);
            smartRouteBuildRoute.withParam("profile_enterprise_type", user2.getCommerceUserLevel());
            smartRouteBuildRoute.open();
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJFF("all_follow_group", "following", MapsKt__MapsKt.hashMapOf(TuplesKt.to("follow_group_name", c851070XKc2.d.d), TuplesKt.to("follow_group_type", c851070XKc2.d.a)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.gr.ada.FollowingGroupBigAvatarListAdapter$BigAvatarItemViewHolder$bind$1$1", "com_ss_android_ugc_aweme_following_group_adapter_FollowingGroupBigAvatarListAdapter$BigAvatarItemViewHolder$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String transferOrderNo;
        String strLJJLL;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            ((TransferOpenPanel) aCListenerS21S0300000_20.l1).LJJIJLIJ = TransferActionType.RECEIVE.getValue();
            TransferReceiveViewModel transferReceiveViewModelLJIIL = ((TransferOpenPanel) aCListenerS21S0300000_20.l1).LJIIL();
            TransferDetailResponse transferDetailResponse = ((TransferOpenPanel) aCListenerS21S0300000_20.l1).LJJIFFI;
            if (transferDetailResponse != null) {
                transferOrderNo = transferDetailResponse.getTransferOrderNo();
            } else {
                transferOrderNo = null;
            }
            TransferOpenResponse value = ((TransferOpenPanel) aCListenerS21S0300000_20.l1).LJIIL().cl1().getValue();
            if (value != null) {
                strLJJLL = value.LJJLL();
            } else {
                strLJJLL = null;
            }
            transferReceiveViewModelLJIIL.fl1(((TransferOpenPanel) aCListenerS21S0300000_20.l1).LJJIJLIJ, transferOrderNo, strLJJLL);
            C1AXP.LJII(((TransferOpenPanel) aCListenerS21S0300000_20.l1).LJJII, "receive", (TransferReceiveParams) aCListenerS21S0300000_20.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.TransferOpenPanel$initPanel$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_fund_transfer_panel_TransferOpenPanel$initPanel$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        int adapterPosition;
        List<? extends PoiPhoto> list;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0) && (adapterPosition = ((C164E) aCListenerS21S0300000_20.l1).getAdapterPosition()) >= 0 && (list = ((C0WP0) aCListenerS21S0300000_20.l2).i) != null && adapterPosition < list.size()) {
            C0WP0 c0wp0 = (C0WP0) aCListenerS21S0300000_20.l2;
            C164Y c164y = c0wp0.g;
            if (c164y != null) {
                List<? extends PoiPhoto> list2 = c0wp0.i;
                Intrinsics.checkNotNull(list2);
                c164y.LIZLLL(adapterPosition, list2.get(adapterPosition), ((C164E) aCListenerS21S0300000_20.l1).j2());
            }
            C0WEO c0weo = ((C0WP0) aCListenerS21S0300000_20.l2).h;
            if (c0weo != null) {
                c0weo.LIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.trip.TripPoiHeadAdapter$onCreateViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_widget_trip_TripPoiHeadAdapter$onCreateViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            if (!((C165U) aCListenerS21S0300000_20.l1).n && !NetworkUtils.isWifi(((View) aCListenerS21S0300000_20.l2).getContext())) {
                ((C165U) aCListenerS21S0300000_20.l1).n = true;
                DuxToast.showText(((View) aCListenerS21S0300000_20.l2).getContext(), R.string.__res_0x7f116a59);
                C0WEO c0weo = ((C165U) aCListenerS21S0300000_20.l1).g;
                if (c0weo != null) {
                    c0weo.LIZJ();
                }
            }
            ((C165U) aCListenerS21S0300000_20.l1).f4241t.LJIIJJI();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.trip.TripPoiHeadVideoViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_widget_trip_TripPoiHeadVideoViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        Activity activity;
        Intent intent;
        Bundle extras;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            if (((CollectionTabFolderCoverViewHolder) aCListenerS21S0300000_20.l1).e == 0) {
                ProfileOutServiceImpl.LIZ().LJJIJIIJIL(new CollectionTabFolderCoverViewHolder$1$1((CollectionTabFolderCoverViewHolder) aCListenerS21S0300000_20.l1));
            } else {
                Context context = ((ViewGroup) aCListenerS21S0300000_20.l2).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Bundle bundle = new Bundle();
                int i = 0;
                bundle.putInt("user_favorites_type_key", 0);
                bundle.putString("enter_from", "personal_homepage");
                bundle.putString("enter_method", "favorite_tab");
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                    i = extras.getInt("is_from_toast", 0);
                }
                bundle.putInt("is_from_toast", i);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/my_collection_activity");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ada.CollectionTabFolderCoverViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_profile_adapter_CollectionTabFolderCoverViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        ((Function0) aCListenerS21S0300000_20.l0).invoke();
        ((ProfileBottomTipView) aCListenerS21S0300000_20.l1).LIZIZ(24.0f, 24.0f, 16.0f, 0.0f);
        C828910WWw.LIZIZ((ProfileBottomTipView) aCListenerS21S0300000_20.l1);
        ((C19434410tv) aCListenerS21S0300000_20.l2).getClass();
        C19434410tv.LJI("replace");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.changemusic.ProfileChangeMusicTask$showProfileBottomTip$1$4", "com_ss_android_ugc_aweme_profile_changemusic_ProfileChangeMusicTask$showProfileBottomTip$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS21S0300000_20.l0, 500L)) {
            ((CombineCellComponent) aCListenerS21S0300000_20.l1).LJJLIIIJJI((List) aCListenerS21S0300000_20.l2);
            C0XD3 c0xd3 = new C0XD3();
            c0xd3.LIZLLL(((CombineCellComponent) aCListenerS21S0300000_20.l1).a.LIZJ);
            c0xd3.LIZJ = "expand_more";
            SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.mor.CombineCellComponent$initMoreView$2$7", "com_ss_android_ugc_aweme_sidebar_component_more_CombineCellComponent$initMoreView$2$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!AnonymousClass0528.LIZ((View) aCListenerS21S0300000_20.l0)) {
            if (!((C165V) aCListenerS21S0300000_20.l1).n && !NetworkUtils.isWifi(((View) aCListenerS21S0300000_20.l2).getContext())) {
                ((C165V) aCListenerS21S0300000_20.l1).n = true;
                DuxToast.showText(((View) aCListenerS21S0300000_20.l2).getContext(), R.string.__res_0x7f116a59);
                C0WEP c0wep = ((C165V) aCListenerS21S0300000_20.l1).g;
                if (c0wep != null) {
                    c0wep.LIZJ();
                }
            }
            ((C165V) aCListenerS21S0300000_20.l1).r.LJIIJJI();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadVideoViewHolder$special$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadVideoViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!AnonymousClass0528.LIZ((View) aCListenerS21S0300000_20.l0)) {
            C0WER c0wer = ((C832010Wdg) aCListenerS21S0300000_20.l1).b;
            String strLIZ = ((AbstractC832020Wdh) aCListenerS21S0300000_20.l2).LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            c0wer.LIZ(strLIZ);
            ((AbstractC832020Wdh) aCListenerS21S0300000_20.l2).LJ();
            if (((AbstractC832020Wdh) aCListenerS21S0300000_20.l2).LIZIZ) {
                ((C832010Wdg) aCListenerS21S0300000_20.l1).c.invoke();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.scr.ui.PoiScreenshotPanelAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_poi_poidetail_screenshot_ui_PoiScreenshotPanelAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            for (C0WXG c0wxg : (Iterable) ((Map.Entry) aCListenerS21S0300000_20.l1).getValue()) {
                String name = ((AbstractC1002860c5x) aCListenerS21S0300000_20.l2).getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String type = c0wxg.LIZ();
                Lazy lazy = SharkMobHelper.LIZ;
                Intrinsics.checkNotNullParameter(type, "type");
                if (!Intrinsics.areEqual(type, "userTrack")) {
                    SharkMobHelper.LJ("element_click", MapsKt__MapsKt.mapOf(TuplesKt.to("sdk_version", "0.0.3"), TuplesKt.to("element", name), TuplesKt.to("type", type)));
                }
                c0wxg.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.api.mo.ViewElement$bindEvent$lambda$16$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_basicmodule_shark_api_model_ViewElement$bindEvent$lambda$16$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            DanmakuListItemViewHolder danmakuListItemViewHolder = (DanmakuListItemViewHolder) aCListenerS21S0300000_20.l1;
            Activity activity = danmakuListItemViewHolder.getActivity();
            if (AccountProxyService.userService().isLogin()) {
                ((DanmakuListItemViewHolder) aCListenerS21S0300000_20.l1).m2().d.postValue((DanmakuStruct) aCListenerS21S0300000_20.l2);
            } else {
                String str = danmakuListItemViewHolder.m2().j;
                if (str == null) {
                    str = "";
                }
                AccountProxyService.showLogin(activity, str, "click", null);
                danmakuListItemViewHolder.m2().h.postValue(Unit.INSTANCE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuListItemViewHolder$updateDiggButton$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuListItemViewHolder$updateDiggButton$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            DanmakuListItemViewHolder danmakuListItemViewHolder = (DanmakuListItemViewHolder) aCListenerS21S0300000_20.l1;
            Activity activity = danmakuListItemViewHolder.getActivity();
            if (AccountProxyService.userService().isLogin()) {
                ((DanmakuListItemViewHolder) aCListenerS21S0300000_20.l1).m2().e.postValue((DanmakuStruct) aCListenerS21S0300000_20.l2);
            } else {
                String str = danmakuListItemViewHolder.m2().j;
                if (str == null) {
                    str = "";
                }
                AccountProxyService.showLogin(activity, str, "click", null);
                danmakuListItemViewHolder.m2().h.postValue(Unit.INSTANCE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuListItemViewHolder$updateDislikeButton$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuListItemViewHolder$updateDislikeButton$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        InterfaceC830620WbR interfaceC830620WbR;
        C0XAI c0xaiLIZ;
        String aid;
        String authorUid;
        String requestId;
        C0XAI c0xaiLIZIZ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            View view2 = (View) aCListenerS21S0300000_20.l0;
            C527370KfU c527370KfU = ((DDPCopyModule) aCListenerS21S0300000_20.l1).c.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("弹幕复制，danmakuId=");
            sb.append(((InterfaceC830620WbR) aCListenerS21S0300000_20.l2).LIZLLL());
            sb.append(", text=");
            sb.append(((InterfaceC830620WbR) aCListenerS21S0300000_20.l2).getText());
            C527370KfU.LIZ(c527370KfU, StringBuilderCache.release(sb));
            AhaUtil.Companion.getClass();
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C829170WXw.LIZ(context, ((InterfaceC830620WbR) aCListenerS21S0300000_20.l2).getText(), TokenCert.Companion.with("bpea-mlvideo_danmaku_copy"));
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            DuxToast.showText(view2.getContext().getApplicationContext(), R.string.__res_0x7f112f7d);
            DDPCopyModule dDPCopyModule = (DDPCopyModule) aCListenerS21S0300000_20.l1;
            C829080WXn c829080WXn = dDPCopyModule.b;
            if (c829080WXn != null && (interfaceC830620WbR = c829080WXn.b) != null && (c0xaiLIZ = c829080WXn.LIZ()) != null) {
                String eventType = c0xaiLIZ.getEventType();
                Aweme aweme = c0xaiLIZ.getAweme();
                String strLIZLLL = interfaceC830620WbR.LIZLLL();
                String strLJFF = interfaceC830620WbR.LJFF();
                C829080WXn c829080WXn2 = dDPCopyModule.b;
                boolean zIsLandScape = false;
                if (c829080WXn2 != null && (c0xaiLIZIZ = c829080WXn2.a.LIZIZ()) != null) {
                    zIsLandScape = c0xaiLIZIZ.isLandScape();
                }
                Map<String, String> mobExtra = c0xaiLIZ.getMobExtra();
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", eventType);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                bundle.putString("group_id", aid);
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                bundle.putString("author_id", authorUid);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                if (aweme != null) {
                    requestId = aweme.getRequestId();
                } else {
                    requestId = null;
                }
                bundle.putString("log_pb", c882420Ycn.LIZIZ(requestId));
                bundle.putString("danmaku_id", strLIZLLL);
                bundle.putSerializable("danmaku_user_id", strLJFF);
                bundle.putString("is_landscape_status", TrackUtils.LJIIZILJ(zIsLandScape));
                if (mobExtra != null) {
                    for (Map.Entry<String, String> entry : mobExtra.entrySet()) {
                        bundle.putString(entry.getKey(), entry.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_copy_danmaku", bundle, "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuCopy", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)V", "0");
            }
            ((DDPCopyModule) aCListenerS21S0300000_20.l1).LJIJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.de.chi.DDPCopyModule$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_detail_child_DDPCopyModule$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String simpleName;
        ((DuxSwitch) aCListenerS21S0300000_20.l0).setChecked(!r1.isChecked());
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (((DuxSwitch) aCListenerS21S0300000_20.l0).isChecked()) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context contextAppContext = ((DQSSmartModeSwitchModule) aCListenerS21S0300000_20.l1).LJIJ().appContext();
            AhaUtil.Companion.getClass();
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextAppContext, C817760Vvn.LJFF(R.string.__res_0x7f112fc1), null, null, 0, false, new DuxToastTopLocation(0, iRoundToInt), false, 188, null);
        } else {
            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
            Context contextAppContext2 = ((DQSSmartModeSwitchModule) aCListenerS21S0300000_20.l1).LJIJ().appContext();
            AhaUtil.Companion.getClass();
            DuxToastV2.makeShowSystemToast$default(duxToastV22, contextAppContext2, C817760Vvn.LJFF(R.string.__res_0x7f112fbd), null, null, 0, false, new DuxToastTopLocation(0, iRoundToInt), false, 188, null);
        }
        ((DanmakuSettingPanelVM) aCListenerS21S0300000_20.l2).Zk1().LJIIJ(((DuxSwitch) aCListenerS21S0300000_20.l0).isChecked());
        Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
        final DQSSmartModeSwitchModule dQSSmartModeSwitchModule = (DQSSmartModeSwitchModule) aCListenerS21S0300000_20.l1;
        final DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) aCListenerS21S0300000_20.l2;
        handlerLIZIZ.post(new Runnable() { // from class: X.0WXr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Handler handlerMain = QExecutor.INSTANCE.main();
                final DQSSmartModeSwitchModule dQSSmartModeSwitchModule2 = dQSSmartModeSwitchModule;
                final DanmakuSettingPanelVM danmakuSettingPanelVM2 = danmakuSettingPanelVM;
                handlerMain.post(new Runnable() { // from class: X.0WXs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DQSSmartModeSwitchModule dQSSmartModeSwitchModule3 = dQSSmartModeSwitchModule2;
                        ConfigContentBean configContentBeanLJIIZILJ = danmakuSettingPanelVM2.Zk1().LJIIZILJ();
                        dQSSmartModeSwitchModule3.getClass();
                        TrackUtils.LJIIIIZZ(dQSSmartModeSwitchModule3.LJIIZILJ().a, dQSSmartModeSwitchModule3.LJIIZILJ().b, configContentBeanLJIIZILJ.getSmartModeSwitch());
                    }
                });
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.set.DQSSmartModeSwitchModule$onBind$3$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_setting_DQSSmartModeSwitchModule$onBind$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$19(Y.ACListenerS21S0300000_20 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS21S0300000_20.LIZ$19(Y.ACListenerS21S0300000_20, android.view.View):void");
    }

    public static void LIZ$26(ACListenerS21S0300000_20 aCListenerS21S0300000_20, View view) {
        String str;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0300000_20.l0)) {
            if (Intrinsics.areEqual(((C0CYJ) aCListenerS21S0300000_20.l1).LIZIZ(), "//user/my_collection_activity")) {
                PadChannelNormalSection padChannelNormalSection = (PadChannelNormalSection) aCListenerS21S0300000_20.l2;
                Context context = padChannelNormalSection.getContext();
                if (context != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("user_favorites_type_key", 7);
                    String str2 = padChannelNormalSection.getMPageKey().LIZ;
                    String mSectionName = padChannelNormalSection.getMSectionName();
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/my_collection_activity");
                    smartRouteBuildRoute.withParam(bundle);
                    C0IIG.LIZIZ(str2, mSectionName, "//user/my_collection_activity", smartRouteBuildRoute, null);
                }
            } else {
                String string = Uri.parse(((C0CYJ) aCListenerS21S0300000_20.l1).LIZIZ()).buildUpon().appendQueryParameter("enter_from", C10CL.LIZ(((PadChannelNormalSection) aCListenerS21S0300000_20.l2).getMPageKey(), ((PadChannelNormalSection) aCListenerS21S0300000_20.l2).getMFromPage())).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String str3 = ((PadChannelNormalSection) aCListenerS21S0300000_20.l2).getMPageKey().LIZ;
                String mSectionName2 = ((PadChannelNormalSection) aCListenerS21S0300000_20.l2).getMSectionName();
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(((View) aCListenerS21S0300000_20.l0).getContext(), string);
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute2, "buildRoute(...)");
                C0IIG.LIZIZ(str3, mSectionName2, string, smartRouteBuildRoute2, null);
            }
            C10CJ mPageKey = ((PadChannelNormalSection) aCListenerS21S0300000_20.l2).getMPageKey();
            C10CJ mFromPage = ((PadChannelNormalSection) aCListenerS21S0300000_20.l2).getMFromPage();
            int iLIZLLL = ((C0CYJ) aCListenerS21S0300000_20.l1).LIZLLL();
            if (iLIZLLL != 0) {
                if (iLIZLLL != 1) {
                    if (iLIZLLL != 2) {
                        str = "pad_mob_not_defined";
                    } else {
                        str = "pad_download_module_click";
                    }
                } else {
                    str = "pad_favourite_module_click";
                }
            } else {
                str = "pad_history_module_click";
            }
            C10CF.LJFF(mPageKey, mFromPage, str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0300000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.nor.PadChannelNormalSection$configHeadSection$2$1$1$1$newButton$1$4", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_normal_PadChannelNormalSection$configHeadSection$2$1$1$1$newButton$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS21S0300000_20(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
