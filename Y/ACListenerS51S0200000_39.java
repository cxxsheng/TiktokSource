package Y;

import X.C0A9T;
import X.C0WPQ;
import X.C0XNL;
import X.C126B;
import X.C126C;
import X.C12F1;
import X.C12V0;
import X.C1753206n1;
import X.C192211101m;
import X.C19548911To;
import X.C19549011Tp;
import X.C19592211eH;
import X.C19614011hn;
import X.C19619511ig;
import X.C19622411j9;
import X.C19622511jA;
import X.C19624311jS;
import X.C19626611jp;
import X.C19626811jr;
import X.C19634111l2;
import X.C19634211l3;
import X.C19640611m5;
import X.C19691511uI;
import X.C19691811uL;
import X.C197316121v;
import X.C197323122c;
import X.C197347123a;
import X.C19758012Bz;
import X.C19766412Ff;
import X.C19768612Gb;
import X.C19787312Ng;
import X.C19787612Nj;
import X.C21400218iD;
import X.C2535109pq;
import X.C826900WPd;
import X.C963810b4y;
import X.InterfaceC197322122b;
import X.InterfaceC197466127p;
import X.InterfaceC19787812Nl;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.gamedetail.base.model.GroupJoinStatus;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5;
import com.bytedance.android.gamecp.business.gamedetail.component.fansgroup.AudiencePlayGroupWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLaunchButtonWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLauncher;
import com.bytedance.android.gamecp.business.gamedetail.component.securityinfo.GameDetailSecurityInfoWidget;
import com.bytedance.android.gamecp.business.props.PropDetailDialog;
import com.bytedance.android.gamecp.business.props.PropDetailPresenter;
import com.bytedance.android.gamecp.business.props.info.GamePropInfo;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.activity.CGLynxActivity;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameSimpleDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGAlbumSaveProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameTimeOverNativeMask;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.HamletServiceImpl;
import com.ss.android.ugc.aweme.hamlet.impl.test.ResCacheActivity;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ui.AboutActivity;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public class ACListenerS51S0200000_39 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onClick$15(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        C19787312Ng c19787312Ng = (C19787312Ng) aCListenerS51S0200000_39.l0;
        C19787612Nj c19787612Nj = (C19787612Nj) aCListenerS51S0200000_39.l1;
        InterfaceC19787812Nl interfaceC19787812Nl = c19787312Ng.c;
        if (interfaceC19787812Nl != null) {
            interfaceC19787812Nl.LIZ(c19787612Nj);
        }
    }

    public static final void onClick$0(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$0(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$1(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$1(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$10(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$10(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$11(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$11(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$12(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$12(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$13(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$13(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$2(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$2(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$3(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$3(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$4(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$4(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$5(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$5(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$6(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$6(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$7(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$7(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$8(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$8(aCListenerS51S0200000_39, view);
        }
    }

    public static final void onClick$9(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS51S0200000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S0200000_39.class.getName());
            LIZ$9(aCListenerS51S0200000_39, view);
        }
    }

    public static void LIZ$11(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        String simpleName;
        String str;
        C19766412Ff c19766412Ff = (C19766412Ff) aCListenerS51S0200000_39.l0;
        if (c19766412Ff != null && (str = c19766412Ff.LJIL) != null) {
            AdXPlayerGameTimeOverNativeMask adXPlayerGameTimeOverNativeMask = (AdXPlayerGameTimeOverNativeMask) aCListenerS51S0200000_39.l1;
            ((C19592211eH) C21400218iD.LJII()).LJFF(str, c19766412Ff.LIZJ, c19766412Ff.LJFF);
            adXPlayerGameTimeOverNativeMask.LIZIZ(str, "lp_app_dialog_click_permission");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerGameTimeOverNativeMask$bindData$2", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerGameTimeOverNativeMask$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        String simpleName;
        String str;
        C19766412Ff c19766412Ff = (C19766412Ff) aCListenerS51S0200000_39.l0;
        if (c19766412Ff != null && (str = c19766412Ff.LJJ) != null) {
            AdXPlayerGameTimeOverNativeMask adXPlayerGameTimeOverNativeMask = (AdXPlayerGameTimeOverNativeMask) aCListenerS51S0200000_39.l1;
            ((C19592211eH) C21400218iD.LJII()).LJII(str, c19766412Ff.LIZJ, c19766412Ff.LJFF);
            adXPlayerGameTimeOverNativeMask.LIZIZ(str, "lp_app_dialog_click_privacy");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerGameTimeOverNativeMask$bindData$3", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerGameTimeOverNativeMask$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$14(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        AboutActivity aboutActivity = (AboutActivity) aCListenerS51S0200000_39.l0;
        CommonItemView commonItemView = (CommonItemView) aCListenerS51S0200000_39.l1;
        aboutActivity.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (aboutActivity.p != null) {
                if (commonItemView.r) {
                    commonItemView.LJFF();
                    commonItemView.setRightText("");
                    C12V0.LIZIZ.onRedDotClick(C192211101m.LIZJ);
                }
                C12V0.LIZIZ.showUpdateDialog(aboutActivity.p, new C12F1() { // from class: X.12Ym
                    @Override // X.C12F1
                    public final String getSceneId() {
                        return "about_douyin";
                    }
                });
            } else {
                C12V0.LIZIZ.requestUpdateInfoAndShowDialog(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.setting.ui.UpdateCheckRequestHelperKt$checkUpdateRequest$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                }, new C12F1() { // from class: X.12Ym
                    @Override // X.C12F1
                    public final String getSceneId() {
                        return "about_douyin";
                    }
                }, new C19768612Gb(0));
            }
            TrackerAttributionWrapper.LIZLLL("version_update_click", "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "lambda$initUpdateView$5", "(Lcom/bytedance/ies/dmt/ui/common/views/CommonItemView;Landroid/view/View;)V", "0");
        }
    }

    public static void LIZ$0(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        EvaluationInfo evaluationInfo;
        int i;
        Long lValueOf;
        String str;
        CommentReplyDetail commentReplyDetail;
        CommentDetail commentDetail;
        CommentReplyListAdapter commentReplyListAdapter = (CommentReplyListAdapter) aCListenerS51S0200000_39.l0;
        int adapterPosition = ((GamePromoteCommentDetailViewHolder) aCListenerS51S0200000_39.l1).getAdapterPosition();
        ArrayList<CommentReplyDetail> arrayList = commentReplyListAdapter.c;
        String simpleName = null;
        if (arrayList != null && (commentReplyDetail = (CommentReplyDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList, adapterPosition)) != null && (commentDetail = commentReplyDetail.b) != null) {
            evaluationInfo = commentDetail.h;
        } else {
            evaluationInfo = null;
        }
        if (evaluationInfo != null && (evaluationInfo.k & 2) == 2) {
            i = 4;
        } else {
            i = 3;
        }
        Function8<? super Integer, ? super String, ? super Integer, ? super Integer, ? super String, ? super Long, ? super String, ? super String, Unit> function8 = commentReplyListAdapter.e;
        Integer numValueOf = Integer.valueOf(adapterPosition);
        if (evaluationInfo != null) {
            lValueOf = Long.valueOf(evaluationInfo.a);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        Integer numValueOf2 = Integer.valueOf(i);
        if (evaluationInfo != null) {
            str = evaluationInfo.f;
        } else {
            str = null;
        }
        function8.invoke(numValueOf, strValueOf, 1, numValueOf2, str, 0L, "", "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.ada.CommentReplyListAdapter$initCommentItem$1", "com_bytedance_android_gamecp_business_comment_adapter_CommentReplyListAdapter$initCommentItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        C197323122c c197323122c = (C197323122c) aCListenerS51S0200000_39.l0;
        C19758012Bz c19758012Bz = ((CGAlbumSaveProvider) aCListenerS51S0200000_39.l1).a;
        String simpleName = null;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            Integer num = c197323122c.LIZLLL;
            if (num != null) {
                int iIntValue = num.intValue();
                if (!c197323122c.LJ) {
                    Downloader.getInstance(context).cancel(iIntValue, true);
                    InterfaceC197322122b interfaceC197322122b = c197323122c.LJFF;
                    if (interfaceC197322122b != null) {
                        interfaceC197322122b.cancel();
                    }
                }
            }
        } else {
            c197323122c.getClass();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.CGAlbumSaveProvider$downloadMediaToAlbum$1", "com_bytedance_gamecp_cloudgame_impl_providerv2_CGAlbumSaveProvider$downloadMediaToAlbum$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        String simpleName;
        aCListenerS51S0200000_39.getClass();
        HamletServiceImpl.LIZLLL().LIZ();
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(((ResCacheActivity) aCListenerS51S0200000_39.l0).a, "click clearLRU");
        Button button = (Button) ((ResCacheActivity) aCListenerS51S0200000_39.l0).findViewById(R.id.cfx);
        ResCacheActivity resCacheActivity = (ResCacheActivity) aCListenerS51S0200000_39.l0;
        Intrinsics.checkNotNull(button);
        resCacheActivity.X3(button);
        ResCacheActivity resCacheActivity2 = (ResCacheActivity) aCListenerS51S0200000_39.l0;
        C19787312Ng c19787312Ng = (C19787312Ng) aCListenerS51S0200000_39.l1;
        resCacheActivity2.c.clear();
        resCacheActivity2.initData();
        c19787312Ng.d = resCacheActivity2.c;
        c19787312Ng.notifyDataSetChanged();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.ResCacheActivity$onCreate$3", "com_ss_android_ugc_aweme_hamlet_impl_test_ResCacheActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        Long lValueOf;
        AudiencePlayGroupWidget audiencePlayGroupWidget = (AudiencePlayGroupWidget) aCListenerS51S0200000_39.l0;
        C19691811uL c19691811uL = (C19691811uL) aCListenerS51S0200000_39.l1;
        GroupJoinStatus groupJoinStatus = c19691811uL.LJII;
        String str = c19691811uL.LIZIZ;
        String str2 = c19691811uL.LIZLLL;
        String simpleName = null;
        if (str2 != null) {
            lValueOf = Long.valueOf(Long.parseLong(str2));
        } else {
            lValueOf = null;
        }
        audiencePlayGroupWidget.sendIntent(new C19691511uI(groupJoinStatus, str, str, lValueOf, ((C19691811uL) aCListenerS51S0200000_39.l1).LJIIIIZZ));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.fan.AudiencePlayGroupWidget$updateBtnState$1", "com_bytedance_android_gamecp_business_gamedetail_component_fansgroup_AudiencePlayGroupWidget$updateBtnState$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        C2535109pq c2535109pq;
        String simpleName;
        aCListenerS51S0200000_39.getClass();
        if (C0WPQ.LIZJ("MiniGamePlayLaunchButtonWidget")) {
            GameCPLogger.LIZJ("MiniGamePlayLaunchButtonWidget", "MiniGamePlayLaunchButton double click");
        } else {
            GamePromoteDetailDialogManager.LIZ.getClass();
            GamePromoteDetailDialogManager.LIZIZ(true);
            if (C19549011Tp.LIZ()) {
                HostProxy.getHostService().getBrowserService().closeWebDialog();
            }
            C19614011hn c19614011hn = ((C19624311jS) aCListenerS51S0200000_39.l0).LIZIZ;
            if (c19614011hn != null && (c2535109pq = c19614011hn.LIZIZ) != null) {
                MiniGamePlayLaunchButtonWidget miniGamePlayLaunchButtonWidget = (MiniGamePlayLaunchButtonWidget) aCListenerS51S0200000_39.l1;
                MiniGamePlayLauncher miniGamePlayLauncher = MiniGamePlayLauncher.LIZ;
                Context context = miniGamePlayLaunchButtonWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                miniGamePlayLauncher.LIZJ(context, c2535109pq);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.min99.MiniGamePlayLaunchButtonWidget$onUpdate$5", "com_bytedance_android_gamecp_business_gamedetail_component_minigameplay_MiniGamePlayLaunchButtonWidget$onUpdate$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        C2535109pq c2535109pq;
        String simpleName;
        aCListenerS51S0200000_39.getClass();
        if (C0WPQ.LIZJ("MiniGamePlayLaunchButtonWidget")) {
            GameCPLogger.LIZJ("MiniGamePlayLaunchButtonWidget", "MiniGamePlayLaunchButton double click");
        } else {
            GamePromoteDetailDialogManager.LIZ.getClass();
            GamePromoteDetailDialogManager.LIZIZ(true);
            if (C19549011Tp.LIZ()) {
                HostProxy.getHostService().getBrowserService().closeWebDialog();
            }
            C19614011hn c19614011hn = ((C19624311jS) aCListenerS51S0200000_39.l0).LIZIZ;
            if (c19614011hn != null && (c2535109pq = c19614011hn.LIZIZ) != null) {
                MiniGamePlayLaunchButtonWidget miniGamePlayLaunchButtonWidget = (MiniGamePlayLaunchButtonWidget) aCListenerS51S0200000_39.l1;
                MiniGamePlayLauncher miniGamePlayLauncher = MiniGamePlayLauncher.LIZ;
                Context context = miniGamePlayLaunchButtonWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                miniGamePlayLauncher.LIZJ(context, c2535109pq);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.min99.MiniGamePlayLaunchButtonWidget$onUpdate$6", "com_bytedance_android_gamecp_business_gamedetail_component_minigameplay_MiniGamePlayLaunchButtonWidget$onUpdate$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        String simpleName;
        String strLIZ;
        GameDetailSecurityInfoWidget gameDetailSecurityInfoWidget = (GameDetailSecurityInfoWidget) aCListenerS51S0200000_39.l0;
        try {
            String strLIZ2 = ((C19626611jp) aCListenerS51S0200000_39.l1).LIZ();
            if (UtilsKt.LIZIZ(strLIZ2)) {
                C19619511ig c19619511ig = (C19619511ig) gameDetailSecurityInfoWidget.useConstant(C19634211l3.LIZIZ);
                C19622411j9.LIZ.getClass();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19622411j9.LIZ(gameDetailSecurityInfoWidget));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C19626811jr c19626811jr = gameDetailSecurityInfoWidget.p;
                if (c19626811jr == null || (strLIZ = C1753206n1.LIZ(c19626811jr)) == null) {
                    strLIZ = "";
                }
                Uri.Builder builderBuildUpon = Uri.parse(strLIZ2).buildUpon();
                Intrinsics.checkNotNull(builderBuildUpon);
                GameDetailSecurityInfoWidget.Jh(builderBuildUpon, "detailPageInitialData", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                GameDetailSecurityInfoWidget.Jh(builderBuildUpon, "gameDetailCommonParams", strLIZ);
                String str = c19619511ig.LJJIIZI;
                if (str == null) {
                    str = "{}";
                }
                GameDetailSecurityInfoWidget.Jh(builderBuildUpon, "report_params", C19548911To.LJFF(str));
                strLIZ2 = builderBuildUpon.build().toString();
            }
            Result.m1866constructorimpl(Boolean.valueOf(HostProxy.getHostService().getHostAction().handleSchema(view.getContext(), strLIZ2, new Bundle())));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.securityinfo.GameDetailSecurityInfoWidget$onUpdate$2$1", "com_bytedance_android_gamecp_business_gamedetail_component_securityinfo_GameDetailSecurityInfoWidget$onUpdate$2$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.securityinfo.GameDetailSecurityInfoWidget$onUpdate$2$1", "com_bytedance_android_gamecp_business_gamedetail_component_securityinfo_GameDetailSecurityInfoWidget$onUpdate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        C0A9T c0a9t;
        String str;
        C0A9T c0a9t2;
        String str2;
        Long l;
        String simpleName = null;
        if (((PropDetailDialog) aCListenerS51S0200000_39.l0).canClick()) {
            GamePropInfo gamePropInfo = ((PropDetailInfo) aCListenerS51S0200000_39.l1).e;
            if (((gamePropInfo != null && (l = gamePropInfo.f5484m) != null && l.longValue() == 2) || ((PropDetailInfo) aCListenerS51S0200000_39.l1).f != null) && ((c0a9t = ((PropDetailInfo) aCListenerS51S0200000_39.l1).f) == null || (str2 = c0a9t.b) == null || str2.length() > 0)) {
                PropDetailPresenter propDetailPresenter = ((PropDetailDialog) aCListenerS51S0200000_39.l0).mPresenter;
                if (propDetailPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                    propDetailPresenter = null;
                }
                propDetailPresenter.LIZIZ();
                PropDetailInfo propDetailInfo = (PropDetailInfo) aCListenerS51S0200000_39.l1;
                Map<String, Object> param = ((PropDetailDialog) aCListenerS51S0200000_39.l0).getParams();
                String str3 = ((PropDetailDialog) aCListenerS51S0200000_39.l0).useCoupon;
                Intrinsics.checkNotNullParameter(param, "param");
                Map mapLJIIIIZZ = GamePromoteTrack.LJIIIIZZ(propDetailInfo, param);
                if (propDetailInfo != null && (c0a9t2 = propDetailInfo.f) != null) {
                    str = c0a9t2.b;
                } else {
                    str = null;
                }
                mapLJIIIIZZ.put("user_game_id", str);
                mapLJIIIIZZ.put("use_coupon", str3);
                GamePromoteTrack.LJIJI("livesdk_gcom_user_order_pay_click", mapLJIIIIZZ, (String) param.get("prop_enter_from"), (Integer) param.get("promote_scene"));
            } else {
                ((PropDetailDialog) aCListenerS51S0200000_39.l0).accountInputDialogShow("empty_account", ProfileManager.VERSION);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.pro24.PropDetailDialog$setData$5", "com_bytedance_android_gamecp_business_props_PropDetailDialog$setData$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        String simpleName;
        aCListenerS51S0200000_39.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx full screen retry, schema: ");
        sb.append(((C126B) aCListenerS51S0200000_39.l0).LIZ);
        C197347123a.LIZLLL("CGLynxActivity", StringBuilderCache.release(sb));
        View view2 = (View) ((CGLynxActivity) aCListenerS51S0200000_39.l1).c.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "access$getErrorRetryPage(...)");
        UtilityKotlinExtentionsKt.LJIIJJI(view2, false);
        View view3 = (View) ((CGLynxActivity) aCListenerS51S0200000_39.l1).f.getValue();
        Intrinsics.checkNotNullExpressionValue(view3, "access$getLoadingBall(...)");
        UtilityKotlinExtentionsKt.LJIIJJI(view3, true);
        CGLynxActivity cGLynxActivity = (CGLynxActivity) aCListenerS51S0200000_39.l1;
        C126C c126c = cGLynxActivity.h;
        if (c126c != null) {
            c126c.LIZLLL(cGLynxActivity.k);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.act.CGLynxActivity$onCreate$1", "com_bytedance_gamecp_cloudgame_impl_activity_CGLynxActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        Context context;
        CGRuntimeProvider cGRuntimeProvider;
        CloudGameDialogHelper cloudGameDialogHelper;
        InterfaceC197466127p interfaceC197466127p;
        C19758012Bz c19758012Bz = ((DownloadProvider) aCListenerS51S0200000_39.l0).a;
        String simpleName = null;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
            context = interfaceC197466127p.getContext();
        } else {
            context = null;
        }
        C19758012Bz c19758012Bz2 = ((DownloadProvider) aCListenerS51S0200000_39.l0).a;
        if (c19758012Bz2 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (cloudGameDialogHelper = cGRuntimeProvider.LJJIJL().LJ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C197316121v) aCListenerS51S0200000_39.l1).LJIIL);
            sb.append((char) 65307);
            sb.append(((C197316121v) aCListenerS51S0200000_39.l1).LJIILIIL);
            String text = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(text, "text");
            if (context != null) {
                CloudGameSimpleDialog cloudGameSimpleDialog = new CloudGameSimpleDialog(context);
                cloudGameSimpleDialog.setTitle(C826900WPd.LJIIJ(R.string.__res_0x7f1134bf));
                cloudGameSimpleDialog.setDesc(text);
                cloudGameSimpleDialog.setMainBtn(C826900WPd.LJIIJ(R.string.__res_0x7f1134c0), new ALambdaS564S0200000_39(cloudGameDialogHelper, cloudGameSimpleDialog, 54));
                cloudGameSimpleDialog.setCancelable(true);
                cloudGameSimpleDialog.setCanceledOnTouchOutside(true);
                cloudGameDialogHelper.LJIIL(cloudGameSimpleDialog);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(cloudGameSimpleDialog);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS51S0200000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.h.DownloadProvider$showSixElements$1$icpView$1$1", "com_bytedance_gamecp_cloudgame_impl_helper_DownloadProvider$showSixElements$1$icpView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS51S0200000_39 aCListenerS51S0200000_39, View view) {
        String strLIZ;
        AudienceGameDetailInfoWidgetV5 audienceGameDetailInfoWidgetV5 = (AudienceGameDetailInfoWidgetV5) aCListenerS51S0200000_39.l0;
        String strLIZ2 = ((C963810b4y) aCListenerS51S0200000_39.l1).LIZ();
        audienceGameDetailInfoWidgetV5.getClass();
        String simpleName = null;
        if (UtilsKt.LIZIZ(strLIZ2) && !C0WPQ.LIZJ("OfficialSameAccount")) {
            Context context = audienceGameDetailInfoWidgetV5.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Intrinsics.checkNotNull(strLIZ2);
            C19619511ig c19619511ig = (C19619511ig) audienceGameDetailInfoWidgetV5.useConstant(C19634211l3.LIZIZ);
            String string = Uri.parse(Uri.parse(strLIZ2).getQueryParameter("url")).buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, String.valueOf(c19619511ig.LJIIJ)).appendQueryParameter("enter_from", c19619511ig.LIZIZ).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C19626811jr c19626811jr = (C19626811jr) C19622511jA.LIZ(audienceGameDetailInfoWidgetV5, C19634111l2.LIZIZ);
            Uri uri = Uri.parse(strLIZ2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri.Builder builderBuildUpon = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon();
            C19622411j9.LIZ.getClass();
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("detailPageInitialData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19622411j9.LIZ(audienceGameDetailInfoWidgetV5)));
            if (c19626811jr != null) {
                strLIZ = c19626811jr.LJFF;
                if (strLIZ == null) {
                    strLIZ = C1753206n1.LIZ(c19626811jr);
                }
            } else {
                strLIZ = null;
            }
            String string2 = builderAppendQueryParameter.appendQueryParameter("gameDetailCommonParams", strLIZ).appendQueryParameter("url", string).build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            C19640611m5.LIZLLL(context, string2, MapsKt__MapsKt.emptyMap());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S0200000_39.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.basicinfo.AudienceGameDetailInfoWidgetV5$updateOfficialSameAccountInfo$1", "com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_AudienceGameDetailInfoWidgetV5$updateOfficialSameAccountInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[PHI: r6
      0x009e: PHI (r6v4 java.lang.String) = (r6v1 java.lang.String), (r6v5 java.lang.String) binds: [B:32:0x009c, B:30:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6 A[PHI: r6
      0x00a6: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:32:0x009c, B:34:0x00a0, B:36:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db A[PHI: r10 r13 r14
      0x00db: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String), (r10v4 java.lang.String) binds: [B:55:0x00d8, B:49:0x00c9, B:51:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r13v2 boolean) = (r13v1 boolean), (r13v4 boolean), (r13v4 boolean) binds: [B:55:0x00d8, B:49:0x00c9, B:51:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r14v2 int) = (r14v1 int), (r14v4 int), (r14v4 int) binds: [B:55:0x00d8, B:49:0x00c9, B:51:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS51S0200000_39 r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS51S0200000_39.LIZ$6(Y.ACListenerS51S0200000_39, android.view.View):void");
    }

    public ACListenerS51S0200000_39(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
