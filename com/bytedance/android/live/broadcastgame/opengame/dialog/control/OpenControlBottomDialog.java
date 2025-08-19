package com.bytedance.android.live.broadcastgame.opengame.dialog.control;

import X.C1254790ieI;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C945080aal;
import X.InterfaceC1466430o9e;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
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
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S0100100_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OpenControlBottomDialog extends CommonBottomDialog implements InterfaceC1466430o9e {
    public Function0<Unit> btnClickCallback;
    public String btnDescription;
    public Button button;
    public String contentText;
    public Long countDown;
    public Function0<Unit> countDownCallback;
    public Disposable disposable;
    public LinearLayout jumpLayout;
    public String jumpLink;
    public TextView msgView;
    public TextView titleView;
    public String titleViewText;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3963;
    }

    @Override // X.InterfaceC1466430o9e
    public void setIcon(Drawable icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
    }

    public final Function0<Unit> getBtnClickCallback() {
        return this.btnClickCallback;
    }

    public final String getBtnDescription() {
        return this.btnDescription;
    }

    public final Button getButton() {
        return this.button;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final Long getCountDown() {
        return this.countDown;
    }

    public final Function0<Unit> getCountDownCallback() {
        return this.countDownCallback;
    }

    public final Disposable getDisposable() {
        return this.disposable;
    }

    public final LinearLayout getJumpLayout() {
        return this.jumpLayout;
    }

    public final TextView getMsgView() {
        return this.msgView;
    }

    public final TextView getTitleView() {
        return this.titleView;
    }

    public final String getTitleViewText() {
        return this.titleViewText;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        super.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void applyDataChange() {
        /*
            r6 = this;
            android.widget.TextView r1 = r6.titleView
            if (r1 == 0) goto L9
            java.lang.String r0 = r6.titleViewText
            r1.setText(r0)
        L9:
            android.widget.TextView r1 = r6.msgView
            if (r1 == 0) goto L12
            java.lang.String r0 = r6.contentText
            r1.setText(r0)
        L12:
            java.lang.String r3 = r6.jumpLink
            if (r3 == 0) goto L2b
            android.widget.LinearLayout r1 = r6.jumpLayout
            if (r1 == 0) goto L1e
            r0 = 0
            r1.setVisibility(r0)
        L1e:
            android.widget.LinearLayout r2 = r6.jumpLayout
            if (r2 == 0) goto L2b
            Y.ACListenerS29S1100000_2 r1 = new Y.ACListenerS29S1100000_2
            r0 = 3
            r1.<init>(r6, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L2b:
            android.widget.Button r2 = r6.button
            if (r2 == 0) goto L39
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 273(0x111, float:3.83E-43)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L39:
            android.widget.Button r5 = r6.button
            if (r5 == 0) goto L69
            java.lang.String r4 = r6.btnDescription
            if (r4 == 0) goto L72
            java.lang.Long r0 = r6.countDown
            if (r0 == 0) goto L60
            long r2 = r0.longValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 32
            r1.append(r0)
            r1.append(r2)
            r0 = 115(0x73, float:1.61E-43)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L62
        L60:
            java.lang.String r0 = ""
        L62:
            java.lang.String r0 = r4.concat(r0)
        L66:
            r5.setText(r0)
        L69:
            X.058c r0 = new X.058c
            r0.<init>()
            com.GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(r6, r0)
            return
        L72:
            r0 = 0
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlBottomDialog.applyDataChange():void");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        applyDataChange();
        Long l = this.countDown;
        if (l != null) {
            long jLongValue = l.longValue();
            Observable<Long> observableLJ = C1631590sS2.LJ(0L, jLongValue, 1L, 1L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.disposable = observableLJ.compose(new C945080aal()).doOnComplete(new AActionS571S0100000_3(this, 1)).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS31S0100100_2(this, jLongValue, 1), 24));
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final void setBtnClickCallback(Function0<Unit> function0) {
        this.btnClickCallback = function0;
    }

    public final void setBtnDescription(String str) {
        this.btnDescription = str;
    }

    public final void setButton(Button button) {
        this.button = button;
    }

    public final void setContentText(String str) {
        this.contentText = str;
    }

    public final void setCountDown(Long l) {
        this.countDown = l;
    }

    public final void setCountDownCallback(Function0<Unit> function0) {
        this.countDownCallback = function0;
    }

    public final void setDisposable(Disposable disposable) {
        this.disposable = disposable;
    }

    public final void setJumpLayout(LinearLayout linearLayout) {
        this.jumpLayout = linearLayout;
    }

    public final void setMsgView(TextView textView) {
        this.msgView = textView;
    }

    public final void setTitleView(TextView textView) {
        this.titleView = textView;
    }

    public final void setTitleViewText(String str) {
        this.titleViewText = str;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    @Override // X.InterfaceC1466430o9e
    public void setBtnClickListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.btnClickCallback = callback;
    }

    @Override // X.InterfaceC1466430o9e
    public void setBtnDesc(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.btnDescription = desc;
    }

    @Override // X.InterfaceC1466430o9e
    public void setContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.contentText = content;
    }

    @Override // X.InterfaceC1466430o9e
    public void setJumpLink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.jumpLink = url;
    }

    @Override // X.InterfaceC1466430o9e
    public void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.titleViewText = title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenControlBottomDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.btnDescription = context.getString(R.string.__res_0x7f11a87e);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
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

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.titleView = (TextView) findViewById(R.id._0_e_res_0x7f0ab132);
        this.msgView = (TextView) findViewById(R.id._0_c_res_0x7f0ab130);
        this.jumpLayout = (LinearLayout) findViewById(R.id._0_d_res_0x7f0ab131);
        this.button = (Button) findViewById(R.id._0_b_res_0x7f0ab12f);
        applyDataChange();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_control_OpenControlBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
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

    @Override // X.InterfaceC1466430o9e
    public void setCountDown(long j, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.countDown = Long.valueOf(j);
        this.countDownCallback = callback;
    }
}
