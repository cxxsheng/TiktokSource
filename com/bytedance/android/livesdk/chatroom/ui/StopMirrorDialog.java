package com.bytedance.android.livesdk.chatroom.ui;

import X.C07GA;
import X.C07GB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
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
public class StopMirrorDialog extends Dialog {
    public C07GB mBackPressedListener;
    public Button mCenterButton;
    public TextView mContentText;
    public Context mContext;
    public Button mLeftButton;
    public Button mMiddleButton;
    public View mMiddleButtonLine;
    public Button mRightButton;
    public View mRootView;
    public TextView mTipText;
    public TextView mTitleText;
    public HSImageView mTopCloseImage;
    public LiveRoundImageView mTopImage;
    public RelativeLayout mTopImageContainer;
    public LinearLayout mTwoButtonLayout;

    public void com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void reset() {
    }

    public View getRootView() {
        return this.mRootView;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        reset();
        super.dismiss();
    }

    public static class Builder {
        public final C07GA LIZ;

        public StopMirrorDialog create() {
            C07GA c07ga = this.LIZ;
            return new StopMirrorDialog(c07ga.LIZ, c07ga, null);
        }

        public Builder setCanceledOnTouchOutside(boolean z) {
            this.LIZ.LJIIIZ = z;
            return this;
        }

        public Builder setContent(CharSequence charSequence) {
            this.LIZ.LIZLLL = charSequence;
            return this;
        }

        public Builder setContentGravity(int i) {
            this.LIZ.LJ = i;
            return this;
        }

        public Builder setLayouId(int i) {
            this.LIZ.LIZJ = i;
            return this;
        }

        public Builder setLeftButtonStyle(int i) {
            this.LIZ.LJIIJ = i;
            return this;
        }

        public Builder setLeftButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C07GA c07ga = this.LIZ;
            c07ga.LJFF = charSequence;
            c07ga.LJI = onClickListener;
            return this;
        }

        public Builder setRightButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C07GA c07ga = this.LIZ;
            c07ga.LJII = charSequence;
            c07ga.LJIIIIZZ = onClickListener;
            return this;
        }

        public Builder(Context context, int i) {
            C07GA c07ga = new C07GA();
            this.LIZ = c07ga;
            c07ga.LIZ = context;
            c07ga.LIZIZ = i;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = (int) this.mContext.getResources().getDimension(R.dimen.__res_0x7f070d55);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(StopMirrorDialog stopMirrorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(stopMirrorDialog, false);
        }
        stopMirrorDialog.com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(StopMirrorDialog stopMirrorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(stopMirrorDialog, true);
        }
        stopMirrorDialog.com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(StopMirrorDialog stopMirrorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(stopMirrorDialog, false);
        }
        stopMirrorDialog.com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StopMirrorDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private void initEvents(C07GA c07ga) {
        TextView textView = this.mTitleText;
        c07ga.getClass();
        textView.setText((CharSequence) null);
        if (TextUtils.isEmpty(null)) {
            this.mTitleText.setVisibility(8);
        } else {
            this.mTitleText.setVisibility(0);
        }
        this.mContentText.setText(c07ga.LIZLLL);
        this.mContentText.setGravity(c07ga.LJ);
        this.mContentText.setTextSize(17.0f);
        this.mContentText.setTypeface(Typeface.defaultFromStyle(1));
        this.mContentText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        this.mLeftButton.setTextSize(15.0f);
        this.mRightButton.setTextSize(15.0f);
        this.mRightButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        if (TextUtils.isEmpty(c07ga.LIZLLL)) {
            this.mContentText.setVisibility(8);
        } else {
            this.mContentText.setVisibility(0);
        }
        if (c07ga.LIZIZ == 2) {
            this.mCenterButton.setVisibility(8);
            Button button = this.mMiddleButton;
            if (button != null) {
                button.setVisibility(8);
                this.mMiddleButtonLine.setVisibility(8);
            }
            this.mTwoButtonLayout.setVisibility(0);
            this.mLeftButton.setText(c07ga.LJFF);
            if (c07ga.LJIIJ != 0) {
                Button button2 = this.mLeftButton;
                button2.setTextAppearance(button2.getContext(), c07ga.LJIIJ);
            }
            this.mRightButton.setText(c07ga.LJII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mLeftButton, new ACListenerS16S0200000_2(c07ga, this, 122));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRightButton, new ACListenerS16S0200000_2(c07ga, this, 123));
        }
        if (!TextUtils.isEmpty(null)) {
            this.mTipText.setVisibility(0);
            this.mTipText.setText((CharSequence) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTipText, null);
        }
        setCanceledOnTouchOutside(c07ga.LJIIIZ);
        setCancelable(true);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, null);
        setOnShowListener(null);
    }

    private void setupViews(int i) {
        this.mTopImageContainer = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._0yo_res_0x7f0aaf5b);
        this.mTopImage = (LiveRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.top_image);
        this.mTopCloseImage = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._0xm_res_0x7f0aaf30);
        this.mTitleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.wfg);
        this.mContentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.wfb);
        this.mCenterButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.we__res_0x7f0a92ef);
        this.mTipText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.we9);
        this.mTwoButtonLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.we_);
        this.mLeftButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.we__res_0x7f0a92f1);
        this.mRightButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.wfa);
        this.mMiddleButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.we__res_0x7f0a92f2);
        this.mMiddleButtonLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.q_v_res_0x7f0a7222);
        if (i == 2) {
            this.mCenterButton.setVisibility(8);
            this.mTwoButtonLayout.setVisibility(0);
            Button button = this.mMiddleButton;
            if (button != null) {
                button.setVisibility(8);
                this.mMiddleButtonLine.setVisibility(8);
            }
        }
    }

    public static StopMirrorDialog newInstance(Context context, int i) {
        return new StopMirrorDialog(context, i);
    }

    public StopMirrorDialog(Context context, int i) {
        super(context, R.style.__res_0x7f120c70);
        this.mContext = context;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3ab6, (ViewGroup) null);
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        setupViews(i);
    }

    public StopMirrorDialog(Context context, C07GA c07ga) {
        super(context, R.style.__res_0x7f120c70);
        this.mContext = context;
        int i = c07ga.LIZJ;
        View viewInflate = LayoutInflater.from(getContext()).inflate(i <= 0 ? R.layout.__res_0x7f0d3ab6 : i, (ViewGroup) null);
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        setupViews(c07ga.LIZIZ);
        initEvents(c07ga);
    }

    public /* synthetic */ StopMirrorDialog(Context context, C07GA c07ga, ACListenerS16S0200000_2 aCListenerS16S0200000_2) {
        this(context, c07ga);
    }
}
