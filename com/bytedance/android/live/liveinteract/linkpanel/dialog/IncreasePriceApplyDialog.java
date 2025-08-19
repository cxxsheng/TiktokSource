package com.bytedance.android.live.liveinteract.linkpanel.dialog;

import X.C05F3;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C294740Ba9;
import X.C294880BaN;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.AddPriceSteps;
import com.bytedance.android.live.liveinteract.plantform.model.GetInfoBeforeAddPriceResponse;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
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
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class IncreasePriceApplyDialog extends CommonBottomDialog {
    public static final C294880BaN Companion = new C294880BaN();
    public int addPriceCount;
    public final CompositeDisposable compositeDisposable;
    public final C294740Ba9 guestApplyViewModel;
    public boolean hasExposureReport;
    public final int paidMode;
    public IRoom room;
    public final int waitingListType;

    @JvmStatic
    public static final IncreasePriceApplyDialog newInstance(Context context, int i, C294740Ba9 c294740Ba9, int i2) {
        Companion.getClass();
        return C294880BaN.LIZ(context, i, c294740Ba9, i2);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3996;
    }

    public final int afterIncreasePriceSort() {
        C294740Ba9 c294740Ba9 = this.guestApplyViewModel;
        if (c294740Ba9 != null) {
            return c294740Ba9.fl1();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
    }

    public final int paidCount() {
        C294740Ba9 c294740Ba9 = this.guestApplyViewModel;
        if (c294740Ba9 != null) {
            return c294740Ba9.el1();
        }
        return 0;
    }

    private final boolean canAddPriceContinue() {
        if (!LinkPanelUtilKt.LJJIFFI() || !LinkPanelUtilKt.LJJIL()) {
            if (!LinkPanelUtilKt.LJJIFFI() && LinkPanelUtilKt.LJIL()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final long maxAddPriceCount() {
        MutableLiveData<GetInfoBeforeAddPriceResponse> mutableLiveData;
        GetInfoBeforeAddPriceResponse value;
        C294740Ba9 c294740Ba9 = this.guestApplyViewModel;
        if (c294740Ba9 != null && (mutableLiveData = c294740Ba9.n) != null && (value = mutableLiveData.getValue()) != null) {
            return value.getMaxAddPriceValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setDimAmount(0.6f);
            }
        }
    }

    public final long totalAmount() {
        long jBl1;
        int iEl1;
        C294740Ba9 c294740Ba9 = this.guestApplyViewModel;
        if (c294740Ba9 != null) {
            jBl1 = c294740Ba9.bl1();
        } else {
            jBl1 = 0;
        }
        C294740Ba9 c294740Ba92 = this.guestApplyViewModel;
        if (c294740Ba92 != null) {
            iEl1 = c294740Ba92.el1();
        } else {
            iEl1 = 0;
        }
        return jBl1 + iEl1;
    }

    private final void initViewModelObserver() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<GetInfoBeforeAddPriceResponse> mutableLiveData2;
        final AObjectS146S0100000_6 aObjectS146S0100000_6 = new AObjectS146S0100000_6(this, 13);
        C294740Ba9 c294740Ba9 = this.guestApplyViewModel;
        if (c294740Ba9 != null && (mutableLiveData2 = c294740Ba9.n) != null) {
            mutableLiveData2.observeForever(aObjectS146S0100000_6);
        }
        final AObjectS146S0100000_6 aObjectS146S0100000_62 = new AObjectS146S0100000_6(this, 14);
        C294740Ba9 c294740Ba92 = this.guestApplyViewModel;
        if (c294740Ba92 != null && (mutableLiveData = c294740Ba92.p) != null) {
            mutableLiveData.observeForever(aObjectS146S0100000_62);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: X.0BaM
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                MutableLiveData<Boolean> mutableLiveData3;
                MutableLiveData<GetInfoBeforeAddPriceResponse> mutableLiveData4;
                C294740Ba9 c294740Ba93 = this.a.guestApplyViewModel;
                if (c294740Ba93 != null && (mutableLiveData4 = c294740Ba93.n) != null) {
                    mutableLiveData4.removeObserver(aObjectS146S0100000_6);
                }
                C294740Ba9 c294740Ba94 = this.a.guestApplyViewModel;
                if (c294740Ba94 != null && (mutableLiveData3 = c294740Ba94.p) != null) {
                    mutableLiveData3.removeObserver(aObjectS146S0100000_62);
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setDimAmount(1.0f);
            }
        }
        C294740Ba9 c294740Ba9 = this.guestApplyViewModel;
        if (c294740Ba9 != null) {
            c294740Ba9.n.setValue(null);
        }
        this.hasExposureReport = false;
    }

    public final void setAfterIncreasePriceApplyTitle() {
        int i;
        if (this.paidMode == 3) {
            i = R.string.__res_0x7f11a99b;
        } else {
            i = R.string.__res_0x7f114e07;
        }
        String strLJJIII = C1621630sBy.LJJIII(i);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJJIII);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(17, true), 0, strLJJIII.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(0), 0, strLJJIII.length(), 33);
        spannableStringBuilder.append((CharSequence) String.valueOf(afterIncreasePriceSort()));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), strLJJIII.length(), spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(17, true), strLJJIII.length(), spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(0), strLJJIII.length(), spannableStringBuilder.length(), 33);
        ((TextView) findViewById(R.id.tv_title)).setText(spannableStringBuilder);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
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

    public final long minAddPriceCount(GetInfoBeforeAddPriceResponse getInfoBeforeAddPriceResponse) {
        List<AddPriceSteps> addPriceSteps;
        if (getInfoBeforeAddPriceResponse == null || (addPriceSteps = getInfoBeforeAddPriceResponse.getAddPriceSteps()) == null) {
            return 0L;
        }
        for (AddPriceSteps addPriceSteps2 : addPriceSteps) {
            if (addPriceSteps2.getLeftClosedInterval() != 0) {
                return addPriceSteps2.getLeftClosedInterval();
            }
        }
        return 0L;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_linkpanel_dialog_IncreasePriceApplyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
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

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        IRoom value;
        super.onCreate(bundle);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().LJJJJZI(), Boolean.FALSE)) {
            Window window = getWindow();
            if (window != null) {
                window.setGravity(5);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setLayout(C1621630sBy.LIZJ(375.0f), -1);
            }
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.room = value;
        C294740Ba9 c294740Ba9 = this.guestApplyViewModel;
        if (c294740Ba9 != null) {
            c294740Ba9.cl1(this.paidMode, new ALambdaS837S0100000_6(this, 89), 0L);
        }
        initViewModelObserver();
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cjd), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 177)));
        if (canAddPriceContinue()) {
            ((ImageView) findViewById(R.id.rcl)).setVisibility(0);
            ((ImageView) findViewById(R.id.tqx)).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.rcl), new ACListenerS43S0100000_6(this, 130));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tqx), new ACListenerS43S0100000_6(this, 131));
        } else {
            ((ImageView) findViewById(R.id.rcl)).setVisibility(8);
            ((ImageView) findViewById(R.id.tqx)).setVisibility(8);
        }
        LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
        ImageLoader.load(liveCoinConfigUtils.getCoinIcon()).LIZ((HSImageView) findViewById(R.id.iv_icon));
        ((TextView) findViewById(R.id._2uo_res_0x7f0abb4d)).setText(liveCoinConfigUtils.getCurrency());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncreasePriceApplyDialog(Context context, int i, C294740Ba9 c294740Ba9, int i2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paidMode = i;
        this.guestApplyViewModel = c294740Ba9;
        this.waitingListType = i2;
        this.compositeDisposable = new CompositeDisposable();
        this.addPriceCount = 1;
    }
}
