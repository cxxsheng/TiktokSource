package com.bytedance.android.livesdk.gift.platform.business.effect.giftview.effectDialog;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C1638650sdQ;
import X.C1865307Ce;
import X.C21223317um;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C658270Pl8;
import X.C818860VxZ;
import X.InterfaceC20938116ps;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GiftTrayDialog extends Dialog {
    public final Activity activity;
    public FrameLayout trayContainer;

    public void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final ViewGroup provideContainer() {
        return this.trayContainer;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        adjustTrayHeight();
    }

    private final void adjustTrayHeight() {
        WindowManager.LayoutParams attributes = null;
        if (((List) C1638650sdQ.LJJIIZ.getValue(null, C1638650sdQ.LIZ[29])).contains(Integer.valueOf(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene()))) {
            Window window = getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                attributes.height = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ba7);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GiftTrayDialog giftTrayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(giftTrayDialog, false);
        }
        giftTrayDialog.com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GiftTrayDialog giftTrayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(giftTrayDialog, true);
        }
        giftTrayDialog.com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GiftTrayDialog giftTrayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(giftTrayDialog, false);
        }
        giftTrayDialog.com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!super.onTouchEvent(ev) && !passThroughEvent(ev)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftTrayDialog(Context context) {
        Activity activity;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.activity = activity;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_effectDialog_GiftTrayDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private final boolean passThroughEvent(MotionEvent motionEvent) {
        MotionEvent motionEventObtain;
        boolean zDispatchTouchEvent = false;
        if (motionEvent.getPointerCount() >= 2) {
            return false;
        }
        try {
            motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getPressure(), motionEvent.getSize(), motionEvent.getMetaState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags());
        } catch (Exception e) {
            e = e;
        }
        try {
            Activity activity = this.activity;
            if (activity == null) {
                return false;
            }
            zDispatchTouchEvent = activity.dispatchTouchEvent(motionEventObtain);
            return zDispatchTouchEvent;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.gif11.eff47.gif57", "pasthre", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("passThroughEvent error ");
            sb.append(e);
            C21223317um.LIZ("GiftTrayDialog", StringBuilderCache.release(sb));
            return zDispatchTouchEvent;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        Window window2;
        if (Build.VERSION.SDK_INT > 23 && (window2 = getWindow()) != null) {
            window2.requestFeature(1);
        }
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3c38);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        WindowManager.LayoutParams attributes = null;
        if (((Boolean) C1638650sdQ.LJIJ.getValue(null, C1638650sdQ.LIZ[17])).booleanValue()) {
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setType(1000);
            }
        } else {
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setType(1);
            }
        }
        Window window5 = getWindow();
        if (window5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window5, 8);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window6, 1024, 1024);
        }
        if (this.activity == null && (window = getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 16);
        }
        Window window7 = getWindow();
        if (window7 != null && (attributes = window7.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ba6);
            attributes.gravity = 80;
        }
        Window window8 = getWindow();
        if (window8 != null) {
            window8.setAttributes(attributes);
        }
        Window window9 = getWindow();
        if (window9 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        this.trayContainer = (FrameLayout) findViewById(R.id._06c_res_0x7f0ab090);
    }
}
