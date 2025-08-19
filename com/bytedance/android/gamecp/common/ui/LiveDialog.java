package com.bytedance.android.gamecp.common.ui;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C826450WNk;
import X.C826470WNm;
import X.C826480WNn;
import Y.ACListenerS1S0201000_2;
import Y.ACListenerS33S0200000_20;
import Y.ADListenerS429S0200000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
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

/* loaded from: classes14.dex */
public class LiveDialog extends Dialog {
    public Button mButton1;
    public Button mButton2;
    public Button mButton3;
    public RelativeLayout mCloseView;
    public HSImageView mImageView;
    public Animation mLoadingAnimation;
    public TextView mMessageView;
    public View mTitleMessageBlock;
    public TextView mTitleView;

    public void com_bytedance_android_gamecp_common_ui_LiveDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_common_ui_LiveDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_common_ui_LiveDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public TextView getMessageView() {
        return this.mMessageView;
    }

    public View getTitleMessageBlockView() {
        return this.mTitleMessageBlock;
    }

    public TextView getTitleView() {
        return this.mTitleView;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        int i = C826480WNn.LIZ - 1;
        C826480WNn.LIZ = i;
        if (i < 0) {
            C826480WNn.LIZ = 0;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C826480WNn.LIZ++;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public void setImage(Uri uri) {
        HSImageView hSImageView = this.mImageView;
        if (hSImageView != null) {
            hSImageView.setImageURI(uri);
        }
    }

    public void setMessage(CharSequence charSequence) {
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

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveDialog liveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDialog, false);
        }
        liveDialog.com_bytedance_android_gamecp_common_ui_LiveDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveDialog liveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDialog, true);
        }
        liveDialog.com_bytedance_android_gamecp_common_ui_LiveDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveDialog liveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDialog, false);
        }
        liveDialog.com_bytedance_android_gamecp_common_ui_LiveDialog__onStop$___twin___();
    }

    public void setClostViewListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCloseView, new ACListenerS33S0200000_20(onClickListener, this, 9));
    }

    public void setMessage(int i) {
        setMessage(getContext().getText(i));
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public Button getButton(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return this.mButton3;
                    }
                    return this.mButton2;
                }
                return this.mButton1;
            }
            return this.mButton2;
        }
        return this.mButton1;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    private void setupLoading(final C826450WNk c826450WNk) {
        CharSequence charSequence;
        TextView textView = (TextView) findViewById(R.id.o4n);
        this.mMessageView = textView;
        if (textView != null && (charSequence = c826450WNk.LIZLLL) != null) {
            textView.setText(charSequence);
        }
        setCancelable(c826450WNk.LJI);
        setCanceledOnTouchOutside(c826450WNk.LJII);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, c826450WNk.LJFF);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS429S0200000_20(c826450WNk, this, 0));
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0WNj
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                c826450WNk.getClass();
                View viewFindViewById = this.b.findViewById(R.id.o4m);
                if (viewFindViewById == null) {
                    return;
                }
                this.b.mLoadingAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                this.b.mLoadingAnimation.setInterpolator(new LinearInterpolator());
                this.b.mLoadingAnimation.setRepeatMode(1);
                this.b.mLoadingAnimation.setRepeatCount(-1);
                this.b.mLoadingAnimation.setDuration(1000L);
                viewFindViewById.startAnimation(this.b.mLoadingAnimation);
            }
        });
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_LiveDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setupNormal(X.C826450WNk r15) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.ui.LiveDialog.setupNormal(X.0WNk):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setClostViewListener$0(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        dismiss();
    }

    public LiveDialog(Context context, C826450WNk c826450WNk) {
        super(context, R.style.__res_0x7f12081d);
        c826450WNk.getClass();
        int i = c826450WNk.LIZ;
        if (2 == i) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d139f, (ViewGroup) null);
            setContentView(viewInflate);
            setupLoading(c826450WNk);
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 80.0f);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            layoutParams.width = iDip2Px;
            layoutParams.height = iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
            return;
        }
        if (1 == i) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13a0, (ViewGroup) null));
            setupNormal(c826450WNk);
            return;
        }
        if (3 == i) {
            View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13b4, (ViewGroup) null);
            setContentView(viewInflate2);
            int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 280.0f);
            ViewGroup.LayoutParams layoutParams2 = viewInflate2.getLayoutParams();
            layoutParams2.width = iDip2Px2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate2, layoutParams2);
            setupNormal(c826450WNk);
            return;
        }
        if (i == 4) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d139d, (ViewGroup) null));
            setupNormal(c826450WNk);
            return;
        }
        if (i == 5) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d139c, (ViewGroup) null));
            setupNormal(c826450WNk);
            return;
        }
        if (i == 6) {
            View viewInflate3 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d139d, (ViewGroup) null);
            setContentView(viewInflate3);
            setupNormal(c826450WNk);
            int iDip2Px3 = (int) UIUtils.dip2Px(getContext(), 280.0f);
            ViewGroup.LayoutParams layoutParams3 = viewInflate3.getLayoutParams();
            layoutParams3.width = iDip2Px3;
            layoutParams3.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate3, layoutParams3);
            return;
        }
        if (i == 7) {
            View viewInflate4 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d139e, (ViewGroup) null);
            setContentView(viewInflate4);
            setupNormal(c826450WNk);
            int iDip2Px4 = (int) UIUtils.dip2Px(getContext(), 280.0f);
            ViewGroup.LayoutParams layoutParams4 = viewInflate4.getLayoutParams();
            layoutParams4.width = iDip2Px4;
            layoutParams4.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate4, layoutParams4);
            return;
        }
        if (i == 8) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13b7, (ViewGroup) null));
            setupNormal(c826450WNk);
        } else if (i == 9) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13b6, (ViewGroup) null));
            setupNormal(c826450WNk);
        } else {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d139a, (ViewGroup) null));
            setupNormal(c826450WNk);
        }
    }

    public /* synthetic */ LiveDialog(Context context, C826450WNk c826450WNk, ADListenerS429S0200000_20 aDListenerS429S0200000_20) {
        this(context, c826450WNk);
    }

    private void setButton(Button button, int i, View view, C826450WNk c826450WNk) {
        C826470WNm c826470WNm = c826450WNk.LJ[i];
        if (c826470WNm != null) {
            button.setText(c826470WNm.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS1S0201000_2(i, c826470WNm, this, 0));
            if (c826470WNm.LIZJ) {
                button.setTypeface(null, 1);
                return;
            } else {
                button.setTypeface(null, 0);
                return;
            }
        }
        button.setVisibility(8);
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }
}
