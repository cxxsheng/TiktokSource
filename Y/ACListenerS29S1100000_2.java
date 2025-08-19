package Y;

import X.AnonymousClass0586;
import X.C054A;
import X.C054N;
import X.C05C0;
import X.C05I1;
import X.C05QU;
import X.C0BHU;
import X.C0XNL;
import X.C0YME;
import X.C0YMF;
import X.C1002310c54;
import X.C1295704vQ;
import X.C1322560kPb;
import X.C13472058x;
import X.C1355105By;
import X.C1433405cX;
import X.C1594810rUi;
import X.C1594860rUn;
import X.C1707300uQ9;
import X.C1726060uuP;
import X.C1728220uxt;
import X.C1745020vOz;
import X.C1867610yai;
import X.C2268221DjV;
import X.C2359291HGy;
import X.C569400MEt;
import X.C926680a75;
import X.C941420aUr;
import X.InterfaceC1229704km;
import X.InterfaceC1253804of;
import X.InterfaceC1260004pf;
import X.InterfaceC1260204ph;
import X.InterfaceC13349054e;
import X.InterfaceC1449805fB;
import X.InterfaceC1477705jg;
import X.ViewOnClickListenerC609690Noy;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService;
import com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlBottomDialog;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.ktv.common.ordersong.view.SongTextSwitcher;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributionHelpDialog;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopDymallRecommendPresenter;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.oscar.common.view.ui.settings.AnyDoorDialog;
import com.bytedance.oscar.common.view.ui.settings.LibraDialog;
import com.bytedance.oscar.common.view.ui.settings.SettingsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMPhotoPreviewActivity;
import com.ss.android.ugc.aweme.ecommerce.im.edit.preview.ECommerceIMPreviewSavePermissionHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.ui.JediPoiCollectListFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareEditPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.header.AdCardHeaderView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.ServiceInfoViewStub;
import com.ss.android.ugc.aweme.im.business.onecardpreviewpage.OneCardPreviewActivity;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardStateV2;
import com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingsRadioButtonGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lab.ui.DouLabActivity;
import com.ss.android.ugc.aweme.notification.general.more.NotificationMoreDialog;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableComplianceView;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView;
import com.ss.android.ugc.aweme.poi.ugc.UgcListPopupHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ui.csr.ColorCorrectionSettingActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.LiveXtabMoreFooterUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import defpackage.v2;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS107S1000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes23.dex */
public class ACListenerS29S1100000_2 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws UnsupportedEncodingException {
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
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
        }
    }

    public ACListenerS29S1100000_2(BannedTipsDialog bannedTipsDialog, int i) {
        this.$t = i;
        this.l1 = bannedTipsDialog;
        this.s0 = "pk";
    }

    public static final void onClick$0(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$0(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$1(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$10(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$11(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$12(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$13(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$14(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$15(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$16(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$17(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$18(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$18(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$19(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$19(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$2(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$20(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$20(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$21(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$21(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$22(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$22(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$23(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$23(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$24(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$24(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$25(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$25(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$26(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$26(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$27(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$27(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$28(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$28(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$29(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$29(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$3(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$30(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$30(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$31(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$31(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$32(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$32(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$33(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$33(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$34(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$34(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$35(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$35(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$36(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$36(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$37(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$37(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$38(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$38(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$39(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$39(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$4(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$40(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$40(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$41(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$41(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$42(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$42(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$43(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$43(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$44(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$44(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$45(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$45(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$46(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$46(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$47(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$47(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$48(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$48(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$49(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$49(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$5(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$50(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$50(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$51(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$51(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$52(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$52(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$53(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$53(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$54(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$54(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$55(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$55(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$6(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$7(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$8(aCListenerS29S1100000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS29S1100000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S1100000_2.class.getName());
            LIZ$9(aCListenerS29S1100000_2, view);
        }
    }

    public static void LIZ$10(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        ILiveActionHandleService actionHandleService = HostProxy.getHostService().getActionHandleService();
        if (actionHandleService != null) {
            actionHandleService.handle(((TextView) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.CloudGameExitDownloadDialog$initDownloadElement$6$1$1", "com_bytedance_gamecp_cloudgame_impl_float_view_CloudGameExitDownloadDialog$initDownloadElement$6$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        HostProxy.getHostService().getActionHandleService().handle(((TextView) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.h.DownloadProvider$showSixElements$1$9$descView$1$1", "com_bytedance_gamecp_cloudgame_impl_helper_DownloadProvider$showSixElements$1$9$descView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        SettingsActivity settingsActivity = (SettingsActivity) aCListenerS29S1100000_2.l1;
        String str = aCListenerS29S1100000_2.s0;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AnyDoorDialog(settingsActivity, str));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.ui.set1.SettingsActivity$onCreate$3", "com_bytedance_oscar_common_view_ui_settings_SettingsActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        SettingsActivity settingsActivity = (SettingsActivity) aCListenerS29S1100000_2.l1;
        String str = aCListenerS29S1100000_2.s0;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LibraDialog(settingsActivity, str));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.ui.set1.SettingsActivity$onCreate$4", "com_bytedance_oscar_common_view_ui_settings_SettingsActivity$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        ECRouterService.INSTANCE.openSchema(((TageDetailHeaderFragment) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.tagdetail.TageDetailHeaderFragment$initScribe$10$1", "com_ss_android_ugc_aweme_commerce_sdk_tagdetail_TageDetailHeaderFragment$initScribe$10$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((C0YME) aCListenerS29S1100000_2.l1).LIZLLL.onIconRecommendAreaShopClick(aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchCommoditySingleRightContent$bindIconRecommendArea$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchCommoditySingleRightContent$bindIconRecommendArea$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((C0YMF) aCListenerS29S1100000_2.l1).LIZIZ.onIconRecommendAreaShopClick(aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchCommodityBottomContentNew$bindIconRecommendArea$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchCommodityBottomContentNew$bindIconRecommendArea$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        InterfaceC1229704km interfaceC1229704km;
        aCListenerS29S1100000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (interfaceC1229704km = (InterfaceC1229704km) aCListenerS29S1100000_2.l1) != null) {
            interfaceC1229704km.LIZ(aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.sto.sea.ui.SearchHotWordView$SearchHotWordVh$bind$1", "com_ss_android_ugc_aweme_emoji_store_store_search_ui_SearchHotWordView$SearchHotWordVh$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        C054A c054a = ((C0BHU) aCListenerS29S1100000_2.l1).c;
        if (c054a != null) {
            c054a.LIZ(aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.deb.DebugLocalResourceListAdapter$onBindViewHolder$2", "com_bytedance_android_debug_DebugLocalResourceListAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        SmartRouter.buildRoute(((JediPoiCollectListFragment) aCListenerS29S1100000_2.l1).requireContext(), aCListenerS29S1100000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.JediPoiCollectListFragment$createEmptyView$1$1", "com_ss_android_ugc_aweme_favorites_ui_JediPoiCollectListFragment$createEmptyView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        DmtToast.makeNeutralToast(((QuickShareEditPresenter) aCListenerS29S1100000_2.l1).d, aCListenerS29S1100000_2.s0).show();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.edi41.q.QuickShareEditPresenter$initEdit$4$1", "com_ss_android_ugc_aweme_forward_editdialog_quick_QuickShareEditPresenter$initEdit$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((AdCardHeaderView) aCListenerS29S1100000_2.l1).LJJ(null, "button", aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.AdCardHeaderView$displayView$5", "com_ss_android_ugc_aweme_header_AdCardHeaderView$displayView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((ServiceInfoViewStub) aCListenerS29S1100000_2.l1).LIZLLL(aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.creator.ServiceInfoViewStub$bindData$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_creator_ServiceInfoViewStub$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((OneCardPreviewActivity) aCListenerS29S1100000_2.l1).W3(aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.onecardpreviewpage.OneCardPreviewActivity$onCreate$2", "com_ss_android_ugc_aweme_im_business_onecardpreviewpage_OneCardPreviewActivity$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((C569400MEt) aCListenerS29S1100000_2.l1).x.invoke(aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.tickle.set.em.TickleRecEmojiAdapter$RecEmojiViewHolder$bind$1", "com_ss_android_ugc_aweme_im_business_tickle_setting_emoji_TickleRecEmojiAdapter$RecEmojiViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        Function1<String, Unit> onClickListener = ((FormatPersonalCardStateV2) aCListenerS29S1100000_2.l1).getOnClickListener();
        if (onClickListener != null) {
            String str = aCListenerS29S1100000_2.s0;
            if (str == null) {
                str = "";
            }
            onClickListener.invoke(str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.personalcard.FormatPersonalCardCellUIV2$bindTag$2", "com_ss_android_ugc_aweme_im_format_rips_personalcard_FormatPersonalCardCellUIV2$bindTag$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        C1726060uuP.LIZIZ(aCListenerS29S1100000_2.s0, ((GroupEntryLimitBaseViewHolder) aCListenerS29S1100000_2.l1).a);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.ada.vie.GroupEntryLimitBaseViewHolder$bind$1$1", "com_ss_android_ugc_aweme_im_group_impl_business_join_adapter_viewholder_GroupEntryLimitBaseViewHolder$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        C1726060uuP.LIZIZ(aCListenerS29S1100000_2.s0, ((GroupEntryLimitBaseViewHolder) aCListenerS29S1100000_2.l1).a);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.ada.vie.GroupEntryLimitBaseViewHolder$changeCommunityGroupLimitStatus$1", "com_ss_android_ugc_aweme_im_group_impl_business_join_adapter_viewholder_GroupEntryLimitBaseViewHolder$changeCommunityGroupLimitStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        C1745020vOz.LJIIIIZZ(((GroupSettingsRadioButtonGroup) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0, 1, 8);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingsRadioButtonGroup$bindData$2$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_GroupSettingsRadioButtonGroup$bindData$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        Intent intent = new Intent();
        intent.setData(Uri.parse(aCListenerS29S1100000_2.s0));
        intent.putExtra("hide_nav_bar", true);
        AppBaseUtils.LIZJ((DouLabActivity) aCListenerS29S1100000_2.l1, intent);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lab4.ui.DouLabActivity$initView$3", "com_ss_android_ugc_aweme_lab_ui_DouLabActivity$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(((C941420aUr) aCListenerS29S1100000_2.l1).e.getContext(), Uri.parse(aCListenerS29S1100000_2.s0));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.liv229.LVTLiveZoneViewHolder$bind$1", "com_ss_android_ugc_aweme_lvtheater_livezone_LVTLiveZoneViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$33(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        C926680a75 c926680a75 = (C926680a75) aCListenerS29S1100000_2.l1;
        InterfaceC1477705jg interfaceC1477705jg = c926680a75.i;
        if (interfaceC1477705jg != null) {
            interfaceC1477705jg.onClick(view, (Aweme) c926680a75.a, aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.vh.PoiOperateViewHolder$1", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_vh_PoiOperateViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        SmartRouter.buildRoute(((PlayableComplianceView) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableComplianceView$setAppPermissionTextView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableComplianceView$setAppPermissionTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        SmartRouter.buildRoute(((PlayableComplianceView) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableComplianceView$setAppPrivacyTextView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableComplianceView$setAppPrivacyTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        SmartRouter.buildRoute(((PlayableMaskView) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableMaskView$setAppPermissionTextView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView$setAppPermissionTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        SmartRouter.buildRoute(((PlayableMaskView) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableMaskView$setAppPrivacyTextView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView$setAppPrivacyTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((UgcListPopupHelper) aCListenerS29S1100000_2.l1).LIZJ(1, aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.UgcListPopupHelper$initStatusView$emptyStatus$1", "com_ss_android_ugc_aweme_poi_ugc_UgcListPopupHelper$initStatusView$emptyStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((UgcListPopupHelper) aCListenerS29S1100000_2.l1).LIZJ(1, aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.UgcListPopupHelper$initStatusView$errorStatus$1", "com_ss_android_ugc_aweme_poi_ugc_UgcListPopupHelper$initStatusView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((SongTextSwitcher) aCListenerS29S1100000_2.l1).LJIJJ(aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ordersong.v.SongTextSwitcher$getBubbleContentView$1$1$tv$1$1", "com_bytedance_android_live_ktv_common_ordersong_view_SongTextSwitcher$getBubbleContentView$1$1$tv$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((C054N) aCListenerS29S1100000_2.l1).a.LIZ(aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.rel1.RelationTagsAdapter$RelationTagsViewHolder$bind$1", "com_ss_android_ugc_aweme_profile_relation_RelationTagsAdapter$RelationTagsViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS29S1100000_2.l1)) {
            C2268221DjV.LIZ().LJI().LIZLLL(aCListenerS29S1100000_2.s0, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$24$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$24$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        C05C0 c05c0 = ((C1355105By) aCListenerS29S1100000_2.l1).b;
        if (c05c0 != null) {
            c05c0.LIZ(aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.tex.EffectTextTitleAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_sticker_types_ar_text_EffectTextTitleAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(((C1594810rUi) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.com.PinCommonPictureTextView$bind$6$1", "com_bytedance_android_livesdk_interactivity_pin_business_common_PinCommonPictureTextView$bind$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(((C1594860rUn) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.i.PinImHighlightPageItemView$doBindView$1$4$1", "com_bytedance_android_livesdk_interactivity_pin_business_im_PinImHighlightPageItemView$doBindView$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        InterfaceC1260004pf interfaceC1260004pf;
        String str = aCListenerS29S1100000_2.s0;
        if (str != null && str.length() != 0 && (interfaceC1260004pf = (InterfaceC1260004pf) aCListenerS29S1100000_2.l1) != null) {
            interfaceC1260004pf.LIZ(aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.col24.CollectBubbleHelper$createBubbleView$onJumpClickListener$1", "com_bytedance_locallife_pdp_collectguide_CollectBubbleHelper$createBubbleView$onJumpClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        Function2<Integer, String, Unit> function2;
        aCListenerS29S1100000_2.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (function2 = ((AnonymousClass0586) aCListenerS29S1100000_2.l1).a) != null) {
            function2.invoke(1, aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.pri.chatblockwords.ChatBlockWordsBasicViewHolder$bindItemView$1", "com_ss_android_ugc_aweme_setting_privacy_chatblockwords_ChatBlockWordsBasicViewHolder$bindItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        SmartRouter.buildRoute((Activity) aCListenerS29S1100000_2.l1, aCListenerS29S1100000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.cla3.br.pin_shortcut.PinnedShortcutUtil$showShortcutPacifyDialog$3$1$attachToParent$1$1", "com_bytedance_ies_ugc_classroom_host_impl_bridge_pin_shortcut_PinnedShortcutUtil$showShortcutPacifyDialog$3$1$attachToParent$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        InterfaceC1449805fB interfaceC1449805fB = ((C1707300uQ9) aCListenerS29S1100000_2.l1).LIZLLL;
        String simpleName = null;
        if (interfaceC1449805fB != null) {
            interfaceC1449805fB.LIZ(C1728220uxt.LIZIZ(7, view), aCListenerS29S1100000_2.s0, "from_like");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.had.v.ope12.HadesGroupOperatorName$refreshExtraCountView$1", "com_ss_android_ugc_aweme_im_business_readedpage_hades_view_operator_HadesGroupOperatorName$refreshExtraCountView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        InterfaceC1260204ph interfaceC1260204ph;
        String str = aCListenerS29S1100000_2.s0;
        if (str != null && str.length() != 0 && (interfaceC1260204ph = (InterfaceC1260204ph) aCListenerS29S1100000_2.l1) != null) {
            interfaceC1260204ph.LIZ(aCListenerS29S1100000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.col24.CollectBubbleHelper$createBubbleView$onJumpClickListener$1", "com_ss_android_ugc_aweme_trade_goods_collectguide_CollectBubbleHelper$createBubbleView$onJumpClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        Integer num = (Integer) ((HashMap) ((C05QU) aCListenerS29S1100000_2.l1).LJFF).get(aCListenerS29S1100000_2.s0);
        if (num != null) {
            C05QU c05qu = (C05QU) aCListenerS29S1100000_2.l1;
            int iIntValue = num.intValue();
            InterfaceC1253804of interfaceC1253804of = c05qu.LIZIZ;
            if (interfaceC1253804of != null) {
                interfaceC1253804of.onSelected(iIntValue);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.gal.AnchorV4MediaTabIndicator$attach$2$2", "com_bytedance_android_shopping_anchorv4_voavhs_head_gallery_AnchorV4MediaTabIndicator$attach$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName = null;
        ((ECShopDymallRecommendPresenter) aCListenerS29S1100000_2.l1).LLJJL(aCListenerS29S1100000_2.s0, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.pre.ECShopDymallRecommendPresenter$onBind$1$1", "com_bytedance_android_shopping_store_hybridproduct_presenter_ECShopDymallRecommendPresenter$onBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        aCListenerS29S1100000_2.getClass();
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        QContext qContext = ((ViewOnClickListenerC609690Noy) aCListenerS29S1100000_2.l1).getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        String simpleName = null;
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        eCRouterService.openSchema(fragmentActivityFindFragmentActivity, aCListenerS29S1100000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.WindowHeaderAuthorInfoItemPresenter$initReputation$1$1$1", "com_bytedance_android_window_shop_holder_presenter_WindowHeaderAuthorInfoItemPresenter$initReputation$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) throws UnsupportedEncodingException {
        String simpleName;
        String jumpUrl = ((GroupMemberLabelStruct) aCListenerS29S1100000_2.l1).getJumpUrl();
        if (jumpUrl != null) {
            String strEncode = URLEncoder.encode(URLEncoder.encode(aCListenerS29S1100000_2.s0, "UTF-8"), "UTF-8");
            Intrinsics.checkNotNull(strEncode);
            C1726060uuP.LIZIZ(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(jumpUrl, "${encode(nickname)}", strEncode, false, 4, (Object) null), "${request_page}", "fansgroup", false, 4, (Object) null), "webcast_subscribe_rule_page");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.man.GroupMemberTagHelper$bindLiveSubscribeTag$listener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_manager_GroupMemberTagHelper$bindLiveSubscribeTag$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) throws UnsupportedEncodingException {
        String simpleName;
        String jumpUrl = ((GroupMemberLabelStruct) aCListenerS29S1100000_2.l1).getJumpUrl();
        if (jumpUrl != null) {
            String strEncode = URLEncoder.encode(URLEncoder.encode(aCListenerS29S1100000_2.s0, "UTF-8"), "UTF-8");
            Intrinsics.checkNotNull(strEncode);
            C1726060uuP.LIZIZ(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(jumpUrl, "${encode(nickname)}", strEncode, false, 4, (Object) null), "${request_page}", "fansgroup", false, 4, (Object) null), "live_club_rule_page");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.man.GroupMemberTagHelper$bindNewClubTag$listener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_manager_GroupMemberTagHelper$bindNewClubTag$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        aCListenerS29S1100000_2.getClass();
        String simpleName = null;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog((Context) aCListenerS29S1100000_2.l1);
        } else {
            AccountProxyService.showLogin((Context) aCListenerS29S1100000_2.l1, aCListenerS29S1100000_2.s0, "search_freq_control", null, new AccountProxyService.OnLoginCallback() { // from class: X.05jG
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    if (AccountProxyService.userService().isLogin()) {
                        EventBusWrapper.post(new C1475205jH());
                    }
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.sta12.GeneralStatusViewModule$getLoginNeed$loginStatus$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_status_GeneralStatusViewModule$getLoginNeed$loginStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        final boolean zIsChecked;
        String simpleName;
        DuxCheckBox duxCheckBox = ((ECommerceIMPhotoPreviewActivity) aCListenerS29S1100000_2.l1).f9656m;
        if (duxCheckBox != null) {
            zIsChecked = duxCheckBox.isChecked();
        } else {
            zIsChecked = false;
        }
        final ECommerceIMPhotoPreviewActivity eCommerceIMPhotoPreviewActivity = (ECommerceIMPhotoPreviewActivity) aCListenerS29S1100000_2.l1;
        final String str = aCListenerS29S1100000_2.s0;
        eCommerceIMPhotoPreviewActivity.getClass();
        Task.callInBackground(new Callable() { // from class: X.0Goj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                FileUtils.ensureDirExists(new File(C2268221DjV.LIZ().LIZ().getFileProvider().LJ("ecommerce-im-video")));
                if (zIsChecked) {
                    ((ECommerceIMPreviewSavePermissionHelper) eCommerceIMPhotoPreviewActivity.n.getValue()).LIZ(new ALambdaS107S1000000_9(str, 2), new ALambdaS840S0100000_9(eCommerceIMPhotoPreviewActivity, 53));
                }
                String str2 = str;
                return GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), CollectionsKt__CollectionsJVMKt.listOf(new C431150Gog(str2, FileAdapterUtils.LJFF(str2), "image", "")));
            }
        }).continueWith(new AContinuationS658S0100000_2(eCommerceIMPhotoPreviewActivity, 1), Task.UI_THREAD_EXECUTOR);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.i.edi.ECommerceIMPhotoPreviewActivity$onCreate$3", "com_ss_android_ugc_aweme_ecommerce_im_edit_ECommerceIMPhotoPreviewActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        Context context = ((OpenControlBottomDialog) aCListenerS29S1100000_2.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iBaseBrowserService.buildFullScreenWebPage(context, aCListenerS29S1100000_2.s0).jump();
        Button button = ((OpenControlBottomDialog) aCListenerS29S1100000_2.l1).getButton();
        if (button != null) {
            button.performClick();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.di.con7.OpenControlBottomDialog$applyDataChange$1$1", "com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog$applyDataChange$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        Object systemService;
        ((NotificationMoreDialog) aCListenerS29S1100000_2.l1).dismiss();
        Context context = ((NotificationMoreDialog) aCListenerS29S1100000_2.l1).getContext();
        String simpleName = null;
        if (context != null) {
            systemService = context.getSystemService("clipboard");
        } else {
            systemService = null;
        }
        try {
            TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) systemService, TokenCert.Companion.with("bpea-notice_copy_text"), ClipData.newPlainText("", aCListenerS29S1100000_2.s0));
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.mor.NotificationMoreDialog$initCopy$1", "com_ss_android_ugc_aweme_notification_general_more_NotificationMoreDialog$initCopy$1__onClick$___twin___", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        String strValueOf = String.valueOf(((NotificationMoreDialog) aCListenerS29S1100000_2.l1).type);
        NotificationMoreDialog notificationMoreDialog = (NotificationMoreDialog) aCListenerS29S1100000_2.l1;
        C1867610yai.LIZLLL(strValueOf, notificationMoreDialog.name, "copy", notificationMoreDialog.subType, notificationMoreDialog.subTypeName);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.no.gen.mor.NotificationMoreDialog$initCopy$1", "com_ss_android_ugc_aweme_notification_general_more_NotificationMoreDialog$initCopy$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_color_blindtest_mode_setting", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", ProfileManager.VERSION)), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onClickColorTestLink", "()V", "0");
        SmartRouter.buildRoute((ColorCorrectionSettingActivity) aCListenerS29S1100000_2.l1, aCListenerS29S1100000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.cs.ColorCorrectionSettingActivity$initExtraViews$1", "com_ss_android_ugc_aweme_setting_ui_csr_ColorCorrectionSettingActivity$initExtraViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        Lazy lazy = LiveXtabMoreFooterUtils.LIZ;
        Context context = ((C1433405cX) aCListenerS29S1100000_2.l1).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LiveXtabMoreFooterUtils.LIZ(context, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_merge", aCListenerS29S1100000_2.s0), TuplesKt.to("enter_method", "card_cover_more"), TuplesKt.to("action_type", "click")));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.sky.LiveXtabMoreFooterViewHolder$1", "com_ss_android_ugc_aweme_xtab_skylight_LiveXtabMoreFooterViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        aCListenerS29S1100000_2.getClass();
        String simpleName = null;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            IComplianceBusinessService iComplianceBusinessServiceBusinessService = ComplianceServiceProvider.businessService();
            Context context = ((Fragment) aCListenerS29S1100000_2.l1).getContext();
            Intrinsics.checkNotNull(context);
            iComplianceBusinessServiceBusinessService.showExitGuestModeDialog(context);
        } else {
            AccountProxyService.showLogin(((Fragment) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0, "search_freq_control", null, new AccountProxyService.OnLoginCallback() { // from class: X.05jI
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    if (AccountProxyService.userService().isLogin()) {
                        EventBusWrapper.post(new C1475205jH());
                    }
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sta12.StatusViewFactory$getLoginNeed$loginStatus$1", "com_ss_android_ugc_aweme_discover_ui_status_StatusViewFactory$getLoginNeed$loginStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((BannedTipsDialog) aCListenerS29S1100000_2.l1).dismiss();
        HashMap map = new HashMap();
        map.put("ban_type", aCListenerS29S1100000_2.s0);
        map.put("click_position", "ok");
        C2359291HGy.LIZLLL().sendLog("audience_ban_feature_disable_popup_click", map, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ut.RevLinkBannedUtil$handleBanned$bannedTipsDialog$1$2", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_utils_RevLinkBannedUtil$handleBanned$bannedTipsDialog$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        ((BannedTipsDialog) aCListenerS29S1100000_2.l1).dismiss();
        HashMap map = new HashMap();
        map.put("ban_type", aCListenerS29S1100000_2.s0);
        map.put("click_position", "ok");
        MiddlewareLiveLogger.inst().sendLog("audience_ban_feature_disable_popup_click", map, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.LinkBannedUtil$handleBanned$bannedTipsDialog$1$2", "com_bytedance_android_live_liveinteract_utils_LinkBannedUtil$handleBanned$bannedTipsDialog$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        aCListenerS29S1100000_2.getClass();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "poi_choose_page");
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("more_info_click", mapBuilder);
        SmartRouter.buildRoute(((DmtTextView) aCListenerS29S1100000_2.l1).getContext(), aCListenerS29S1100000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.loc2.PoiSearchGuideAdapterSuper$PoiSearchGuideViewHolder$showError2$1$1", "com_ss_android_ugc_aweme_poi_search_location_PoiSearchGuideAdapterSuper$PoiSearchGuideViewHolder$showError2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        String simpleName;
        if (SmartRouter.canOpen(aCListenerS29S1100000_2.s0)) {
            SmartRouter.buildRoute(view.getContext(), aCListenerS29S1100000_2.s0).open();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click tag, error schema: ");
            sb.append(aCListenerS29S1100000_2.s0);
            C1322560kPb.LIZJ(StringBuilderCache.release(sb), true);
        }
        C05I1 c05i1 = (C05I1) aCListenerS29S1100000_2.l1;
        c05i1.getClass();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", c05i1.a);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("content_preference_label_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.videofrompreference.tag.PreferenceTagView", "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.videofrompreference.tag.PreferenceTagView", "mobPreferenceTagClick", "()V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS29S1100000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.vid209.tag.PreferenceTagView$getPreferenceTagOnclickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_videofrompreference_tag_PreferenceTagView$getPreferenceTagOnclickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS29S1100000_2 aCListenerS29S1100000_2, View view) {
        aCListenerS29S1100000_2.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        String str = aCListenerS29S1100000_2.s0;
        final LinkDistributeSettingDialog linkDistributeSettingDialog = (LinkDistributeSettingDialog) aCListenerS29S1100000_2.l1;
        LinkDistributionHelpDialog linkDistributionHelpDialog = new LinkDistributionHelpDialog(str, new InterfaceC13349054e() { // from class: X.054d
            @Override // X.InterfaceC13349054e
            public final void onBackPressed() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkDistributeSettingDialog);
            }
        });
        ((LinkDistributeSettingDialog) aCListenerS29S1100000_2.l1).dismiss();
        C13472058x c13472058x = LiveDialogFragment.Companion;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(((LinkDistributeSettingDialog) aCListenerS29S1100000_2.l1).getContext());
        c13472058x.getClass();
        C13472058x.LIZ(fragmentActivityLIZIZ, linkDistributionHelpDialog);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS29S1100000_2.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.w.w.LinkDistributeSettingDialog$initHeader$1$2$1", "com_bytedance_android_live_liveinteract_widget_widget_LinkDistributeSettingDialog$initHeader$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS29S1100000_2(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
