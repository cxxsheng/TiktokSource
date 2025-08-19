package com.bytedance.android.gamecp.business.floatwindow.installguide;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C19552811Vb;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C826900WPd;
import X.InterfaceC19547311Sy;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS76S0100000_39;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OverlayPermissionDialog extends BaseGamePromoteDialogV2 {
    public final int dialogHeight;
    public boolean hadClickClose;
    public boolean hadClickIgnore;
    public boolean hadClickOk;
    public final InterfaceC19547311Sy mCallback;
    public final int showFrom;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d142b;
    }

    public final boolean getHadClickClose() {
        return this.hadClickClose;
    }

    public final boolean getHadClickIgnore() {
        return this.hadClickIgnore;
    }

    public final boolean getHadClickOk() {
        return this.hadClickOk;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public Integer getBackgroundId() {
        return Integer.valueOf(R.drawable.__res_0x7f0858df);
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, this.dialogHeight, C826900WPd.LIZIZ(393.0f), this.dialogHeight};
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GamePromoteTrack.LIZIZ(linkedHashMap);
        C19552811Vb.LJI("livesdk_mini_game_window_guide_show", new String[]{"Room", "PageSourceLog"}, linkedHashMap);
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        View viewFindViewById;
        View viewFindViewById2 = findViewById(R.id._3l0_res_0x7f0ac03f);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS76S0100000_39(this, 3));
        }
        View viewFindViewById3 = findViewById(R.id._2se_res_0x7f0abaf2);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 84));
        }
        View viewFindViewById4 = findViewById(R.id.iv_close);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 85));
        }
        if (this.showFrom == 1 && (viewFindViewById = findViewById(R.id.tv_title)) != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewFindViewById);
        }
    }

    public final void setHadClickClose(boolean z) {
        this.hadClickClose = z;
    }

    public final void setHadClickIgnore(boolean z) {
        this.hadClickIgnore = z;
    }

    public final void setHadClickOk(boolean z) {
        this.hadClickOk = z;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        super.show();
        DialogLancet.injectIfEnable(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseGamePromoteDialogV2);
        C1254790ieI.LIZ(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        Intrinsics.checkNotNull(baseGamePromoteDialogV2, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseGamePromoteDialogV2);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseGamePromoteDialogV2);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseGamePromoteDialogV2);
        } else {
            ModalEventMonitor.record(3, baseGamePromoteDialogV2.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseGamePromoteDialogV2);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseGamePromoteDialogV2);
        if (baseGamePromoteDialogV2 instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseGamePromoteDialogV2 instanceof BottomSheetDialog) || (baseGamePromoteDialogV2 instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseGamePromoteDialogV2.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseGamePromoteDialogV2, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_floatwindow_installguide_OverlayPermissionDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseGamePromoteDialogV2);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseGamePromoteDialogV2);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
                c2252541CzJ.LJIIIIZZ(baseGamePromoteDialogV2);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseGamePromoteDialogV2);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseGamePromoteDialogV2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayPermissionDialog(Context context, InterfaceC19547311Sy interfaceC19547311Sy, int i) {
        int iLIZIZ;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCallback = interfaceC19547311Sy;
        this.showFrom = i;
        if (i == 2) {
            iLIZIZ = C826900WPd.LIZIZ(305.0f);
        } else {
            iLIZIZ = C826900WPd.LIZIZ(260.0f);
        }
        this.dialogHeight = iLIZIZ;
    }
}
