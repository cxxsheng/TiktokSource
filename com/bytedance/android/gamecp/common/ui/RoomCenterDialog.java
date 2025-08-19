package com.bytedance.android.gamecp.common.ui;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1889907Lq;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC1890207Lt;
import X.InterfaceC1890307Lu;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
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
public class RoomCenterDialog extends Dialog {
    public InterfaceC1890207Lt mBackPressedListener;
    public Button mCenterButton;
    public TextView mContentText;
    public Context mContext;
    public Button mLeftButton;
    public Button mMiddleButton;
    public View mMiddleButtonLine;
    public InterfaceC1890307Lu mOutsideTouchListener;
    public Button mRightButton;
    public View mRootView;
    public TextView mTipText;
    public TextView mTitleText;
    public HSImageView mTopCloseImage;
    public LiveRoundImageView mTopImage;
    public RelativeLayout mTopImageContainer;
    public LinearLayout mTwoButtonLayout;

    public void com_bytedance_android_gamecp_common_ui_RoomCenterDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_common_ui_RoomCenterDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_common_ui_RoomCenterDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void reset() {
    }

    public void setOnBackPressedListener(InterfaceC1890207Lt interfaceC1890207Lt) {
    }

    public void setOnDialogOutsideTouchListener(InterfaceC1890307Lu interfaceC1890307Lu) {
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

    public LiveRoundImageView getTopImage() {
        this.mTopImageContainer.setVisibility(0);
        return this.mTopImage;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = (int) this.mContext.getResources().getDimension(R.dimen.__res_0x7f070605);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public void setCenterButtonListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCenterButton, onClickListener);
    }

