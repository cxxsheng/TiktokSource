package com.bytedance.android.livesdk.chatroom.ui;

import X.C07M0;
import X.C07M1;
import X.C07M2;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C1890807Lz;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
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
public final class AnchorFastMatchGuideDialog extends Dialog {
    public static final C07M0 Companion = new Object() { // from class: X.07M0
    };
    public C07M1 mBackPressedListener;
    public TextView mContentText;
    public Context mContext;
    public Button mLeftButton;
    public C07M2 mOutsideTouchListener;
    public Button mRightButton;
    public View mRootView;
    public TextView mTitleText;
    public LinearLayout mTwoButtonLayout;

    public void com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void reset() {
    }

    public final void setOnBackPressedListener(C07M1 c07m1) {
    }

    public final void setOnDialogOutsideTouchListener(C07M2 c07m2) {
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

    public static final class Builder {
        public final C1890807Lz LIZ;

        public final AnchorFastMatchGuideDialog create() {
            Context context = this.LIZ.LIZ;
            if (context == null) {
                return null;
            }
            return new AnchorFastMatchGuideDialog(context, this.LIZ);
        }

        public final Builder setCanceledOnTouchOutside(boolean z) {
            this.LIZ.LJIIJJI = z;
            return this;
        }

        public final Builder setContent(CharSequence charSequence) {
            this.LIZ.LJ = charSequence;
            return this;
        }

        public final Builder setContentGravity(int i) {
            this.LIZ.LJFF = i;
            return this;
        }

        public final Builder setContentListener(DialogInterface.OnClickListener onClickListener) {
            this.LIZ.LJIIJ = onClickListener;
            return this;
        }

        public final Builder setLayouId(int i) {
            this.LIZ.LIZJ = i;
            return this;
        }

        public final Builder setTitle(CharSequence charSequence) {
            this.LIZ.LIZLLL = charSequence;
            return this;
        }

        public final Builder setLeftButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C1890807Lz c1890807Lz = this.LIZ;
            c1890807Lz.LJI = charSequence;
            c1890807Lz.LJII = onClickListener;
            return this;
        }

        public final Builder setRightButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C1890807Lz c1890807Lz = this.LIZ;
            c1890807Lz.LJIIIIZZ = charSequence;
            c1890807Lz.LJIIIZ = onClickListener;
            return this;
        }

        public Builder(Context context, int i) {
            C1890807Lz c1890807Lz = new C1890807Lz();
            this.LIZ = c1890807Lz;
            c1890807Lz.LIZ = context;
            c1890807Lz.LIZIZ = i;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            Context context = this.mContext;
            Intrinsics.checkNotNull(context);
            layoutParams.width = (int) context.getResources().getDimension(R.dimen.__res_0x7f070d55);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AnchorFastMatchGuideDialog anchorFastMatchGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(anchorFastMatchGuideDialog, false);
        }
        anchorFastMatchGuideDialog.com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AnchorFastMatchGuideDialog anchorFastMatchGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(anchorFastMatchGuideDialog, true);
        }
        anchorFastMatchGuideDialog.com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AnchorFastMatchGuideDialog anchorFastMatchGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(anchorFastMatchGuideDialog, false);
        }
        anchorFastMatchGuideDialog.com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (1 == event.getAction()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            isOutOfBounds(context, event);
        }
        return super.onTouchEvent(event);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_AnchorFastMatchGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private final void setupViews(int i) {
        this.mTitleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.wfg);
        this.mContentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.wfb);
        this.mTwoButtonLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.we_);
        this.mLeftButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.we__res_0x7f0a92f1);
        this.mRightButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.wfa);
        if (i == 1) {
            TextView textView = this.mContentText;
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06225b));
            }
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086c5b);
            TextView textView2 = this.mContentText;
            if (textView2 != null) {
                textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableLJIIJJI, (Drawable) null);
            }
            TextView textView3 = this.mContentText;
            if (textView3 != null) {
                textView3.setCompoundDrawablePadding(C1621630sBy.LIZJ(3.6f));
                return;
            }
            return;
        }
        TextView textView4 = this.mContentText;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062260));
    }

    private final void initEvents(C1890807Lz c1890807Lz) {
        TextView textView;
        TextView textView2 = this.mTitleText;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(c1890807Lz.LIZLLL);
        TextView textView3 = this.mContentText;
        Intrinsics.checkNotNull(textView3);
        textView3.setText(c1890807Lz.LJ);
        TextView textView4 = this.mContentText;
        Intrinsics.checkNotNull(textView4);
        textView4.setGravity(c1890807Lz.LJFF);
        Button button = this.mLeftButton;
        Intrinsics.checkNotNull(button);
        button.setText(c1890807Lz.LJI);
        Button button2 = this.mRightButton;
        Intrinsics.checkNotNull(button2);
        button2.setText(c1890807Lz.LJIIIIZZ);
        TextView textView5 = this.mContentText;
        Intrinsics.checkNotNull(textView5);
        textView5.setText(c1890807Lz.LJ);
        TextView textView6 = this.mContentText;
        Intrinsics.checkNotNull(textView6);
        textView6.setGravity(c1890807Lz.LJFF);
        if (TextUtils.isEmpty(c1890807Lz.LJ)) {
            TextView textView7 = this.mContentText;
            Intrinsics.checkNotNull(textView7);
            textView7.setVisibility(8);
        } else {
            TextView textView8 = this.mContentText;
            Intrinsics.checkNotNull(textView8);
            textView8.setVisibility(0);
        }
        if (c1890807Lz.LIZIZ == 1 && (textView = this.mContentText) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(c1890807Lz, this, 111));
        }
        Button button3 = this.mLeftButton;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS16S0200000_2(c1890807Lz, this, 112));
        }
        Button button4 = this.mRightButton;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS16S0200000_2(c1890807Lz, this, 113));
        }
        setCanceledOnTouchOutside(c1890807Lz.LJIIJJI);
        setCancelable(true);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, null);
        setOnShowListener(null);
    }

    public AnchorFastMatchGuideDialog(Context context, C1890807Lz c1890807Lz) {
        super(context, R.style.__res_0x7f120bfa);
        this.mContext = context;
        int i = c1890807Lz.LIZJ;
        View viewInflate = LayoutInflater.from(getContext()).inflate(i <= 0 ? R.layout.__res_0x7f0d3ad3 : i, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        setupViews(c1890807Lz.LIZIZ);
        initEvents(c1890807Lz);
    }

    public AnchorFastMatchGuideDialog(Context context, int i) {
        super(context, R.style.__res_0x7f120bfa);
        this.mContext = context;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3ad3, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        setupViews(i);
    }

    private final boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        int width;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context).getScaledWindowTouchSlop();
        if (getWindow() == null) {
            return true;
        }
        Window window = getWindow();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (window == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null) {
            return true;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
        }
        int i = -scaledWindowTouchSlop;
        if (x < i || y < i) {
            return true;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            width = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth();
        } else {
            width = scaledWindowTouchSlop;
        }
        if (x > width) {
            return true;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            scaledWindowTouchSlop = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight();
        }
        if (y > scaledWindowTouchSlop) {
            return true;
        }
        return false;
    }
}
