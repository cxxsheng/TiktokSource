package Y;

import X.AbstractC19782212Lh;
import X.AbstractC19801112So;
import X.AnonymousClass1204;
import X.AnonymousClass1208;
import X.AnonymousClass1258;
import X.C0A9T;
import X.C0WPQ;
import X.C0XNL;
import X.C11WU;
import X.C120J;
import X.C120K;
import X.C120P;
import X.C124W;
import X.C12QW;
import X.C1627510sLS;
import X.C183P;
import X.C19545211Sd;
import X.C19591511eA;
import X.C19591611eB;
import X.C19602411fv;
import X.C19625611jf;
import X.C19666211qD;
import X.C19707811wv;
import X.C19708011wx;
import X.C19708311x0;
import X.C197349123c;
import X.C19758012Bz;
import X.C19762912Dw;
import X.C19827612b9;
import X.C2542509r2;
import X.C826900WPd;
import X.InterfaceC19530911Mq;
import X.InterfaceC197314121t;
import X.InterfaceC197421125w;
import X.InterfaceC2251081Cwx;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailBarViewHolder;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.edit.help.CommentRouterHelper;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstaller;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2;
import com.bytedance.android.gamecp.business.props.AccountInputDialog;
import com.bytedance.android.gamecp.business.props.AddNewUserConfirmDialog;
import com.bytedance.android.gamecp.business.props.PropAccountListDialog;
import com.bytedance.android.gamecp.business.props.PropDetailPresenter;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.download.addownload.compliance.AdLpAppInfoDialog;
import com.bytedance.android.gamecp.download.addownload.compliance.AppDetailInfoActivity;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.float_view.CloudGameExitDownloadDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLoadingProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAppInstallHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager;
import com.ss.android.ugc.aweme.hamlet.impl.test.ResCacheActivity;
import com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog;
import com.ss.android.ugc.aweme.invite.util.FamiliarInviteShareHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import com.ss.android.ugc.aweme.update.UpdateActivity;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS120S1200000_39;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ACListenerS76S0100000_39 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$23(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ((AdLpAppInfoDialog) aCListenerS76S0100000_39.l0).lambda$initView$3(view);
    }

    public static final void onClick$24(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ((AdLpAppInfoDialog) aCListenerS76S0100000_39.l0).lambda$initView$4(view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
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
        }
    }

    public ACListenerS76S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$25(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        AppDetailInfoActivity appDetailInfoActivity = (AppDetailInfoActivity) aCListenerS76S0100000_39.l0;
        C11WU.LIZIZ("lp_app_detail_click_close", appDetailInfoActivity.g);
        appDetailInfoActivity.finish();
    }

    public static final void onClick$0(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$0(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$1(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$1(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$10(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$10(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$11(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$11(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$12(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$12(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$13(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) throws JSONException, NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$13(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$14(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$14(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$15(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$15(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$16(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$16(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$17(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$17(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$18(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$18(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$19(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$19(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$2(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$2(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$20(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$20(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$21(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$21(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$22(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$22(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$3(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$3(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$4(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$4(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$5(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$5(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$6(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$6(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$7(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$7(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$8(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$8(aCListenerS76S0100000_39, view);
        }
    }

    public static final void onClick$9(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS76S0100000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS76S0100000_39.class.getName());
            LIZ$9(aCListenerS76S0100000_39, view);
        }
    }

    public static void LIZ$15(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String simpleName;
        InterfaceC197421125w interfaceC197421125w;
        C124W c124wLIZJ;
        AnonymousClass1258 dialogMiddleWire = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getDialogMiddleWire();
        if (dialogMiddleWire != null && (interfaceC197421125w = dialogMiddleWire.LIZ) != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLI("download_window", "cancel");
        }
        ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.CloudGameExitDownloadDialog$onViewCreated$2$1", "com_bytedance_gamecp_cloudgame_impl_float_view_CloudGameExitDownloadDialog$onViewCreated$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        FragmentManager fragmentManager;
        String str;
        C2542509r2 c2542509r2;
        GamePromoteCommentDetailBarViewHolder gamePromoteCommentDetailBarViewHolder = (GamePromoteCommentDetailBarViewHolder) aCListenerS76S0100000_39.l0;
        gamePromoteCommentDetailBarViewHolder.getClass();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        String str2 = null;
        GamecpTracker.LIZ.LJIIL(gamePromoteCommentDetailBarViewHolder.c, GPTrackAction.CLICK, MapsKt__MapsKt.mapOf(TuplesKt.to("button", UGCMonitor.EVENT_COMMENT), TuplesKt.to("entry", "promote_detail_main")), new HashMap(), false, 0.0f);
        GamePromoteCommentViewModel gamePromoteCommentViewModel = gamePromoteCommentDetailBarViewHolder.f;
        String simpleName = null;
        if (gamePromoteCommentViewModel != null) {
            fragmentManager = gamePromoteCommentViewModel.k;
        } else {
            fragmentManager = null;
        }
        if (!CommentRouterHelper.LIZLLL(gamePromoteCommentDetailBarViewHolder.itemView.getContext())) {
            ALambdaS564S0200000_39 aLambdaS564S0200000_39 = new ALambdaS564S0200000_39(gamePromoteCommentDetailBarViewHolder, fragmentManager, 10);
            GamePromoteCommentViewModel gamePromoteCommentViewModel2 = gamePromoteCommentDetailBarViewHolder.f;
            if (gamePromoteCommentViewModel2 != null && (c2542509r2 = gamePromoteCommentViewModel2.B) != null) {
                str = c2542509r2.a;
            } else {
                str = null;
                if (gamePromoteCommentViewModel2 != null) {
                }
                Context context = gamePromoteCommentDetailBarViewHolder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                CommentRouterHelper.LIZJ(context, str, str2, aLambdaS564S0200000_39);
            }
            C2542509r2 c2542509r22 = gamePromoteCommentViewModel2.B;
            if (c2542509r22 != null) {
                str2 = c2542509r22.b;
            }
            Context context2 = gamePromoteCommentDetailBarViewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            CommentRouterHelper.LIZJ(context2, str, str2, aLambdaS564S0200000_39);
        }
        Function2<String, String, Unit> function2 = ((GamePromoteCommentDetailBarViewHolder) aCListenerS76S0100000_39.l0).a;
        if (function2 != null) {
            function2.invoke("otherclick", "landing_page_new_comment_detail_comment");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.ada.GamePromoteCommentDetailBarViewHolder$enableInputButton$1", "com_bytedance_android_gamecp_business_comment_adapter_GamePromoteCommentDetailBarViewHolder$enableInputButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String pkgName;
        String simpleName;
        aCListenerS76S0100000_39.getClass();
        ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
        CustomInstallInfo customInstallInfo = ((C19591611eB) aCListenerS76S0100000_39.l0).c;
        if (customInstallInfo == null || (pkgName = customInstallInfo.getPkgName()) == null) {
            pkgName = "";
        }
        Intent intent = CustomInstaller.LIZ.get(pkgName);
        if (intent == null) {
            ((C19591611eB) aCListenerS76S0100000_39.l0).BV("retry_btn", "intent = null");
            ToastUtil.LIZIZ("出问题啦，请重试", 0);
            FragmentActivity activity = ((C19591611eB) aCListenerS76S0100000_39.l0).getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            try {
                IDownloadAppInstallHandler appInstallHandler = AppDownloader.getInstance().getAppInstallHandler();
                if (appInstallHandler != null) {
                    ((C19591611eB) aCListenerS76S0100000_39.l0).BV("retry_btn", "appInstallHandler start");
                    appInstallHandler.startActivity(((C19591611eB) aCListenerS76S0100000_39.l0).getContext(), intent);
                } else {
                    ((C19591611eB) aCListenerS76S0100000_39.l0).BV("retry_btn", "context start");
                    Context context = ((C19591611eB) aCListenerS76S0100000_39.l0).getContext();
                    if (context != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.fra.CustomInstallFailFragment$initView$2", "com_bytedance_android_gamecp_business_download_custommade_fragment_CustomInstallFailFragment$initView$2__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
            FragmentActivity activity2 = ((C19591611eB) aCListenerS76S0100000_39.l0).getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.fra.CustomInstallFailFragment$initView$2", "com_bytedance_android_gamecp_business_download_custommade_fragment_CustomInstallFailFragment$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$10(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        List<GameFeedTabInfo> list;
        String str;
        aCListenerS76S0100000_39.getClass();
        if (!C0WPQ.LIZIZ(view.getId())) {
            FrameLayout frameLayout = ((GameStrategyTabWidgetV4) aCListenerS76S0100000_39.l0).s;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            C19708011wx c19708011wx = (C19708011wx) ((GameStrategyTabWidgetV4) aCListenerS76S0100000_39.l0).props();
            GameStrategyTabWidgetV4 gameStrategyTabWidgetV4 = (GameStrategyTabWidgetV4) aCListenerS76S0100000_39.l0;
            PureWidget<C19708311x0> pureWidget = gameStrategyTabWidgetV4.u;
            if (pureWidget != null) {
                Integer num = null;
                if (c19708011wx != null) {
                    list = c19708011wx.LJIILJJIL;
                    str = c19708011wx.LJIILLIIL;
                } else {
                    list = null;
                    str = null;
                }
                Integer numValueOf = Integer.valueOf(gameStrategyTabWidgetV4.Ch());
                if (c19708011wx != null) {
                    num = c19708011wx.LJIILIIL;
                }
                pureWidget.update(new C19708311x0(list, str, numValueOf, num));
            }
            PureWidget<C19708311x0> pureWidget2 = ((GameStrategyTabWidgetV4) aCListenerS76S0100000_39.l0).u;
            if (pureWidget2 != null) {
                pureWidget2.Lg();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS76S0100000_39.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.pag.GameStrategyTabWidgetV4$initStrategyTabRecyclerView$6", "com_bytedance_android_gamecp_gamecpstrategy_impl_strategy_page_GameStrategyTabWidgetV4$initStrategyTabRecyclerView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String simpleName;
        InterfaceC197421125w interfaceC197421125w;
        C124W c124wLIZJ;
        AnonymousClass1258 dialogMiddleWire = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getDialogMiddleWire();
        if (dialogMiddleWire != null && (interfaceC197421125w = dialogMiddleWire.LIZ) != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLI("download_window", "quit");
        }
        InterfaceC197314121t action = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getAction();
        if (action != null) {
            action.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.CloudGameExitDownloadDialog$onViewCreated$1", "com_bytedance_gamecp_cloudgame_impl_float_view_CloudGameExitDownloadDialog$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String simpleName;
        CGRuntimeProvider cGRuntimeProvider;
        CGMapJumpEditorTool cGMapJumpEditorTool;
        C124W c124w;
        C19758012Bz c19758012Bz = ((CGLoadingProvider) aCListenerS76S0100000_39.l0).a;
        if (c19758012Bz != null && (c124w = (C124W) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null) {
            c124w.j.LIZ.LJL("livesdk_cg_start_upload_video_click", MapsKt__MapsKt.emptyMap());
        }
        C19758012Bz c19758012Bz2 = ((CGLoadingProvider) aCListenerS76S0100000_39.l0).a;
        if (c19758012Bz2 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (cGMapJumpEditorTool = cGRuntimeProvider.LJJIJL().LJIILLIIL) != null) {
            cGMapJumpEditorTool.LJIJJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.CGLoadingProvider$showMapUploadViewIfNeed$1$1", "com_bytedance_gamecp_cloudgame_impl_providerv2_CGLoadingProvider$showMapUploadViewIfNeed$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String str;
        String str2;
        String str3;
        aCListenerS76S0100000_39.getClass();
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setIsEnableV3Event(true);
        HashMap<String, String> map = ((DownloadAppDialog) aCListenerS76S0100000_39.l0).extraParams;
        String simpleName = null;
        if (map != null) {
            str = map.get("refer");
        } else {
            str = null;
        }
        builder.setRefer(str);
        HashMap<String, String> map2 = ((DownloadAppDialog) aCListenerS76S0100000_39.l0).extraParams;
        if (map2 != null) {
            str2 = map2.get("tag");
        } else {
            str2 = null;
        }
        builder.setClickButtonTag(str2);
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"author_id\":\"");
            HashMap<String, String> map3 = ((DownloadAppDialog) aCListenerS76S0100000_39.l0).extraParams;
            if (map3 != null) {
                str3 = map3.get("to_user_id");
            } else {
                str3 = null;
            }
            sb.append(str3);
            sb.append("\"}");
            builder.setParamsJson(new JSONObject(StringBuilderCache.release(sb)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.pr.DownloadAppDialog$initDownloadButton$1", "com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog$initDownloadButton$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        TTDownloader tTDownloaderInst = TTDownloader.inst(((DownloadAppDialog) aCListenerS76S0100000_39.l0).getContext());
        DownloadAppDialog downloadAppDialog = (DownloadAppDialog) aCListenerS76S0100000_39.l0;
        String str4 = downloadAppDialog.downloadUrl;
        long adId = downloadAppDialog.getAdId();
        AdDownloadEventConfig adDownloadEventConfigBuild = builder.build();
        AdDownloadController.Builder builder2 = new AdDownloadController.Builder();
        builder2.setCertId("69289730");
        tTDownloaderInst.action(str4, adId, 2, adDownloadEventConfigBuild, builder2.build());
        ((DownloadAppDialog) aCListenerS76S0100000_39.l0).mobOnclick();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS76S0100000_39.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.pr.DownloadAppDialog$initDownloadButton$1", "com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog$initDownloadButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        aCListenerS76S0100000_39.getClass();
        C19762912Dw c19762912Dw = C19762912Dw.LIZ;
        Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
        String path = HamletCacheManager.LJFF(HamletCacheManager.ResType.MEDIA).getPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hamlet_recording_");
        sb.append(System.currentTimeMillis());
        sb.append(".mp4");
        File file = new File(path, StringBuilderCache.release(sb));
        DebugPanelManager debugPanelManager = (DebugPanelManager) aCListenerS76S0100000_39.l0;
        String path2 = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        debugPanelManager.getClass();
        String simpleName = null;
        c19762912Dw.LJII(path2, debugPanelManager, null);
        debugPanelManager.LJIJI();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initView$5", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String strLIZJ;
        String simpleName;
        aCListenerS76S0100000_39.getClass();
        AlertDialog.Builder builder = new AlertDialog.Builder((ResCacheActivity) aCListenerS76S0100000_39.l0);
        Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
        HamletCacheManager.ResType type = HamletCacheManager.ResType.SAR;
        Intrinsics.checkNotNullParameter(type, "type");
        HamletCacheManager.LJI();
        AbstractC19801112So abstractC19801112So = (AbstractC19801112So) ((LinkedHashMap) HamletCacheManager.LIZ).get(type);
        if (abstractC19801112So != null) {
            strLIZJ = C12QW.LIZJ(abstractC19801112So.LJFF());
        } else {
            strLIZJ = "";
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder.setMessage(strLIZJ).setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: X.12Nf
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.ResCacheActivity$onCreate$5", "com_ss_android_ugc_aweme_hamlet_impl_test_ResCacheActivity$onCreate$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String simpleName;
        aCListenerS76S0100000_39.getClass();
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            FamiliarInviteDialog familiarInviteDialog = (FamiliarInviteDialog) aCListenerS76S0100000_39.l0;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            familiarInviteService.LJ(context, FamiliarInviteShareHelper.LIZ(familiarInviteDialog.config));
        }
        ((FamiliarInviteDialog) aCListenerS76S0100000_39.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.di.FamiliarInviteDialog$tryShowEmptyLayout$1$emptyView$1$1", "com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteDialog$tryShowEmptyLayout$1$emptyView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String simpleName;
        aCListenerS76S0100000_39.getClass();
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            C19827612b9 c19827612b9 = (C19827612b9) aCListenerS76S0100000_39.l0;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            familiarInviteService.LJ(context, FamiliarInviteShareHelper.LIZ(c19827612b9.a));
        }
        Function0<? extends Object> function0 = ((C19827612b9) aCListenerS76S0100000_39.l0).f;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.vh.ItemShareViewHolder$bind$1$1", "com_ss_android_ugc_aweme_invite_vh_ItemShareViewHolder$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        C120J c120j = ((UpdateActivity) aCListenerS76S0100000_39.l0).d;
        if (c120j != null) {
            c120j.LIZLLL();
        }
        UpdateActivity updateActivity = (UpdateActivity) aCListenerS76S0100000_39.l0;
        String simpleName = null;
        updateActivity.d = null;
        UpdateHelper updateHelper = updateActivity.b;
        synchronized (updateHelper.LJJIJIL) {
            C120K c120k = updateHelper.LJJIJLIJ;
            if (c120k != null) {
                c120k.u = true;
            }
            C120P c120p = updateHelper.LJJIJL;
            if (c120p != null) {
                c120p.w = true;
                c120p.x.LIZJ = true;
            }
            AnonymousClass1204 anonymousClass1204 = updateHelper.LJ;
            if (anonymousClass1204 != null) {
                anonymousClass1204.sendEmptyMessage(13);
            }
        }
        ((UpdateActivity) aCListenerS76S0100000_39.l0).finish();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.UpdateActivity$4", "com_ss_android_ugc_aweme_update_UpdateActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        aCListenerS76S0100000_39.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(GamePromoteCommentViewModel.class);
        String simpleName = null;
        if (!(c1627510sLSLJFF instanceof GamePromoteCommentViewModel)) {
            c1627510sLSLJFF = null;
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel = (GamePromoteCommentViewModel) c1627510sLSLJFF;
        if (gamePromoteCommentViewModel != null) {
            gamePromoteCommentViewModel.G = "promote_detail_game_rating";
        }
        ((AudienceGameDetailInfoWidget) aCListenerS76S0100000_39.l0).obtainStore().Yk1(C19625611jf.LIZ(), new C19666211qD("tab_comment"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.basicinfo.AudienceGameDetailInfoWidget$updateGameCommentSummary$1$1", "com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_AudienceGameDetailInfoWidget$updateGameCommentSummary$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        aCListenerS76S0100000_39.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(GamePromoteCommentViewModel.class);
        String simpleName = null;
        if (!(c1627510sLSLJFF instanceof GamePromoteCommentViewModel)) {
            c1627510sLSLJFF = null;
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel = (GamePromoteCommentViewModel) c1627510sLSLJFF;
        if (gamePromoteCommentViewModel != null) {
            gamePromoteCommentViewModel.G = "promote_detail_game_rating";
        }
        ((AudienceGameDetailInfoWidgetV2) aCListenerS76S0100000_39.l0).obtainStore().Yk1(C19625611jf.LIZ(), new C19666211qD("tab_comment"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.basicinfo.AudienceGameDetailInfoWidgetV2$updateGameCommentSummary$1$1", "com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_AudienceGameDetailInfoWidgetV2$updateGameCommentSummary$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String guid;
        String str;
        Disposable disposableSubscribe;
        Editable text;
        EditText editText = ((AccountInputDialog) aCListenerS76S0100000_39.l0).inputEt;
        String simpleName = null;
        try {
            if (editText != null && (text = editText.getText()) != null) {
                guid = text.toString();
                if (guid == null || guid.length() != 0) {
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS76S0100000_39.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            }
            guid = null;
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.pro24.AccountInputDialog$initView$3", "com_bytedance_android_gamecp_business_props_AccountInputDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        PropDetailPresenter propDetailPresenter = ((AccountInputDialog) aCListenerS76S0100000_39.l0).mPresenter;
        Intrinsics.checkNotNull(guid);
        List<C0A9T> list = ((AccountInputDialog) aCListenerS76S0100000_39.l0).accountList;
        propDetailPresenter.getClass();
        Intrinsics.checkNotNullParameter(guid, "guid");
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
        PropDetailInfo propDetailInfo = propDetailPresenter.LJIIIIZZ;
        if (propDetailInfo != null) {
            str = propDetailInfo.a;
        } else {
            str = null;
        }
        Observable<AbstractC19782212Lh<QueryGameAccountInfo>> observableObserveOn = gamePromoteApi.queryAccountInfo(str, guid).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS120S1200000_39((List) list, (List<C0A9T>) propDetailPresenter, (PropDetailPresenter) guid, (String) 7), 66), new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(propDetailPresenter, guid, 9), 66))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, propDetailPresenter.LIZLLL);
        }
    }

    public static void LIZ$8(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        PropDetailInfo propDetailInfo;
        aCListenerS76S0100000_39.getClass();
        Context mContext = ((PropAccountListDialog) aCListenerS76S0100000_39.l0).getMContext();
        PropAccountListDialog propAccountListDialog = (PropAccountListDialog) aCListenerS76S0100000_39.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AddNewUserConfirmDialog(mContext, propAccountListDialog.isPortrait, propAccountListDialog.mPresenter, propAccountListDialog.inputDialog, propAccountListDialog.params));
        PropAccountListDialog propAccountListDialog2 = (PropAccountListDialog) aCListenerS76S0100000_39.l0;
        PropDetailPresenter propDetailPresenter = propAccountListDialog2.mPresenter;
        String simpleName = null;
        if (propDetailPresenter != null) {
            propDetailInfo = propDetailPresenter.LJIIIIZZ;
        } else {
            propDetailInfo = null;
        }
        Map<String, Object> params = propAccountListDialog2.params;
        Intrinsics.checkNotNullParameter(params, "params");
        C19602411fv.LIZIZ(false, GamePromoteTrack.LJII(), "livesdk_gcom_user_add_new_game_role", GamePromoteTrack.LJIIIIZZ(propDetailInfo, params), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.pro24.PropAccountListDialog$initView$1", "com_bytedance_android_gamecp_business_props_PropAccountListDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$9(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        List<GameFeedTabInfo> list;
        String str;
        aCListenerS76S0100000_39.getClass();
        if (!C0WPQ.LIZIZ(view.getId())) {
            C19708011wx c19708011wx = (C19708011wx) ((C19707811wv) aCListenerS76S0100000_39.l0).props();
            C19707811wv c19707811wv = (C19707811wv) aCListenerS76S0100000_39.l0;
            PureWidget<C19708311x0> pureWidget = c19707811wv.s;
            if (pureWidget != null) {
                Integer num = null;
                if (c19708011wx != null) {
                    list = c19708011wx.LJIILJJIL;
                    str = c19708011wx.LJIILLIIL;
                } else {
                    list = null;
                    str = null;
                }
                Integer numValueOf = Integer.valueOf(c19707811wv.Ch());
                if (c19708011wx != null) {
                    num = c19708011wx.LJIILIIL;
                }
                pureWidget.update(new C19708311x0(list, str, numValueOf, num));
            }
            PureWidget<C19708311x0> pureWidget2 = ((C19707811wv) aCListenerS76S0100000_39.l0).s;
            if (pureWidget2 != null) {
                pureWidget2.Lg();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS76S0100000_39.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.pag.GameStrategyTabWidget$initStrategyTabRecyclerView$6", "com_bytedance_android_gamecp_gamecpstrategy_impl_strategy_page_GameStrategyTabWidget$initStrategyTabRecyclerView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$11(Y.ACListenerS76S0100000_39 r22, android.view.View r23) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS76S0100000_39.LIZ$11(Y.ACListenerS76S0100000_39, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$12(Y.ACListenerS76S0100000_39 r22, android.view.View r23) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS76S0100000_39.LIZ$12(Y.ACListenerS76S0100000_39, android.view.View):void");
    }

    public static void LIZ$13(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) throws JSONException, NumberFormatException {
        String str;
        Integer numValueOf;
        InterfaceC197421125w interfaceC197421125w;
        C124W c124wLIZJ;
        Integer numValueOf2;
        aCListenerS76S0100000_39.getClass();
        AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
        DownloadProvider downloadProvider = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getDownloadProvider();
        if (downloadProvider == null || (str = downloadProvider.n.LIZ) == null) {
            str = "";
        }
        C19545211Sd c19545211SdLIZIZ = DownloadListManager.LIZIZ(str);
        String simpleName = null;
        if (c19545211SdLIZIZ != null) {
            numValueOf = Integer.valueOf(c19545211SdLIZIZ.LJJZZIII);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() != 0) {
            if (numValueOf.intValue() == 2) {
                ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f113501), 0);
                DownloadProvider downloadProvider2 = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getDownloadProvider();
                if (downloadProvider2 != null) {
                    DownloadProvider.LJJLIIIIJ(downloadProvider2, ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getContext(), ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).downloadInfo);
                }
            } else if (numValueOf.intValue() == 3) {
                DownloadProvider.r = true;
                DownloadProvider downloadProvider3 = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getDownloadProvider();
                if (downloadProvider3 != null) {
                    DownloadProvider.LJJLIIIIJ(downloadProvider3, ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getContext(), ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).downloadInfo);
                }
            } else if (numValueOf.intValue() == 1) {
                ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11349a), 0);
            } else {
                DownloadProvider downloadProvider4 = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getDownloadProvider();
                if (downloadProvider4 != null) {
                    DownloadProvider.LJJLIIIIJ(downloadProvider4, ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getContext(), ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).downloadInfo);
                }
            }
        } else {
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f113501), 0);
            DownloadProvider downloadProvider5 = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getDownloadProvider();
            if (downloadProvider5 != null) {
                DownloadProvider.LJJLIIIIJ(downloadProvider5, ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getContext(), ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).downloadInfo);
            }
        }
        AnonymousClass1258 dialogMiddleWire = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getDialogMiddleWire();
        if (dialogMiddleWire != null && (interfaceC197421125w = dialogMiddleWire.LIZ) != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            CloudGameExitDownloadDialog cloudGameExitDownloadDialog = (CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0;
            if (c19545211SdLIZIZ != null) {
                numValueOf2 = Integer.valueOf(c19545211SdLIZIZ.LJJZZIII);
            } else {
                numValueOf2 = null;
            }
            cloudGameExitDownloadDialog.getTrackStatus(numValueOf2);
            c124wLIZJ.LJLI("download_window", "download");
        }
        InterfaceC197314121t action = ((CloudGameExitDownloadDialog) aCListenerS76S0100000_39.l0).getAction();
        if (action != null) {
            action.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS76S0100000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.CloudGameExitDownloadDialog$initForDownload$1", "com_bytedance_gamecp_cloudgame_impl_float_view_CloudGameExitDownloadDialog$initForDownload$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS76S0100000_39 aCListenerS76S0100000_39, View view) {
        String pkgName;
        String simpleName;
        String routeOutCertData;
        Object obj;
        Unit unit;
        String str;
        CustomInstallInfo customInstallInfo = ((C19591511eA) aCListenerS76S0100000_39.l0).c;
        if (customInstallInfo != null) {
            pkgName = customInstallInfo.getPkgName();
        } else {
            pkgName = null;
        }
        if (!TextUtils.isEmpty(pkgName) && ((C19591511eA) aCListenerS76S0100000_39.l0).getContext() != null) {
            PackageManager packageManager = ((C19591511eA) aCListenerS76S0100000_39.l0).requireContext().getPackageManager();
            Intrinsics.checkNotNull(pkgName);
            Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(packageManager, pkgName);
            if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
                ((C19591511eA) aCListenerS76S0100000_39.l0).BV("open_btn", "launch intent not found");
                ToastUtil.LIZIZ("出问题啦，请到桌面手动打开游戏", 0);
                FragmentActivity activity = ((C19591511eA) aCListenerS76S0100000_39.l0).getActivity();
                if (activity != null) {
                    activity.finish();
                }
                simpleName = null;
            } else {
                ((C19591511eA) aCListenerS76S0100000_39.l0).BV("open_btn", "open");
                C19591511eA c19591511eA = (C19591511eA) aCListenerS76S0100000_39.l0;
                c19591511eA.getClass();
                InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
                CustomInstallInfo customInstallInfo2 = c19591511eA.c;
                if (customInstallInfo2 != null) {
                    routeOutCertData = customInstallInfo2.getRouteOutCertData();
                } else {
                    routeOutCertData = null;
                }
                Map<String, Object> mapLJIJI = hostRouteOutCertDataService.LJIJI(routeOutCertData, "open_game");
                if (mapLJIJI == null) {
                    obj = null;
                } else {
                    try {
                        obj = mapLJIJI.get("location");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.fra.bas96", "notifyRouteOutCertDataOpenGame", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if ((obj instanceof String) && (str = (String) obj) != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("previous_page", jSONObject.optString("current_page"));
                    jSONObject2.put("previous_module", jSONObject.optString("current_module"));
                    mapLJIJI.put("route", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("install_success");
                    sb.append("_page");
                    jSONObject3.put("current_page", StringBuilderCache.release(sb));
                    mapLJIJI.put("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("install_success");
                    sb2.append("_page");
                    mapLJIJI.put("page", StringBuilderCache.release(sb2));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.do.cus.fra.bas96", "notifyRouteOutCertDataOpenGame", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                simpleName = null;
                hostRouteOutCertDataService.LJIJ(mapLJIJI, null);
                intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
                ((C19591511eA) aCListenerS76S0100000_39.l0).startActivity(intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                FragmentActivity activity2 = ((C19591511eA) aCListenerS76S0100000_39.l0).getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
            }
        } else {
            simpleName = null;
            ((C19591511eA) aCListenerS76S0100000_39.l0).BV("open_btn", "pkgName empty");
            ToastUtil.LIZIZ("出问题啦，请到桌面手动打开游戏", 0);
            FragmentActivity activity3 = ((C19591511eA) aCListenerS76S0100000_39.l0).getActivity();
            if (activity3 != null) {
                activity3.finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS76S0100000_39.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.fra.CustomInstallSuccessFragment$initView$2", "com_bytedance_android_gamecp_business_download_custommade_fragment_CustomInstallSuccessFragment$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS76S0100000_39 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS76S0100000_39.LIZ$6(Y.ACListenerS76S0100000_39, android.view.View):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS76S0100000_39 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS76S0100000_39.LIZ$3(Y.ACListenerS76S0100000_39, android.view.View):void");
    }
}
