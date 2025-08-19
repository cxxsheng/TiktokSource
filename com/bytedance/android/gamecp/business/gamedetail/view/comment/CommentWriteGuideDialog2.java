package com.bytedance.android.gamecp.business.gamedetail.view.comment;

import X.C07Z0;
import X.C0XNL;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class CommentWriteGuideDialog2 extends Dialog {
    public static final C07Z0 Companion = new Object() { // from class: X.07Z0
    };
    public String enterWay;
    public View mContentView;
    public TextView nextTimeButton;
    public Integer score;
    public String titleMsg;
    public TextView titleTextView;
    public TextView writeCommentButton;
    public Function0<Unit> writeCommentButtonAction;

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final String getEnterWay() {
        return this.enterWay;
    }

    public final Integer getScore() {
        return this.score;
    }

    public final String getTitleMsg() {
        return this.titleMsg;
    }

    public final Function0<Unit> getWriteCommentButtonAction() {
        return this.writeCommentButtonAction;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        View view = this.mContentView;
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIILJJIL(view);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        View view = this.mContentView;
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIILL(view);
        }
    }

    private final void initListener() {
        TextView textView = this.nextTimeButton;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.android.gamecp.business.gamedetail.view.comment.CommentWriteGuideDialog2.initListener.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    CommentWriteGuideDialog2.this.dismiss();
                    UtilityKotlinExtentionsKt.LJI(500L, false, false, AFLambdaS298S0000000_2.get$arr$(3));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.com4.CommentWriteGuideDialog2$initListener$1", "com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        TextView textView2 = this.writeCommentButton;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 107));
        }
    }

    private final void initView() {
        TextView textView;
        this.titleTextView = (TextView) findViewById(R.id.d_w_res_0x7f0a203a);
        this.writeCommentButton = (TextView) findViewById(R.id._3lr_res_0x7f0ac036);
        this.nextTimeButton = (TextView) findViewById(R.id._2r7_res_0x7f0abae7);
        String str = this.titleMsg;
        if (str != null && (!StringsKt__StringsKt.isBlank(str)) && (textView = this.titleTextView) != null) {
            textView.setText(str);
        }
    }

    private final void initTrack() {
        View view = this.mContentView;
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIJ(view, view, "comment_floating_window_star_success", getTrackData(null), MapsKt__MapsKt.emptyMap(), null, false);
        }
        TextView textView = this.nextTimeButton;
        if (textView != null) {
            GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(textView, "comment_floating_window_star_success", getTrackData("next_time"), new TrackRegisterStrategy() { // from class: X.07Yy
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
        TextView textView2 = this.writeCommentButton;
        if (textView2 != null) {
            GamecpTracker gamecpTracker3 = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(textView2, "comment_floating_window_star_success", getTrackData("write_comment"), new TrackRegisterStrategy() { // from class: X.07Yz
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
    }

    public final void setEnterWay(String str) {
        this.enterWay = str;
    }

    public final void setScore(Integer num) {
        this.score = num;
    }

    public final void setTitleMsg(String str) {
        this.titleMsg = str;
    }

    public final void setWriteCommentButtonAction(Function0<Unit> function0) {
        this.writeCommentButtonAction = function0;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CommentWriteGuideDialog2 commentWriteGuideDialog2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentWriteGuideDialog2, false);
        }
        commentWriteGuideDialog2.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CommentWriteGuideDialog2 commentWriteGuideDialog2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentWriteGuideDialog2, true);
        }
        commentWriteGuideDialog2.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CommentWriteGuideDialog2 commentWriteGuideDialog2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentWriteGuideDialog2, false);
        }
        commentWriteGuideDialog2.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentWriteGuideDialog2(Context context) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
        this.score = 0;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1388);
        this.mContentView = findViewById(R.id.dtj);
        initView();
        initListener();
        initTrack();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private final Map<String, String> getTrackData(String str) {
        HashMap map = new HashMap();
        map.put("score", String.valueOf(this.score));
        String str2 = this.enterWay;
        if (str2 != null) {
            map.put("entry", str2);
        }
        if (str != null) {
            map.put("button", str);
        }
        return map;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }
}
