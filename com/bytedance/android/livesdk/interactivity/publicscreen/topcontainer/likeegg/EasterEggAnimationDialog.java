package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg;

import X.C07F3;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1608130rqC;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C835030WiY;
import Y.ACListenerS54S0100000_17;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.interfaces.DraweeController;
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
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EasterEggAnimationDialog extends Dialog {
    public static final C835030WiY Companion = new C835030WiY();
    public static volatile AtomicInteger likeEggDialogCount = new AtomicInteger(0);
    public final Lazy easterEggWebpController$delegate;
    public boolean hasCreated;
    public boolean hasDismissed;
    public HSImageView mAnimationPlayer;
    public Function0<Unit> mConfirmAction;
    public View mConfirmButton;
    public View mExitButton;

    public void com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getHasCreated() {
        return this.hasCreated;
    }

    public final boolean getHasDismissed() {
        return this.hasDismissed;
    }

    public final Function0<Unit> getMConfirmAction() {
        return this.mConfirmAction;
    }

    private final DraweeController getEasterEggWebpController() {
        Object value = this.easterEggWebpController$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DraweeController) value;
    }

    private final int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d3eec;
        }
        return R.layout.__res_0x7f0d3eeb;
    }

    @Override // android.app.Dialog
    public void show() {
        ALogger.d("EasterEggAnimationDialog", "start show");
        C07F3.LIZLLL().LIZ();
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ALogger.d("EasterEggAnimationDialog", "dismiss");
        C07F3.LIZLLL().LJFF();
        if (!this.hasDismissed) {
            this.hasDismissed = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("likeEggDialogCount decrement: ");
            sb.append(likeEggDialogCount.decrementAndGet());
            ALogger.d("EasterEggAnimationDialog", StringBuilderCache.release(sb));
        }
        super.dismiss();
    }

    public void com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (this.mAnimationPlayer == null) {
            this.mAnimationPlayer = (HSImageView) findViewById(R.id.axn);
            this.mExitButton = findViewById(R.id.btn_cancel);
            this.mConfirmButton = findViewById(R.id.be9);
            HSImageView hSImageView = this.mAnimationPlayer;
            if (hSImageView != null) {
                hSImageView.setController(getEasterEggWebpController());
            }
            View view = this.mConfirmButton;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS54S0100000_17(this, 1));
            }
            View view2 = this.mExitButton;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS54S0100000_17(this, 2));
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("interactive_name", "like_scene");
        C1608130rqC.LIZIZ("livesdk_sjb_interactive_page_show", linkedHashMap);
    }

    public final void setHasCreated(boolean z) {
        this.hasCreated = z;
    }

    public final void setHasDismissed(boolean z) {
        this.hasDismissed = z;
    }

    public final void setMConfirmAction(Function0<Unit> function0) {
        this.mConfirmAction = function0;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(EasterEggAnimationDialog easterEggAnimationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(easterEggAnimationDialog, false);
        }
        easterEggAnimationDialog.com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(EasterEggAnimationDialog easterEggAnimationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(easterEggAnimationDialog, true);
        }
        easterEggAnimationDialog.com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(EasterEggAnimationDialog easterEggAnimationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(easterEggAnimationDialog, false);
        }
        easterEggAnimationDialog.com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasterEggAnimationDialog(Context context) {
        super(context, R.style.__res_0x7f120bf5);
        Intrinsics.checkNotNullParameter(context, "context");
        this.easterEggWebpController$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(14));
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        setContentView(getLayoutId());
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        if (!this.hasCreated) {
            this.hasCreated = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("likeEggDialogCount increment: ");
            sb.append(likeEggDialogCount.incrementAndGet());
            ALogger.d("EasterEggAnimationDialog", StringBuilderCache.release(sb));
        }
    }
}
