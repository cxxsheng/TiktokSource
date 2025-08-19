package com.bytedance.android.live.broadcastgame.opengame.control.out_report;

import X.C1254790ieI;
import X.C1295704vQ;
import X.C1369905Hq;
import X.C1428370nAG;
import X.C1459150nxu;
import X.C1459240ny3;
import X.C1459330nyC;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1459190nxy;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS67S0100000_30;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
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
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenGameReportSubmitDialog extends CommonBottomDialog implements InterfaceC1459190nxy {
    public static final C1459150nxu Companion = new Object() { // from class: X.0nxu
    };
    public final /* synthetic */ C1428370nAG $$delegate_0;
    public final String appId;
    public final String appName;
    public int exitCode;
    public final boolean inLandscape;
    public Function0<Unit> openChoiceListener;
    public ProgressDialog progressDialog;
    public C1459240ny3 reasonInfo;
    public Function1<? super Boolean, Unit> reportResultListener;
    public ReportSubmitControl submitControl;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d271f;
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final int getExitCode() {
        return this.exitCode;
    }

    public final C1459240ny3 getReasonInfo() {
        return this.reasonInfo;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        onDestroy();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        onDestroy();
        dispose();
    }

    @Override // X.InterfaceC1459190nxy
    public void onUploadFail() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.hide();
        }
        ToastUtil.centerToast(R.string.__res_0x7f11aa34);
    }

    @Override // X.InterfaceC1459190nxy
    public void reportFail() {
        Function1<? super Boolean, Unit> function1 = this.reportResultListener;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a936);
    }

    @Override // X.InterfaceC1459190nxy
    public String getReportDesc() {
        return ((EditText) findViewById(R.id.hw6)).getText().toString();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.exitCode = 0;
        ((TextView) findViewById(R.id._23f_res_0x7f0abcaf)).setText(this.reasonInfo.LIZIZ);
    }

    private final void onDestroy() {
        FragmentManager fragmentManager;
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        ReportSubmitControl reportSubmitControl = this.submitControl;
        if (reportSubmitControl != null && (fragmentManager = reportSubmitControl.LJ.getFragmentManager()) != null && reportSubmitControl.LJ.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(reportSubmitControl.LJ);
            fragmentTransactionBeginTransaction.commitNow();
        }
    }

    @Override // X.InterfaceC1459190nxy
    public void onUploadPicStart() {
        if (this.progressDialog == null) {
            ProgressDialog progressDialog = new ProgressDialog(getContext());
            progressDialog.setMessage(C1621630sBy.LJJIII(R.string.__res_0x7f11a515));
            progressDialog.setCancelable(false);
            this.progressDialog = progressDialog;
        }
        ProgressDialog progressDialog2 = this.progressDialog;
        if (progressDialog2 != null && !progressDialog2.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(progressDialog2);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1459330nyC.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        autoDispose(KtExtensionKt.LIZIZ(RxUtilKt.LJ(observableLIZIZ), new ALambdaS914S0100000_30(this, 533)));
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // X.InterfaceC1459190nxy
    public void reportSuccess() {
        ReportSubmitControl reportSubmitControl = this.submitControl;
        if (reportSubmitControl != null) {
            reportSubmitControl.LJII = null;
        }
        ((DraweeView) findViewById(R.id.k___res_0x7f0a4c63)).setController(null);
        ((ImageView) findViewById(R.id.iv_close)).setVisibility(8);
        ((TextView) findViewById(R.id.hw6)).setText("");
        ToastUtil.centerToast(R.string.__res_0x7f11a937);
        Function1<? super Boolean, Unit> function1 = this.reportResultListener;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        cancel();
    }

    public final void setExitCode(int i) {
        this.exitCode = i;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public final void setOpenChoiceListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.openChoiceListener = listener;
    }

    public final void setReasonInfo(C1459240ny3 c1459240ny3) {
        Intrinsics.checkNotNullParameter(c1459240ny3, "<set-?>");
        this.reasonInfo = c1459240ny3;
    }

    public final void setReportResultListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.reportResultListener = listener;
    }

    public final void updateReasonInfo(C1459240ny3 reasonInfo) {
        Intrinsics.checkNotNullParameter(reasonInfo, "reasonInfo");
        this.reasonInfo = reasonInfo;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.inLandscape && z) {
            C1505605oB.LIZJ(getWindow());
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
        if (commonBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonBottomDialog instanceof BottomSheetDialog) || (commonBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_out_report_OpenGameReportSubmitDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonBottomDialog));
        }
    }

    @Override // X.InterfaceC1459190nxy
    public void onUploadSuccess(UploadResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.hide();
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(result.LIZIZ);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(StringBuilderCache.release(sb));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        ((DraweeView) findViewById(R.id.k___res_0x7f0a4c63)).setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        ((ImageView) findViewById(R.id.iv_close)).setVisibility(0);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        if (this.inLandscape) {
            Window window = getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                attributes.width = C1621630sBy.LIZJ(390.0f);
            }
            View viewFindViewById = findViewById(R.id.wg__res_0x7f0a9343);
            if (viewFindViewById != null) {
                LayoutParamExtensionsKt.LJIIJ(viewFindViewById, C1621630sBy.LJIILL(getContext()).heightPixels);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setGravity(5);
            }
            C1505605oB.LIZJ(getWindow());
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
        if (fragmentActivityLIZIZ != null) {
            ReportSubmitControl reportSubmitControl = new ReportSubmitControl(fragmentActivityLIZIZ, this.reasonInfo, this.appId, this.appName);
            reportSubmitControl.LJFF = this;
            this.submitControl = reportSubmitControl;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1xe_res_0x7f0ab571), new ACListenerS40S0100000_2(this, 259));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.blr), new ACListenerS67S0100000_30(this, 10));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.k___res_0x7f0a4c63), new ACListenerS40S0100000_2(this, 260));
        ImageView imageView = (ImageView) findViewById(R.id.iv_close);
        if (((DraweeView) findViewById(R.id.k___res_0x7f0a4c63)).getController() == null) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 261));
        ((TextView) findViewById(R.id.hw6)).setFilters(new C1369905Hq[]{new InputFilter() { // from class: X.05Hq
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence source, int i2, int i3, Spanned dest, int i4, int i5) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                int length = 200 - (dest.length() - (i5 - i4));
                int i6 = i3 - i2;
                if (length < i6) {
                    ToastUtil.centerToast(R.string.__res_0x7f119a8a);
                }
                if (length <= 0) {
                    return "";
                }
                if (length >= i6) {
                    return null;
                }
                int i7 = length + i2;
                int i8 = i7 - 1;
                if (Character.isHighSurrogate(source.charAt(i8))) {
                    if (i8 == i2) {
                        return "";
                    }
                    i7 = i8;
                }
                return source.subSequence(i2, i7);
            }
        }});
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(18);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenGameReportSubmitDialog(Context context, C1459240ny3 reasonInfo, String appId, String appName, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reasonInfo, "reasonInfo");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.$$delegate_0 = new C1428370nAG();
        this.reasonInfo = reasonInfo;
        this.appId = appId;
        this.appName = appName;
        this.inLandscape = z;
    }
}
