package com.bytedance.android.live.broadcastgame.opengame.dialog;

import X.C0XNL;
import X.C1254790ieI;
import X.C1428370nAG;
import X.C1458540nwv;
import X.C1459240ny3;
import X.C1459330nyC;
import X.C1464590o6g;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS434S0200000_30;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.GridLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.network.GameReportApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class OpenGameReportDialogV1 extends CommonBottomDialog {
    public final /* synthetic */ C1428370nAG $$delegate_0;
    public final Lazy appId$delegate;
    public final Lazy appName$delegate;
    public final Lazy develop$delegate;
    public Disposable disposal;
    public int exitCode;
    public final boolean inLandscape;
    public final C1464590o6g info;
    public final boolean isAnchor;
    public boolean isFirst;
    public final Lazy pluginType$delegate;
    public final Lazy roomId$delegate;
    public OpenGameReportSubmitDialog submitDialog;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d271e;
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final int getExitCode() {
        return this.exitCode;
    }

    private final void onDestroy() {
        Disposable disposable = this.disposal;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        onDestroy();
    }

    private final String getDevelop() {
        return (String) this.develop$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        onDestroy();
        dispose();
    }

    public final void finish() {
        OpenGameReportSubmitDialog openGameReportSubmitDialog = this.submitDialog;
        if (openGameReportSubmitDialog != null) {
            openGameReportSubmitDialog.dismiss();
        }
        dismiss();
    }

    public final String getAppId() {
        return (String) this.appId$delegate.getValue();
    }

    public final String getAppName() {
        return (String) this.appName$delegate.getValue();
    }

    public final int getPluginType() {
        return ((Number) this.pluginType$delegate.getValue()).intValue();
    }

    public final long getRoomId() {
        return ((Number) this.roomId$delegate.getValue()).longValue();
    }

    public final boolean hasExtra() {
        if (getPluginType() == PluginType.MINI_APP.getValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.exitCode = 0;
        if (!this.isFirst) {
            requestData();
        }
        this.isFirst = false;
    }

    private final String getScene() {
        if (this.info.LJII.getValue() == PluginType.MINI_APP.getValue()) {
            return "micro_app";
        }
        return "mini_app";
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1459330nyC.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        autoDispose(KtExtensionKt.LIZIZ(RxUtilKt.LJ(observableLIZIZ), new ALambdaS914S0100000_30(this, 542)));
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void requestData() {
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        this.disposal = ((GameReportApi) C1458540nwv.LIZ().LIZ(GameReportApi.class)).getReportReasonList(getScene(), this.info.LJIIIZ).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 541), 245), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(52), 245));
    }

    public final void setExitCode(int i) {
        this.exitCode = i;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (this.inLandscape && z) {
            C1505605oB.LIZJ(getWindow());
        }
        super.onWindowFocusChanged(z);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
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

    public final void addData(List<? extends C1459240ny3> list) {
        int iLJJI;
        int iLIZJ;
        int iLIZJ2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) findViewById(R.id.container));
        if (list != null && !list.isEmpty()) {
            if (this.inLandscape) {
                iLJJI = UtilityKotlinExtentionsKt.LJIIJ(395);
            } else {
                iLJJI = C1621630sBy.LJJI();
            }
            int iLJIIJ = (iLJJI - UtilityKotlinExtentionsKt.LJIIJ(48)) / 3;
            int size = (list.size() - 1) - (((list.size() - 1) % 3) + 1);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialogV1$addData$onClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, OpenGameReportDialogV1$addData$onClickListener$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(OpenGameReportDialogV1$addData$onClickListener$1 openGameReportDialogV1$addData$onClickListener$1, View view) {
                    openGameReportDialogV1$addData$onClickListener$1.a.setExitCode(1);
                    OpenGameReportDialogV1 openGameReportDialogV1 = openGameReportDialogV1$addData$onClickListener$1.a;
                    Context context = openGameReportDialogV1$addData$onClickListener$1.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Object tag = view.getTag(R.id.container);
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.network.GetReportReasonListResponse.ReasonInfo");
                    String appId = openGameReportDialogV1$addData$onClickListener$1.a.getAppId();
                    long roomId = openGameReportDialogV1$addData$onClickListener$1.a.getRoomId();
                    String appName = openGameReportDialogV1$addData$onClickListener$1.a.getAppName();
                    OpenGameReportDialogV1 openGameReportDialogV12 = openGameReportDialogV1$addData$onClickListener$1.a;
                    OpenGameReportSubmitDialog openGameReportSubmitDialog = new OpenGameReportSubmitDialog(context, (C1459240ny3) tag, appId, roomId, appName, openGameReportDialogV12.isAnchor, openGameReportDialogV12.hasExtra(), openGameReportDialogV1$addData$onClickListener$1.a.getPluginType(), null, openGameReportDialogV1$addData$onClickListener$1.a.inLandscape);
                    OpenGameReportDialogV1 openGameReportDialogV13 = openGameReportDialogV1$addData$onClickListener$1.a;
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(openGameReportSubmitDialog, new ADListenerS434S0200000_30(openGameReportSubmitDialog, openGameReportDialogV13, 3));
                    openGameReportSubmitDialog.updateReasonInfo(openGameReportSubmitDialog.getReasonInfo());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(openGameReportSubmitDialog);
                    openGameReportSubmitDialog.setOpenChoiceListener(new ALambdaS861S0100000_30(openGameReportDialogV13, 350));
                    openGameReportDialogV1.submitDialog = openGameReportSubmitDialog;
                    openGameReportDialogV1$addData$onClickListener$1.a.cancel();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + openGameReportDialogV1$addData$onClickListener$1.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.di.OpenGameReportDialogV1$addData$onClickListener$1", "com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialogV1$addData$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1459240ny3 c1459240ny3 = (C1459240ny3) obj;
                int i3 = i % 3;
                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                layoutParams.height = C1621630sBy.LIZJ(30.0f);
                layoutParams.width = iLJIIJ;
                if (i3 == 2) {
                    iLIZJ = 0;
                } else {
                    iLIZJ = C1621630sBy.LIZJ(8.0f);
                }
                layoutParams.rightMargin = iLIZJ;
                if (i >= size) {
                    iLIZJ2 = 0;
                } else {
                    iLIZJ2 = C1621630sBy.LIZJ(8.0f);
                }
                layoutParams.bottomMargin = iLIZJ2;
                TextView textView = new TextView(getContext());
                textView.setTextSize(1, 12.0f);
                textView.setGravity(17);
                textView.setSingleLine(true);
                textView.setTextColor(C1621630sBy.LJ(R.color.white));
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setPadding(12, textView.getPaddingTop(), 12, textView.getPaddingBottom());
                textView.setText(c1459240ny3.LIZIZ);
                textView.setTag(R.id.container, c1459240ny3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
                textView.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f0864cd));
                ((ViewGroup) findViewById(R.id.container)).addView(textView, layoutParams);
                i = i2;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        GradientDrawable gradientDrawable;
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
                Drawable background = viewFindViewById.getBackground();
                if (background instanceof GradientDrawable) {
                    gradientDrawable = (GradientDrawable) background;
                } else {
                    gradientDrawable = null;
                }
                float fLIZIZ = C1621630sBy.LIZIZ(12.0f);
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ, fLIZIZ});
                }
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setGravity(5);
            }
            C1505605oB.LIZJ(getWindow());
        }
        requestData();
        if (!StringsKt__StringsKt.isBlank(getDevelop())) {
            ((TextView) findViewById(R.id.tv_desc)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ade8, getDevelop()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenGameReportDialogV1(Context context, C1464590o6g info, boolean z, boolean z2) {
        super(context, z2, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        this.$$delegate_0 = new C1428370nAG();
        this.info = info;
        this.isAnchor = z;
        this.inLandscape = z2;
        this.isFirst = true;
        this.develop$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 353));
        this.roomId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 355));
        this.appId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 351));
        this.appName$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 352));
        this.pluginType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 354));
    }
}
