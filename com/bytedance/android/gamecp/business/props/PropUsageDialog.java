package com.bytedance.android.gamecp.business.props;

import X.C05DN;
import X.C07R5;
import X.C0WP9;
import X.C0WPB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1866907Cu;
import X.C19552811Vb;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PropUsageDialog extends Dialog {
    public boolean hasAgree;
    public final Map<String, Object> params;
    public final C0WP9<String> simpleCallback;
    public final C0WPB usageCallback;

    public void com_bytedance_android_gamecp_business_props_PropUsageDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_props_PropUsageDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_gamecp_business_props_PropUsageDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        initView();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1866907Cu.LIZIZ().LIZ();
        C07R5 c07r5LIZ = C07R5.LIZ();
        c07r5LIZ.getClass();
        C07R5.LIZJ++;
        c07r5LIZ.LIZIZ();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIILL(this);
    }

    private final void initTrack() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIJJLI(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "prop_contract", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), true, false);
        }
        GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
        View viewFindViewById = findViewById(R.id._1m1_res_0x7f0ab3cc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        GamecpTracker.LJIIZILJ(viewFindViewById, "prop_contract_agree", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.0WPA
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 7;
            }
        }, false, 48);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C1866907Cu.LIZIZ().LIZJ();
        C07R5 c07r5LIZ = C07R5.LIZ();
        c07r5LIZ.getClass();
        C07R5.LIZJ--;
        if (C07R5.LIZJ < 0) {
            C07R5.LIZJ = 0;
        }
        if (C07R5.LIZJ == 0) {
            c07r5LIZ.LIZIZ();
        }
        C0WPB c0wpb = this.usageCallback;
        if (c0wpb != null) {
            c0wpb.onDismiss(this.hasAgree);
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIILJJIL(this);
    }

    private final void initView() {
        String strLJIIJ;
        setContentView(R.layout.__res_0x7f0d13b1);
        if (GameCpTargetUtils.isHuoshan()) {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1198e5);
        } else {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1198e2);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJIIJ);
        spannableStringBuilder.setSpan(new C05DN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"), new ALambdaS851S0100000_20(this, 21)), 6, 14, 33);
        spannableStringBuilder.setSpan(new C05DN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"), new ALambdaS851S0100000_20(this, 22)), 15, 23, 33);
        ((TextView) findViewById(R.id.tv_content)).setMovementMethod(LinkMovementMethod.getInstance());
        ((TextView) findViewById(R.id.tv_content)).setText(spannableStringBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 125));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1m1_res_0x7f0ab3cc), new ACListenerS57S0100000_20(this, 22));
        C19552811Vb.LJI("livesdk_gcome_user_purchase_confirm_show", new String[]{"Room", "PageSourceLog"}, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_id", this.params.get("game_id")), TuplesKt.to("game_name", this.params.get("game_name")), TuplesKt.to("prop_id", this.params.get("prop_id")), TuplesKt.to("prop_name", this.params.get("prop_name"))));
        initTrack();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PropUsageDialog propUsageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(propUsageDialog, false);
        }
        propUsageDialog.com_bytedance_android_gamecp_business_props_PropUsageDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PropUsageDialog propUsageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(propUsageDialog, true);
        }
        propUsageDialog.com_bytedance_android_gamecp_business_props_PropUsageDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PropUsageDialog propUsageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(propUsageDialog, false);
        }
        propUsageDialog.com_bytedance_android_gamecp_business_props_PropUsageDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_props_PropUsageDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropUsageDialog(Context context, Map<String, Object> params, C0WP9<String> c0wp9, C0WPB c0wpb) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.simpleCallback = c0wp9;
        this.usageCallback = c0wpb;
    }
}
