package com.bytedance.android.live.openplatform.impl.minigameanchor.cast;

import X.C1254790ieI;
import X.C1461850o2G;
import X.C1461910o2M;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296940Bdh;
import X.InterfaceC1162704Zy;
import Y.ACListenerS43S0100000_6;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveMgCastFloatDialog extends AlertDialog {
    public static final C296940Bdh Companion = new Object() { // from class: X.0Bdh
    };
    public static int dialogX = (int) C1621630sBy.LIZIZ(10.0f);
    public static int dialogY = (int) C1621630sBy.LIZIZ(178.0f);
    public HSImageView castIconIV;
    public TextView castTipsTV;
    public int gravity;
    public final OpenPlatformContext miniGameContext;
    public LinearLayout rootLL;

    public final OpenPlatformContext getMiniGameContext() {
        return this.miniGameContext;
    }

    @Override // android.app.Dialog
    public void show() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initView() {
        String appIcon;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value;
        View viewFindViewById = findViewById(R.id.wh__res_0x7f0a936a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootLL = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.c6__res_0x7f0a18c0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.castIconIV = (HSImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.c7t);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.castTipsTV = (TextView) viewFindViewById3;
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        TextView textView = null;
        if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
            appIcon = value.getAppIcon();
        } else {
            appIcon = null;
        }
        if (appIcon != null) {
            HSImageView hSImageView = this.castIconIV;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("castIconIV");
                hSImageView = null;
            }
            ImageLoader.LJIIJ(hSImageView, appIcon);
        }
        LinearLayout linearLayout = this.rootLL;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLL");
            linearLayout = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout, new View.OnTouchListener() { // from class: X.0Bdg
            public int a;
            public int b;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                WindowManager.LayoutParams attributes;
                WindowManager.LayoutParams attributes2;
                if (motionEvent == null || view == null) {
                    return false;
                }
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 2) {
                        return false;
                    }
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    int i = rawX - this.a;
                    int i2 = rawY - this.b;
                    this.a = rawX;
                    this.b = rawY;
                    Window window = this.c.getWindow();
                    if (window != null && (attributes2 = window.getAttributes()) != null) {
                        attributes2.x += i;
                        attributes2.y += i2;
                    }
                    Window window2 = this.c.getWindow();
                    if (window2 != null) {
                        Window window3 = this.c.getWindow();
                        if (window3 != null) {
                            attributes = window3.getAttributes();
                        } else {
                            attributes = null;
                        }
                        window2.setAttributes(attributes);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.c);
                    return true;
                }
                this.a = (int) motionEvent.getRawX();
                this.b = (int) motionEvent.getRawY();
                motionEvent.getRawX();
                motionEvent.getRawY();
                return true;
            }
        });
        HSImageView hSImageView2 = this.castIconIV;
        if (hSImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castIconIV");
            hSImageView2 = null;
        }
        hSImageView2.setClickable(false);
        TextView textView2 = this.castTipsTV;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castTipsTV");
        } else {
            textView = textView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 212));
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AlertDialog alertDialog) {
        super.show();
        DialogLancet.injectIfEnable(alertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        C1254790ieI.LIZ(alertDialog);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.onTouchEvent(ev);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AlertDialog alertDialog) {
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(alertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(alertDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(alertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AlertDialog alertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        } else {
            ModalEventMonitor.record(3, alertDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AlertDialog alertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(alertDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_bytedance_android_live_openplatform_impl_minigameanchor_cast_LiveMgCastFloatDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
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
        setContentView(R.layout.__res_0x7f0d41da);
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
            attributes4.width = (int) C1621630sBy.LIZIZ(108.0f);
        }
        Window window5 = getWindow();
        if (window5 != null && (attributes3 = window5.getAttributes()) != null) {
            attributes3.height = (int) C1621630sBy.LIZIZ(30.0f);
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
            window8.setType(1);
        }
        if (this.gravity == 0) {
            this.gravity = 8388659;
        }
        Window window9 = getWindow();
        if (window9 != null) {
            window9.setGravity(this.gravity);
        }
        initView();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveMgCastFloatDialog(Context context, OpenPlatformContext miniGameContext) {
        this(context, miniGameContext, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(miniGameContext, "miniGameContext");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMgCastFloatDialog(Context context, OpenPlatformContext miniGameContext, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(miniGameContext, "miniGameContext");
        this.miniGameContext = miniGameContext;
        this.gravity = i;
    }
}
