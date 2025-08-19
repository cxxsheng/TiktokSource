package com.bytedance.android.live.livepkaudience.dialog;

import X.AbstractC1587160rIN;
import X.C1254790ieI;
import X.C1577860r3N;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296910Bde;
import X.C296920Bdf;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class FloatCommentDialog extends AlertDialog {
    public static boolean fold;
    public final DataCenter dataCenter;
    public boolean isAnimating;
    public static final C296910Bde Companion = new Object() { // from class: X.0Bde
    };
    public static int dialogX = (int) C1621630sBy.LIZIZ(12.0f);
    public static int dialogY = (int) C1621630sBy.LIZIZ(120.0f);
    public static int detailContainerHeight = (int) C1621630sBy.LIZIZ(137.0f);
    public static boolean shouldReportAreaShowWhenInit = true;

    private final void logInteractAreaShow() {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1577860r3N c1577860r3N = new C1577860r3N();
        c1577860r3N.LIZ(AbstractC1587160rIN.class, C296920Bdf.LIZIZ, false);
        rxBusLIZJ.LIZ(c1577860r3N);
    }

    private final void initTextMessage() {
        IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.LJIIJ(IPublicScreenService.class);
        DataCenter dataCenter = this.dataCenter;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((ViewGroup) findViewById(R.id.fx7)).addView(iPublicScreenService.createFloatTextMessageView(dataCenter, context, true), -1, -1);
        if (shouldReportAreaShowWhenInit) {
            logInteractAreaShow();
            shouldReportAreaShowWhenInit = false;
        }
    }

    public final void hiddenDetailWithOutAnimate() {
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.fx7).getLayoutParams();
        layoutParams.height = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.fx7), layoutParams);
        fold = true;
        Window window = getWindow();
        if (window != null) {
            window.setLayout((int) C1621630sBy.LIZIZ(228.0f), (int) C1621630sBy.LIZIZ(28.0f));
        }
    }

    @Override // android.app.Dialog
    public void show() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1577860r3N c1577860r3N = new C1577860r3N();
        c1577860r3N.LIZ(AbstractC1587160rIN.class, C296920Bdf.LIZIZ, true);
        rxBusLIZJ.LIZ(c1577860r3N);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AlertDialog alertDialog) {
        super.show();
        DialogLancet.injectIfEnable(alertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        C1254790ieI.LIZ(alertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AlertDialog alertDialog) {
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(alertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(alertDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(alertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AlertDialog alertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        } else {
            ModalEventMonitor.record(3, alertDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        }
    }

    public final void animateClose(final View view) {
        ValueAnimator valueAnimatorCreateDropAnimator = createDropAnimator(view, detailContainerHeight, 0);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorCreateDropAnimator, new AnimatorListenerAdapter() { // from class: X.059K
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Window window = this.a.getWindow();
                if (window != null) {
                    window.setLayout((int) C1621630sBy.LIZIZ(228.0f), (int) C1621630sBy.LIZIZ(28.0f));
                }
                view.setVisibility(8);
                this.a.isAnimating = false;
            }
        });
        valueAnimatorCreateDropAnimator.start();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AlertDialog alertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(alertDialog);
        if (alertDialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((alertDialog instanceof BottomSheetDialog) || (alertDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (alertDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(alertDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(alertDialog);
    }

    public final void animateOpen(View view) {
        view.setVisibility(0);
        Window window = getWindow();
        if (window != null) {
            window.setLayout((int) C1621630sBy.LIZIZ(228.0f), (int) C1621630sBy.LIZIZ(200.0f));
        }
        ValueAnimator valueAnimatorCreateDropAnimator = createDropAnimator(view, 0, detailContainerHeight);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorCreateDropAnimator, new AnimatorListenerAdapter() { // from class: X.059J
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.isAnimating = false;
            }
        });
        valueAnimatorCreateDropAnimator.start();
        logInteractAreaShow();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_dialog_FloatCommentDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((alertDialog instanceof Dialog) && alertDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(alertDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
                c2252541CzJ.LJIIIIZZ(alertDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(alertDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (alertDialog instanceof Dialog) && alertDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(alertDialog));
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        WindowManager.LayoutParams attributes3;
        WindowManager.LayoutParams attributes4;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3e3b);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 8);
        }
        Window window4 = getWindow();
        if (window4 != null && (attributes4 = window4.getAttributes()) != null) {
            attributes4.width = (int) C1621630sBy.LIZIZ(228.0f);
        }
        Window window5 = getWindow();
        if (window5 != null && (attributes3 = window5.getAttributes()) != null) {
            attributes3.height = (int) C1621630sBy.LIZIZ(200.0f);
        }
        Window window6 = getWindow();
        if (window6 != null && (attributes2 = window6.getAttributes()) != null) {
            attributes2.x = dialogX;
        }
        Window window7 = getWindow();
        if (window7 != null && (attributes = window7.getAttributes()) != null) {
            attributes.y = dialogY;
        }
        Window window8 = getWindow();
        if (window8 != null) {
            window8.setGravity(51);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c62), new ACListenerS40S0100000_2(this, 436));
        initTextMessage();
    }

    public FloatCommentDialog(Context context, DataCenter dataCenter) {
        super(context);
        this.dataCenter = dataCenter;
    }

    private final ValueAnimator createDropAnimator(View view, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 32));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }
}
