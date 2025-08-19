package com.bytedance.android.anniex.container.popup;

import X.C1254790ieI;
import X.C184M;
import X.C184N;
import X.C184O;
import X.C184P;
import X.C184S;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.R;
import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.popup.PopupCloseType;
import com.bytedance.android.anniex.container.view.LimitedHeightFrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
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
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class SheetBaseDialog extends AppCompatDialog {
    public static final C184P Companion = new Object() { // from class: X.184P
    };
    public SheetBaseBehavior<?> behavior;
    public LimitedHeightFrameLayout bottomSheetView;
    public boolean cancelable;
    public boolean disableTouchOutsideA11yFocus;
    public final int initWindowWidth;
    public boolean isLandscape;
    public boolean isPad;
    public C184S mBottomSheetPullUpProcessor;
    public C184N mBottomSheetSlideProcessor;
    public boolean mCanceledOnTouchOutside;
    public boolean mCanceledOnTouchOutsideSet;
    public boolean mEnablePullUp;
    public Animator mExitAnimator;
    public C184O mLiveBottomSheetOutsideListener;
    public final C184M mSheetCallback;
    public C184M mStateCallback;
    public View mTargetExitAnimationView;
    public boolean popupEnable;
    public ArrayList<C184M> stateCallbackList;
    public View touchOutsideView;
    public final boolean transStatusBar;
    public final boolean uniformStyleAdapter;
    public int webViewCollapsedHeight;

    public boolean getPopupEnable() {
        return this.popupEnable;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void hide() {
        super.hide();
    }

    public final boolean isLandscape() {
        return this.isLandscape;
    }

    public final boolean isPad() {
        return this.isPad;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        cancelWithCloseType(PopupCloseType.SYSTEM_BACK);
    }

    private final boolean shouldTransStatusBar() {
        if (!this.isPad && !this.transStatusBar) {
            return false;
        }
        return true;
    }

    public final Integer getCollapsedPxHeight() {
        if (this.mEnablePullUp) {
            return Integer.valueOf(this.webViewCollapsedHeight);
        }
        return null;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.mExitAnimator;
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        this.mExitAnimator = null;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            Intrinsics.checkNotNull(sheetBaseBehavior);
            sheetBaseBehavior.setState(3);
            if (this.mEnablePullUp) {
                SheetBaseBehavior<?> sheetBaseBehavior2 = this.behavior;
                Intrinsics.checkNotNull(sheetBaseBehavior2);
                sheetBaseBehavior2.setState(4);
            }
        }
    }

    private final void adjustStatusBar() {
        if (shouldTransStatusBar()) {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 67108864);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setStatusBarColor(0);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window4, 1024);
            }
        }
    }

    private final boolean shouldWindowCloseOnTouchOutside() {
        if (!this.mCanceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "getContext().obtainStyle…ndowCloseOnTouchOutside))");
            this.mCanceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.mCanceledOnTouchOutsideSet = true;
        }
        return this.mCanceledOnTouchOutside;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.cancelable && isShowing() && shouldWindowCloseOnTouchOutside()) {
            super.cancel();
            return;
        }
        C184O c184o = this.mLiveBottomSheetOutsideListener;
        if (c184o == null) {
            return;
        }
        Intrinsics.checkNotNull(c184o);
        c184o.LIZ();
        C184O c184o2 = this.mLiveBottomSheetOutsideListener;
        Intrinsics.checkNotNull(c184o2);
        c184o2.LIZIZ(false, PopupCloseType.UNKNOWN);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Animator animator = this.mExitAnimator;
        if (animator != null) {
            Intrinsics.checkNotNull(animator);
            if (animator.isRunning()) {
                return;
            }
            Animator animator2 = this.mExitAnimator;
            Intrinsics.checkNotNull(animator2);
            TimonTransmit.android_animation_Animator_addListener(animator2, new Animator.AnimatorListener() { // from class: X.184I
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.mTargetExitAnimationView;
                    if (view != null) {
                        Intrinsics.checkNotNull(view);
                        view.setVisibility(8);
                    }
                    super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.mTargetExitAnimationView;
                    if (view != null) {
                        Intrinsics.checkNotNull(view);
                        view.setVisibility(8);
                    }
                    super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                }
            });
            Animator animator3 = this.mExitAnimator;
            Intrinsics.checkNotNull(animator3);
            animator3.start();
            return;
        }
        super.dismiss();
    }

    public final void setLandscape(boolean z) {
        this.isLandscape = z;
    }

    public final void setLiveBottomSheetOutsideListener(C184O c184o) {
        this.mLiveBottomSheetOutsideListener = c184o;
    }

    public final void setPad(boolean z) {
        this.isPad = z;
    }

    public void setPopupEnable(boolean z) {
        this.popupEnable = z;
    }

    public final void setStateCallback(C184M c184m) {
        this.mStateCallback = c184m;
    }

    public static void INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        adjustStatusBar();
    }

    public static void INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    private final void setHideAble(boolean z) {
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            Intrinsics.checkNotNull(sheetBaseBehavior);
            sheetBaseBehavior.a = z;
        }
    }

    public final void addStateCallback(C184M c184m) {
        if (c184m != null && !this.stateCallbackList.contains(c184m)) {
            this.stateCallbackList.add(c184m);
        }
    }

    public final void removeStateCallback(C184M c184m) {
        if (c184m != null && this.stateCallbackList.contains(c184m)) {
            this.stateCallbackList.remove(c184m);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
    }

    public final void setPeekHeight(int i) {
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            Intrinsics.checkNotNull(sheetBaseBehavior);
            sheetBaseBehavior.setPeekHeight(i);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    private final void disableTouchOutsizeA11yFocus(boolean z) {
        this.disableTouchOutsideA11yFocus = z;
        View view = this.touchOutsideView;
        if (view != null) {
            if (z) {
                view.setFocusable(false);
                view.setImportantForAccessibility(2);
            } else {
                view.setFocusable(true);
                view.setImportantForAccessibility(1);
            }
        }
    }

    public final void setBottomSheetPullUpProcessor(final C184S bottomSheetPullUpProcessor) {
        Intrinsics.checkNotNullParameter(bottomSheetPullUpProcessor, "bottomSheetPullUpProcessor");
        this.mBottomSheetPullUpProcessor = new C184S() { // from class: X.184R
            @Override // X.C184S
            public final boolean LIZIZ() {
                return bottomSheetPullUpProcessor.LIZIZ();
            }

            @Override // X.C184S
            public final boolean LJ() {
                return bottomSheetPullUpProcessor.LJ();
            }

            @Override // X.C184S
            public final boolean LIZ() {
                if (bottomSheetPullUpProcessor.LIZ() && this.getPopupEnable()) {
                    return true;
                }
                return false;
            }

            @Override // X.C184S
            public final boolean LIZJ() {
                if (bottomSheetPullUpProcessor.LIZ() && bottomSheetPullUpProcessor.LIZJ()) {
                    return true;
                }
                return false;
            }

            @Override // X.C184S
            public final boolean LIZLLL() {
                if (bottomSheetPullUpProcessor.LIZ() && bottomSheetPullUpProcessor.LIZLLL()) {
                    return true;
                }
                return false;
            }

            @Override // X.C184S
            public final boolean inIgnoreArea(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return bottomSheetPullUpProcessor.inIgnoreArea(event);
            }
        };
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            Intrinsics.checkNotNull(sheetBaseBehavior);
            sheetBaseBehavior.e = this.mBottomSheetPullUpProcessor;
        }
    }

    public final void setSheetSlideProcessor(final C184N bottomSheetSlideProcessor) {
        Intrinsics.checkNotNullParameter(bottomSheetSlideProcessor, "bottomSheetSlideProcessor");
        this.mBottomSheetSlideProcessor = new C184N() { // from class: X.184K
            @Override // X.C184N
            public final boolean LIZIZ() {
                if (!bottomSheetSlideProcessor.LIZIZ() && this.getPopupEnable() && !this.isPad()) {
                    return false;
                }
                return true;
            }

            @Override // X.C184N
            public final boolean LIZ(int i) {
                return bottomSheetSlideProcessor.LIZ(i);
            }

            @Override // X.C184N
            public final boolean LIZJ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return bottomSheetSlideProcessor.LIZJ(event);
            }
        };
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            Intrinsics.checkNotNull(sheetBaseBehavior);
            sheetBaseBehavior.d = this.mBottomSheetSlideProcessor;
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public final void cancelWithCloseType(PopupCloseType popupCloseType) {
        if (this.cancelable && isShowing() && shouldWindowCloseOnTouchOutside()) {
            super.cancel();
            return;
        }
        C184O c184o = this.mLiveBottomSheetOutsideListener;
        if (c184o != null) {
            Intrinsics.checkNotNull(c184o);
            c184o.LIZ();
        }
        C184O c184o2 = this.mLiveBottomSheetOutsideListener;
        if (c184o2 == null || popupCloseType == null) {
            return;
        }
        Intrinsics.checkNotNull(c184o2);
        c184o2.LIZIZ(shouldWindowCloseOnTouchOutside(), popupCloseType);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.mLiveBottomSheetOutsideListener != null && 1 == event.getAction()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext()");
            if (isOutOfBounds(context, event)) {
                C184O c184o = this.mLiveBottomSheetOutsideListener;
                Intrinsics.checkNotNull(c184o);
                shouldWindowCloseOnTouchOutside();
                c184o.LIZ();
                C184O c184o2 = this.mLiveBottomSheetOutsideListener;
                Intrinsics.checkNotNull(c184o2);
                c184o2.LIZIZ(shouldWindowCloseOnTouchOutside(), PopupCloseType.CLICK_MASK);
            }
        }
        return super.onTouchEvent(event);
    }

    public final void onViewCreated(View view) {
        LimitedHeightFrameLayout limitedHeightFrameLayout;
        if (view != null && this.isPad && !this.uniformStyleAdapter) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
            }
            if ((view instanceof LimitedHeightFrameLayout) && (limitedHeightFrameLayout = (LimitedHeightFrameLayout) view) != null) {
                limitedHeightFrameLayout.setMaxHeight(0);
            }
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        if (IConditionCallKt.disableTouchOutsizeA11yFocusFix()) {
            disableTouchOutsizeA11yFocus(true);
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        Object objCreateFailure;
        super.setCancelable(z);
        if (this.cancelable != z) {
            this.cancelable = z;
            SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
            if (sheetBaseBehavior != null) {
                Intrinsics.checkNotNull(sheetBaseBehavior);
                sheetBaseBehavior.a = z;
            }
        }
        if (!z && IConditionCallKt.enableAnnieXDialogHideAbleFix()) {
            try {
                setHideAble(true);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.po.she4", "secan4", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.cancelable) {
            this.cancelable = true;
        }
        this.mCanceledOnTouchOutside = z;
        this.mCanceledOnTouchOutsideSet = true;
        View view = this.touchOutsideView;
        if (view != null) {
            if (IConditionCallKt.disableTouchOutsizeA11yFocusFix()) {
                if (z && !this.disableTouchOutsideA11yFocus) {
                    view.setImportantForAccessibility(1);
                    view.setFocusable(true);
                    return;
                } else {
                    view.setImportantForAccessibility(2);
                    view.setFocusable(false);
                    return;
                }
            }
            if (z) {
                view.setImportantForAccessibility(1);
                view.setFocusable(true);
            } else {
                view.setImportantForAccessibility(2);
                view.setFocusable(false);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    public static void INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_anniex_container_popup_SheetBaseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    @Override // android.app.Dialog
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        try {
            if (IConditionCallKt.enableDialogRestoreInstanceState()) {
                savedInstanceState.remove("android:dialogShowing");
                savedInstanceState.remove("android:dialogHierarchy");
            }
            super.onRestoreInstanceState(savedInstanceState);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.po.she4", "ores7ins1sta1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRestoreInstanceState error====");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.e("SheetBaseDialog", StringBuilderCache.release(sb), null, null);
        }
    }

    public final void injectExitAnimator(Animator animator, View targetView) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.mExitAnimator = animator;
        this.mTargetExitAnimationView = targetView;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    private final boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int i;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context).getScaledWindowTouchSlop();
        if (getWindow() == null || (window = getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || x < (i = -scaledWindowTouchSlop) || y < i || x > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + scaledWindowTouchSlop || y > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() + scaledWindowTouchSlop) {
            return true;
        }
        return false;
    }

    public final void setEnablePullUp(boolean z, int i, int i2) {
        this.mEnablePullUp = z;
        if (i2 > 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext()");
            this.webViewCollapsedHeight = UIUtils.LIZIZ(i - i2, context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.view.View wrapInBottomSheet(int r10, android.view.View r11, android.view.ViewGroup.LayoutParams r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.container.popup.SheetBaseDialog.wrapInBottomSheet(int, android.view.View, android.view.ViewGroup$LayoutParams):android.view.View");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetBaseDialog(Context context, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        super(context, com.ss.android.ugc.aweme.R.style.__res_0x7f12060e);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isLandscape = z;
        this.isPad = z2;
        this.transStatusBar = z3;
        this.uniformStyleAdapter = z4;
        this.initWindowWidth = i;
        this.cancelable = true;
        this.popupEnable = true;
        this.mCanceledOnTouchOutside = true;
        this.stateCallbackList = new ArrayList<>();
        this.mBottomSheetSlideProcessor = new C184N() { // from class: X.184J
            @Override // X.C184N
            public final boolean LIZ(int i2) {
                return true;
            }

            @Override // X.C184N
            public final boolean LIZIZ() {
                if (this.LIZ.getPopupEnable() && !this.LIZ.isPad()) {
                    return false;
                }
                return true;
            }

            @Override // X.C184N
            public final boolean LIZJ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }
        };
        this.mBottomSheetPullUpProcessor = new C184S() { // from class: X.184L
            @Override // X.C184S
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C184S
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C184S
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C184S
            public final boolean LJ() {
                return true;
            }

            @Override // X.C184S
            public final boolean LIZ() {
                return !this.LIZ.getPopupEnable();
            }

            @Override // X.C184S
            public final boolean inIgnoreArea(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }
        };
        this.webViewCollapsedHeight = UIUtils.LIZIZ(484, context);
        this.mSheetCallback = new C184M() { // from class: X.184G
            @Override // X.C184M
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                C184M c184m = this.LIZ.mStateCallback;
                if (c184m != null) {
                    c184m.LIZ(bottomSheet, f);
                }
                Iterator<C184M> it = this.LIZ.stateCallbackList.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(bottomSheet, f);
                }
            }

            @Override // X.C184M
            public final void onStateChanged(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i2 == 5) {
                    this.LIZ.cancelWithCloseType(PopupCloseType.PULL_DOWN);
                }
                C184M c184m = this.LIZ.mStateCallback;
                if (c184m != null) {
                    Intrinsics.checkNotNull(c184m);
                    c184m.onStateChanged(bottomSheet, i2);
                }
                Iterator<C184M> it = this.LIZ.stateCallbackList.iterator();
                while (it.hasNext()) {
                    it.next().onStateChanged(bottomSheet, i2);
                }
            }
        };
    }
}
