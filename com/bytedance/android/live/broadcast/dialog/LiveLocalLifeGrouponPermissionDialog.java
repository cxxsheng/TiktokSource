package com.bytedance.android.live.broadcast.dialog;

import X.C1254790ieI;
import X.C1713006gX;
import X.C1752906my;
import X.C1865307Ce;
import X.C1866007Cl;
import X.C1866607Cr;
import X.C1866707Cs;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import Y.ACListenerS17S0200000_3;
import Y.ATListenerS612S0100000_1;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.ILiveLogger;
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
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveLocalLifeGrouponPermissionDialog extends BottomSheetDialog {
    public static final C1866007Cl Companion = new Object() { // from class: X.07Cl
    };
    public final String anchorId;
    public String clickOp;
    public final C1866707Cs grouponEntry;
    public View.OnTouchListener onTouchListener;

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.clickOp = "cancel";
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("anchor_id", this.anchorId);
        iLiveLoggerLIZLLL.sendLog("livesdk_takepage_groupbuy_identity_show", map, new Object[0]);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("anchor_id", this.anchorId);
        map.put("click_op", this.clickOp);
        iLiveLoggerLIZLLL.sendLog("livesdk_takepage_groupbuy_identity_click", map, new Object[0]);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveLocalLifeGrouponPermissionDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public final void onOptionClick(String str, String str2) {
        this.clickOp = str;
        dismiss();
        if (str2 != null) {
            C1713006gX.LIZLLL().LIZ().handle(getContext(), str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocalLifeGrouponPermissionDialog(Context context, C1866707Cs grouponEntry, String anchorId) throws Throwable {
        WindowManager.LayoutParams attributes;
        View view;
        String strLIZJ;
        String strLIZIZ;
        String strLIZJ2;
        String strLIZIZ2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(grouponEntry, "grouponEntry");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.grouponEntry = grouponEntry;
        this.anchorId = anchorId;
        this.clickOp = "cancel";
        this.onTouchListener = new ATListenerS612S0100000_1(context, 0);
        WindowManager.LayoutParams layoutParams = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3989, null, false);
        C1866607Cr c1866607CrLIZ = grouponEntry.LIZ();
        C1866607Cr c1866607CrLJFF = grouponEntry.LJFF();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ua0);
        if (textView != null) {
            textView.setText(grouponEntry.LJ());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qfi);
        if (textView2 != null) {
            if (c1866607CrLIZ != null) {
                strLIZIZ2 = c1866607CrLIZ.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            textView2.setText(strLIZIZ2);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zc__res_0x7f0aa599);
        if (textView3 != null) {
            if (c1866607CrLIZ != null) {
                strLIZJ2 = c1866607CrLIZ.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            textView3.setText(strLIZJ2);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qfl);
        if (textView4 != null) {
            if (c1866607CrLJFF != null) {
                strLIZIZ = c1866607CrLJFF.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            textView4.setText(strLIZIZ);
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdt);
        if (textView5 != null) {
            if (c1866607CrLJFF != null) {
                strLIZJ = c1866607CrLJFF.LIZJ();
            } else {
                strLIZJ = null;
            }
            textView5.setText(strLIZJ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ti_res_0x7f0ac7bc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.onTouchListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS17S0200000_3(this, c1866607CrLJFF, 7));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4mu_res_0x7f0ac6ad);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.onTouchListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS17S0200000_3(this, c1866607CrLIZ, 8));
        }
        setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, (int) C1752906my.LIZ(context, 290.0f)));
        Object parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
        Window window = getWindow();
        if (window != null) {
            Window window2 = getWindow();
            if (window2 != null && (attributes = window2.getAttributes()) != null) {
                attributes.dimAmount = 0.0f;
                layoutParams = attributes;
            }
            window.setAttributes(layoutParams);
        }
    }
}
