package com.bytedance.android.ec.opt.prerender;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C351100Dir;
import X.ViewOnClickListenerC1225404k5;
import Y.ACListenerS43S0100000_6;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.opt.prerender.PrerenderDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PrerenderDialog extends AppCompatDialog {
    public static final C351100Dir Companion = new Object() { // from class: X.0Dir
    };
    public final Lazy container$delegate;
    public int contentHeight;
    public boolean doingAnimator;
    public HideListener hideListener;
    public boolean hideOnClickShadow;
    public boolean hideOnKeyBack;
    public final Handler mainHandler;
    public final boolean needAdaptTranslucent;
    public ShadowViewClickListener shadowClickListener;
    public ShowListener showListener;
    public int state;
    public final int theme;
    public int windowAnimations;
    public long windowAnimationsTime;

    public interface HideListener {
        void onHideFinished();

        void onHideStarted();
    }

    /* loaded from: classes52.dex */
    public interface ShadowViewClickListener {
        void onShadowViewClick();
    }

    public interface ShowListener {
        void onPreShow();

        void onShowFinished();

        void onShowStarted();
    }

    public final HideListener getHideListener() {
        return this.hideListener;
    }

    public final boolean getHideOnClickShadow() {
        return this.hideOnClickShadow;
    }

    public final boolean getHideOnKeyBack() {
        return this.hideOnKeyBack;
    }

    public final ShadowViewClickListener getShadowClickListener() {
        return this.shadowClickListener;
    }

    public final ShowListener getShowListener() {
        return this.showListener;
    }

    public final int getWindowAnimations() {
        return this.windowAnimations;
    }

    public final long getWindowAnimationsTime() {
        return this.windowAnimationsTime;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.state = 3;
        super.dismiss();
    }

    private final FrameLayout getContainer() {
        return (FrameLayout) this.container$delegate.getValue();
    }

    public final boolean isDismissed() {
        if (this.state == 3) {
            return true;
        }
        return false;
    }

    public final boolean isHidden() {
        if (this.state == 2) {
            return true;
        }
        return false;
    }

    @Override // android.app.Dialog
    public boolean isShowing() {
        if (this.state == 1 && super.isShowing()) {
            return true;
        }
        return false;
    }

    public final void prepare() {
        this.state = 2;
        INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        super.hide();
    }

    private final void hideAnimatorUseSystem() {
        if (!this.doingAnimator) {
            this.doingAnimator = true;
            super.hide();
            HideListener hideListener = this.hideListener;
            if (hideListener != null) {
                hideListener.onHideStarted();
            }
            this.mainHandler.postDelayed(new Runnable() { // from class: X.0O4r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PrerenderDialog prerenderDialog = this.a;
                    prerenderDialog.doingAnimator = false;
                    PrerenderDialog.HideListener hideListener2 = prerenderDialog.getHideListener();
                    if (hideListener2 != null) {
                        hideListener2.onHideFinished();
                    }
                }
            }, this.windowAnimationsTime);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void hide() {
        if (isShowing()) {
            this.state = 2;
            if (this.windowAnimations != -1) {
                hideAnimatorUseSystem();
                return;
            }
            throw new Exception("[Django] >> PrerenderDialog: windowAnimations is null");
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (isShowing()) {
            if (this.hideOnKeyBack) {
                hide();
            } else {
                dismiss();
            }
        }
    }

    private final void showAnimatorUseSystem() {
        if (!this.doingAnimator) {
            this.doingAnimator = true;
            ShowListener showListener = this.showListener;
            if (showListener != null) {
                showListener.onPreShow();
            }
            INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
            ShowListener showListener2 = this.showListener;
            if (showListener2 != null) {
                showListener2.onShowStarted();
            }
            this.mainHandler.postDelayed(new Runnable() { // from class: X.0O4s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PrerenderDialog prerenderDialog = this.a;
                    prerenderDialog.doingAnimator = false;
                    PrerenderDialog.ShowListener showListener3 = prerenderDialog.getShowListener();
                    if (showListener3 != null) {
                        showListener3.onShowFinished();
                    }
                }
            }, this.windowAnimationsTime);
        }
    }

    @Override // android.app.Dialog
    public void show() throws Exception {
        if (!isHidden() && !isDismissed()) {
            return;
        }
        this.state = 1;
        if (this.windowAnimations != -1) {
            showAnimatorUseSystem();
            return;
        }
        throw new Exception("[Django] >> PrerenderDialog: windowAnimations is null");
    }

    public final void setHideListener(HideListener hideListener) {
        this.hideListener = hideListener;
    }

    public final void setHideOnClickShadow(boolean z) {
        this.hideOnClickShadow = z;
    }

    public final void setHideOnKeyBack(boolean z) {
        this.hideOnKeyBack = z;
    }

    public final void setShadowClickListener(ShadowViewClickListener shadowViewClickListener) {
        this.shadowClickListener = shadowViewClickListener;
    }

    public final void setShowListener(ShowListener showListener) {
        this.showListener = showListener;
    }

    public final void setWindowAnimations(int i) {
        this.windowAnimations = i;
    }

    public final void setWindowAnimationsTime(long j) {
        this.windowAnimationsTime = j;
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    @Deprecated(message = "AsyncInflate", replaceWith = @ReplaceWith(expression = "setContentView(view: View)", imports = {}))
    public void setContentView(int i) throws Exception {
        throw new Exception("请使用 setContentView(view: View)，在外部使用 AsyncInflate 初始化布局。");
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_ec_opt_prerender_PrerenderDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) throws Exception {
        int dimensionPixelSize;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.needAdaptTranslucent && this.contentHeight <= 0) {
            throw new Exception("[Django] >> content height is 0");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, ViewOnClickListenerC1225404k5.a);
        try {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getContext().getResources(), "status_bar_height", "dimen", "android"));
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.op.pre7.pre130", "secon2v", "java/lang/Error", ProfileManager.VERSION);
            dimensionPixelSize = 48;
        }
        getContainer().addView(view, new FrameLayout.LayoutParams(-1, this.contentHeight, 80));
        setCancelable(false);
        Window window = getWindow();
        if (window != null) {
            if (this.theme != 0) {
                if (this.needAdaptTranslucent) {
                    window.setContentView(getContainer(), new ViewGroup.LayoutParams(-1, -1));
                } else {
                    window.setLayout(-1, ECDisplayUtils.getFullActivityHeight(getContext()) - dimensionPixelSize);
                    window.setContentView(getContainer(), new ViewGroup.LayoutParams(-1, -1));
                }
            } else {
                window.setContentView(getContainer(), new ViewGroup.LayoutParams(-1, getContext().getResources().getDisplayMetrics().heightPixels - dimensionPixelSize));
                window.setLayout(-1, -2);
            }
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setSoftInputMode(48);
            int i = this.windowAnimations;
            if (i != -1) {
                window.setWindowAnimations(i);
            }
        }
    }

    public final void setContentView(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.contentHeight = i;
        if (!this.needAdaptTranslucent && i <= 0) {
            throw new Exception("[Django] >> content height is 0");
        }
        setContentView(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrerenderDialog(final Context context, int i, boolean z) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.theme = i;
        this.needAdaptTranslucent = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PrerenderDialog_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        this.container$delegate = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.ec.opt.prerender.PrerenderDialog$container$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                FrameLayout frameLayout = new FrameLayout(context);
                PrerenderDialog prerenderDialog = this;
                frameLayout.setBackgroundColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS43S0100000_6(prerenderDialog, 20));
                return frameLayout;
            }
        });
        this.state = 3;
        this.windowAnimations = -1;
        this.windowAnimationsTime = 300L;
    }
}
