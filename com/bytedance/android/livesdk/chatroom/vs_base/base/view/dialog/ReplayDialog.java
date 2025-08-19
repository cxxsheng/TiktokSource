package com.bytedance.android.livesdk.chatroom.vs_base.base.view.dialog;

import X.C07CQ;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1276104sG;
import X.C1728706j4;
import X.C18446074f;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0201000_2;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayDialog extends Dialog {
    public static final C07CQ Companion = new Object() { // from class: X.07CQ
    };
    public Button mButton1;
    public Button mButton2;
    public Button mButton3;
    public RelativeLayout mCloseView;
    public HSImageView mImageView;
    public Animation mLoadingAnimation;
    public TextView mMessageView;
    public View mTitleMessageBlock;
    public TextView mTitleView;

    public void com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final TextView getMessageView() {
        return this.mMessageView;
    }

    public final View getTitleMessageBlockView() {
        return this.mTitleMessageBlock;
    }

    public final TextView getTitleView() {
        return this.mTitleView;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        int i = C1728706j4.LIZ - 1;
        C1728706j4.LIZ = i;
        if (i < 0) {
            C1728706j4.LIZ = 0;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1728706j4.LIZ++;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setImage(Uri uri) {
        HSImageView hSImageView = this.mImageView;
        if (hSImageView != null) {
            hSImageView.setImageURI(uri);
        }
    }

    public final void setMessage(CharSequence charSequence) {
        TextView textView = this.mMessageView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ReplayDialog replayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayDialog, false);
        }
        replayDialog.com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ReplayDialog replayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayDialog, true);
        }
        replayDialog.com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ReplayDialog replayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayDialog, false);
        }
        replayDialog.com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog__onStop$___twin___();
    }

    public final Button getButton(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return this.mButton2;
        }
        return this.mButton1;
    }

    public final void setMessage(int i) {
        setMessage(getContext().getText(i));
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public final void setClostViewListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RelativeLayout relativeLayout = this.mCloseView;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS16S0200000_2(listener, this, 130));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setupNormal(X.C18446074f r7) {
        /*
            r6 = this;
            r0 = 2131398662(0x7f0a9006, float:1.8418128E38)
            android.view.View r0 = r6.findViewById(r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = (com.bytedance.android.live.core.widget.HSImageView) r0
            r6.mImageView = r0
            r0 = 2131398665(0x7f0a9009, float:1.8418134E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.mTitleView = r0
            r0 = 2131398664(0x7f0a9008, float:1.8418132E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.mMessageView = r0
            r7.getClass()
            com.bytedance.android.live.core.widget.HSImageView r0 = r6.mImageView
            r5 = 8
            if (r0 == 0) goto L2d
            r0.setVisibility(r5)
        L2d:
            r0 = 2131398663(0x7f0a9007, float:1.841813E38)
            android.view.View r0 = r6.findViewById(r0)
            r0.setVisibility(r5)
            java.lang.CharSequence r2 = r7.LIZJ
            r4 = 2131398666(0x7f0a900a, float:1.8418136E38)
            r1 = 0
            if (r2 == 0) goto Lc5
            android.widget.TextView r0 = r6.mTitleView
            if (r0 == 0) goto L46
            r0.setText(r2)
        L46:
            android.widget.TextView r0 = r6.mTitleView
            if (r0 == 0) goto L4d
            r0.setVisibility(r1)
        L4d:
            java.lang.CharSequence r2 = r7.LIZLLL
            if (r2 == 0) goto Lb6
            android.widget.TextView r0 = r6.mMessageView
            if (r0 == 0) goto L58
            r0.setText(r2)
        L58:
            int r2 = r7.LIZ
            r3 = 1
            if (r2 == 0) goto L60
            r0 = 4
            if (r0 != r2) goto Lb4
        L60:
            X.04sG[] r2 = r7.LJ
            r0 = r2[r1]
            if (r0 != 0) goto L6a
            r0 = r2[r3]
            if (r0 == 0) goto Lb4
        L6a:
            r0 = 1
        L6b:
            r2 = 0
            if (r0 != 0) goto L8a
            r0 = 2131398659(0x7f0a9003, float:1.8418122E38)
            android.view.View r0 = r6.findViewById(r0)
            r0.setVisibility(r5)
        L78:
            boolean r0 = r7.LJFF
            r6.setCancelable(r0)
            r6.setCanceledOnTouchOutside(r3)
            com.GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(r6, r2)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r6, r2)
            r6.setOnShowListener(r2)
            return
        L8a:
            r0 = 2131398656(0x7f0a9000, float:1.8418115E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            r6.mButton1 = r0
            r6.setButton(r0, r1, r2, r7)
            r0 = 2131398657(0x7f0a9001, float:1.8418117E38)
            android.view.View r1 = r6.findViewById(r0)
            android.widget.Button r1 = (android.widget.Button) r1
            r6.mButton2 = r1
            r0 = 2131398660(0x7f0a9004, float:1.8418124E38)
            android.view.View r0 = r6.findViewById(r0)
            r6.setButton(r1, r3, r0, r7)
            android.view.View r0 = r6.findViewById(r4)
            r6.mTitleMessageBlock = r0
            goto L78
        Lb4:
            r0 = 0
            goto L6b
        Lb6:
            android.widget.TextView r0 = r6.mMessageView
            if (r0 == 0) goto Lbd
            r0.setVisibility(r5)
        Lbd:
            android.view.View r0 = r6.findViewById(r4)
            r0.setVisibility(r5)
            goto L58
        Lc5:
            android.widget.TextView r0 = r6.mTitleView
            if (r0 == 0) goto Lcc
            r0.setVisibility(r5)
        Lcc:
            android.view.View r0 = r6.findViewById(r4)
            r0.setVisibility(r5)
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs_base.base.view.dialog.ReplayDialog.setupNormal(X.074f):void");
    }

    public ReplayDialog(Context context, C18446074f c18446074f) {
        super(context, R.style.__res_0x7f120c4b);
        if (c18446074f.LIZ == 4) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d40cc, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            setContentView(viewInflate);
            setupNormal(c18446074f);
            return;
        }
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d40ca, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        setContentView(viewInflate2);
        setupNormal(c18446074f);
    }

    private final void setButton(Button button, int i, View view, C18446074f c18446074f) {
        C1276104sG c1276104sG = c18446074f.LJ[i];
        if (c1276104sG != null) {
            if (button != null) {
                button.setText(c1276104sG.LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS1S0201000_2(i, c1276104sG, this, 1));
                button.setTypeface(null, 0);
                return;
            }
            return;
        }
        if (button != null) {
            button.setVisibility(8);
        }
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }
}