    public void setupTopImageAction(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTopImage, onClickListener);
    }

    public void updateCenterButton(String str) {
        this.mCenterButton.setText(str);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RoomCenterDialog roomCenterDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(roomCenterDialog, false);
        }
        roomCenterDialog.com_bytedance_android_gamecp_common_ui_RoomCenterDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RoomCenterDialog roomCenterDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(roomCenterDialog, true);
        }
        roomCenterDialog.com_bytedance_android_gamecp_common_ui_RoomCenterDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RoomCenterDialog roomCenterDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(roomCenterDialog, false);
        }
        roomCenterDialog.com_bytedance_android_gamecp_common_ui_RoomCenterDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (1 == motionEvent.getAction()) {
            isOutOfBounds(getContext(), motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void updateMessage(CharSequence charSequence) {
        this.mContentText.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.mContentText.setVisibility(0);
        }
    }

    public void updateTitle(CharSequence charSequence) {
        this.mTitleText.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.mTitleText.setVisibility(0);
        }
    }

    public void updateTopImage(Uri uri) {
        if (uri != null) {
            this.mTopImage.setVisibility(0);
            this.mTopImage.setImageURI(uri);
        } else {
            this.mTopImage.setVisibility(8);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_RoomCenterDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        if (i == 1) {
            this.mCenterButton.setVisibility(0);
            this.mTwoButtonLayout.setVisibility(8);
            return;
        }
        if (i == 2) {
            this.mCenterButton.setVisibility(8);
            this.mTwoButtonLayout.setVisibility(0);
            Button button = this.mMiddleButton;
            if (button == null) {
                return;
            }
            button.setVisibility(8);
            this.mMiddleButtonLine.setVisibility(8);
            return;
        }
        if (i != 3) {
            return;
        }
        this.mCenterButton.setVisibility(8);
        this.mTwoButtonLayout.setVisibility(0);
    }

    private void initEvents(C1889907Lq c1889907Lq) {
        this.mTitleText.setText(c1889907Lq.LIZJ);
        if (TextUtils.isEmpty(c1889907Lq.LIZJ)) {
            this.mTitleText.setVisibility(8);
        } else {
            this.mTitleText.setVisibility(0);
        }
        this.mContentText.setText(c1889907Lq.LIZLLL);
        this.mContentText.setGravity(c1889907Lq.LJ);
        if (TextUtils.isEmpty(c1889907Lq.LIZLLL)) {
            this.mContentText.setVisibility(8);
        } else {
            this.mContentText.setVisibility(0);
        }
        int i = c1889907Lq.LIZIZ;
        if (i == 1) {
            this.mCenterButton.setVisibility(0);
            this.mTwoButtonLayout.setVisibility(8);
            this.mCenterButton.setText((CharSequence) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCenterButton, new ACListenerS40S0100000_2(this, c1889907Lq, 130));
        } else if (i == 2) {
            this.mCenterButton.setVisibility(8);
            Button button = this.mMiddleButton;
            if (button != null) {
                button.setVisibility(8);
                this.mMiddleButtonLine.setVisibility(8);
            }
            this.mTwoButtonLayout.setVisibility(0);
            this.mLeftButton.setText(c1889907Lq.LJFF);
            this.mRightButton.setText(c1889907Lq.LJII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mLeftButton, new ACListenerS16S0200000_2(c1889907Lq, this, 42));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRightButton, new ACListenerS16S0200000_2(c1889907Lq, this, 43));
        } else if (i == 3) {
            this.mCenterButton.setVisibility(8);
            this.mTwoButtonLayout.setVisibility(0);
            this.mLeftButton.setText(c1889907Lq.LJFF);
            this.mMiddleButton.setText((CharSequence) null);
            this.mRightButton.setText(c1889907Lq.LJII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mLeftButton, new ACListenerS16S0200000_2(c1889907Lq, this, 44));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mMiddleButton, new ACListenerS40S0100000_2(this, c1889907Lq, 131));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRightButton, new ACListenerS16S0200000_2(c1889907Lq, this, 45));
        }
        if (!TextUtils.isEmpty(null)) {
            this.mTipText.setVisibility(0);
            this.mTipText.setText((CharSequence) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTipText, null);
        }
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, c1889907Lq.LJIIIZ);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, null);
        setOnShowListener(null);
    }

    public static RoomCenterDialog newInstance(Context context, int i) {
        return new RoomCenterDialog(context, i);
    }

    public void setupTwoButtonAction(View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mLeftButton, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRightButton, onClickListener2);
    }

    public void updateCenterButton(boolean z, String str) {
        this.mCenterButton.setEnabled(z);
        this.mCenterButton.setText(str);
    }

    public void updateTwoButtonText(CharSequence charSequence, CharSequence charSequence2) {
        this.mLeftButton.setText(charSequence);
        this.mRightButton.setText(charSequence2);
    }

    public void updateBottomTips(CharSequence charSequence, View.OnClickListener onClickListener) {
        this.mTipText.setText(charSequence);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTipText, onClickListener);
        if (!TextUtils.isEmpty(charSequence)) {
            this.mTipText.setVisibility(0);
        }
    }

    public RoomCenterDialog(Context context, C1889907Lq c1889907Lq) {
        super(context, R.style.__res_0x7f12081d);
        this.mContext = context;
        c1889907Lq.getClass();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13b5, (ViewGroup) null);
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        setupViews(c1889907Lq.LIZIZ);
        initEvents(c1889907Lq);
    }

    private boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context).getScaledWindowTouchSlop();
        if (getWindow() == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()) == null) {
            return true;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        int i = -scaledWindowTouchSlop;
        if (x < i || y < i || x > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + scaledWindowTouchSlop || y > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() + scaledWindowTouchSlop) {
            return true;
        }
        return false;
    }

    public RoomCenterDialog(Context context, int i) {
        super(context, R.style.__res_0x7f12081d);
        this.mContext = context;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13b5, (ViewGroup) null);
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        setupViews(i);
    }

    public /* synthetic */ RoomCenterDialog(Context context, C1889907Lq c1889907Lq, ACListenerS40S0100000_2 aCListenerS40S0100000_2) {
        this(context, c1889907Lq);
    }

    public void updateIllegalDialogTip(boolean z, CharSequence charSequence, View.OnClickListener onClickListener) {
        if (z) {
            this.mTipText.setVisibility(0);
            this.mTipText.setText(charSequence);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTipText, onClickListener);
            return;
        }
        this.mTipText.setVisibility(8);
    }
}
