package com.bytedance.android.ec.core.bullet.widgets;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C20553915Oc;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.bullet.rifle.ECRifleOpenUtil;
import com.bytedance.android.ec.core.bullet.utils.LynxUtils;
import com.bytedance.android.ec.core.bullet.widgets.ShoppingBulletBottomDialog;
import com.bytedance.android.ec.core.hybrid.events.CloseBulletBottomDialogEvent;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public final class ShoppingBulletBottomDialog extends AppCompatDialog {
    public static final Companion Companion = new Companion();
    public final boolean bgTransparent;
    public final String initData;
    public boolean loadFailed;
    public final int preferredHeight;
    public IRifleContainerViewHandler rifleContainerHandler;
    public ViewStub rifleViewStub;
    public View rootView;
    public int showDelayTime;
    public final String url;

    public final boolean getLoadFailed() {
        return this.loadFailed;
    }

    public final IRifleContainerViewHandler getRifleContainerHandler() {
        return this.rifleContainerHandler;
    }

    public final ViewStub getRifleViewStub() {
        return this.rifleViewStub;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final int getShowDelayTime() {
        return this.showDelayTime;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        release();
    }

    private final void setDialogWidthHeight() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            int i = this.preferredHeight;
            if (i > 0) {
                attributes.height = i;
            } else {
                attributes.height = -2;
            }
            if (this.bgTransparent) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            }
            window.setAttributes(attributes);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(R.color.SDQuaternary);
            window.setWindowAnimations(R.style.__res_0x7f120100);
        }
    }

    public final void release() {
        IRifleContainerViewHandler iRifleContainerViewHandler = this.rifleContainerHandler;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
        this.rootView = null;
        EventBusWrapper.unregister(this);
        if (this.showDelayTime > 0) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ShoppingBulletBottomDialog_release");
            transmitHandler.postDelayed(new Runnable() { // from class: X.15OZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.post(new C20553915Oc());
                }
            }, this.showDelayTime);
            return;
        }
        EventBusWrapper.post(new C20553915Oc());
    }

    public final void setLoadFailed(boolean z) {
        this.loadFailed = z;
    }

    public final void setRifleContainerHandler(IRifleContainerViewHandler iRifleContainerViewHandler) {
        this.rifleContainerHandler = iRifleContainerViewHandler;
    }

    public final void setRifleViewStub(ViewStub viewStub) {
        this.rifleViewStub = viewStub;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setShowDelayTime(int i) {
        this.showDelayTime = i;
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    @Subscribe
    public final void onCloseBulletBottomDialogEvent(CloseBulletBottomDialogEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.loadFailed) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ShoppingBulletBottomDialog_onCreate");
            transmitHandler.post(new Runnable() { // from class: X.15Ob
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismiss();
                }
            });
        } else {
            View view = this.rootView;
            if (view != null) {
                setContentView(view);
            }
            setCanceledOnTouchOutside(true);
            setDialogWidthHeight();
            setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15OY
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4 && keyEvent.getAction() == 1) {
                        this.a.dismiss();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    public final void show(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            return;
        }
        EventBusWrapper.register(this);
        EventBusWrapper.post(new C20553915Oc());
        if (this.showDelayTime > 0) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ShoppingBulletBottomDialog_show");
            transmitHandler.postDelayed(new Runnable() { // from class: X.15Oa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ShoppingBulletBottomDialog.INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this.a);
                }
            }, this.showDelayTime);
            return;
        }
        INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_ec_core_bullet_widgets_ShoppingBulletBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingBulletBottomDialog(Context context, String url, String str, int i, boolean z) {
        IRifleContainerHandler iRifleContainerHandlerOpenWithView;
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.initData = str;
        this.preferredHeight = i;
        this.bgTransparent = z;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d34ef, null);
        this.rootView = viewInflate;
        if (viewInflate != null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v94);
            this.rifleViewStub = viewStub;
            if (viewStub != null && (iRifleContainerHandlerOpenWithView = ECRifleOpenUtil.openWithView(context, viewStub, url, LynxUtils.INSTANCE.createLynxBundle(str), new BaseUriLoadDelegate() { // from class: X.15OX
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.setLoadFailed(true);
                }
            })) != null) {
                this.rifleContainerHandler = iRifleContainerHandlerOpenWithView instanceof IRifleContainerViewHandler ? (IRifleContainerViewHandler) iRifleContainerHandlerOpenWithView : null;
            }
        }
    }

    /* loaded from: classes53.dex */
    public static final class Companion {
        public final ShoppingBulletBottomDialog popUp(Context context, String url, String str, int i, int i2, boolean z) {
            Activity activity;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            ShoppingBulletBottomDialog shoppingBulletBottomDialog = new ShoppingBulletBottomDialog(context, url, str, i, z);
            shoppingBulletBottomDialog.setShowDelayTime(i2);
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                shoppingBulletBottomDialog.show(activity);
            }
            return shoppingBulletBottomDialog;
        }
    }
}
