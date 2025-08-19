package com.bytedance.android.live.recharge.exchange.saas;

import X.C1254790ieI;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1635670sYc;
import X.C1643170ski;
import X.C17HY;
import X.C17N2;
import X.C17Q7;
import X.C1865307Ce;
import X.C21166617ld;
import X.C21175117n0;
import X.C21190917pY;
import X.C21198317qk;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C289910BHu;
import X.C950950akE;
import X.InterfaceC21148917im;
import X.InterfaceC21185817oj;
import Y.ACListenerS210S0000000_43;
import Y.ACListenerS2S0200200_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS1S0100100_43;
import Y.AObjectS332S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.saas.CashExchangeDialogNew;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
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
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class CashExchangeDialogNew extends AppCompatDialog {
    public static final C21190917pY Companion = new Object() { // from class: X.17pY
    };
    public final CompositeDisposable cd;
    public TextView mCancelButton;
    public Button mConfirmButton;
    public TextView mContentText;
    public View mContentView;
    public Context mContext;
    public TextView mCostBalance;
    public String mCurrency;
    public int mExchangeReason;
    public Dialog mExchangeTipDialog;
    public HSImageView mGiftIcon;
    public ImageView mImageClose;
    public View mRootView;
    public TextView mTitle;
    public ToggleButton mToggleButton;
    public View mToggleButtonContainer;

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.cd.clear();
    }

    private final void checkboxData() {
        ToggleButton toggleButton = this.mToggleButton;
        if (toggleButton != null && toggleButton.isChecked()) {
            C17Q7.LIZJ(true);
            if (C17N2.LIZ() < 3) {
                C17N2.LIZJ.setValue(null, C17N2.LIZ[1], Integer.valueOf(C17N2.LIZ() + 1));
                return;
            }
            return;
        }
        C17Q7.LIZJ(false);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = C1621630sBy.LIZJ(280.0f);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CashExchangeDialogNew(Context context) {
        this(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    private final void adjustLayoutByImage(IImageModel iImageModel) {
        ViewGroup.LayoutParams layoutParams;
        List<String> urls;
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null && !urls.isEmpty()) {
            ImageLoader.LJFF(this.mGiftIcon, iImageModel);
            return;
        }
        HSImageView hSImageView = this.mGiftIcon;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIJI(hSImageView);
        }
        View view = this.mContentView;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            View view2 = this.mContentView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        TextView textView = this.mTitle;
        if (textView != null) {
            layoutParams2 = textView.getLayoutParams();
        }
        if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = C1621630sBy.LIZJ(24.0f);
        TextView textView2 = this.mTitle;
        if (textView2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
    }

    private final void showCashExchangeIntroDialog(ApiServerException apiServerException) {
        String prompt;
        Dialog dialog = this.mExchangeTipDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 1);
        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a8f;
        if (apiServerException != null) {
            prompt = apiServerException.getPrompt();
        } else {
            prompt = null;
        }
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJI = prompt;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJI = true;
        c1456860nuD.LJIJJ = true;
        c1456850nuC.LJIIIIZZ(C1621630sBy.LJJIII(R.string.__res_0x7f11923c), new ACListenerS210S0000000_43(10));
        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
        this.mExchangeTipDialog = roomCenterDialogLIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(roomCenterDialogLIZ);
    }

    private final void init(Context context) {
        this.mContext = context;
        View view = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d394b, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        View view2 = this.mRootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        this.mGiftIcon = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j0g);
        View view3 = this.mRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        this.mTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.title);
        View view4 = this.mRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.d0e);
        View view5 = this.mRootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view5 = null;
        }
        this.mContentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.content);
        View view6 = this.mRootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view6 = null;
        }
        this.mToggleButton = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0sz_res_0x7f0aae72);
        View view7 = this.mRootView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view7 = null;
        }
        this.mToggleButtonContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._0s0_res_0x7f0aae73);
        View view8 = this.mRootView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view8 = null;
        }
        this.mCancelButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.hz4);
        View view9 = this.mRootView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view9 = null;
        }
        this.mConfirmButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.hz5);
        View view10 = this.mRootView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view10 = null;
        }
        this.mCostBalance = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.e9c);
        View view11 = this.mRootView;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view11;
        }
        this.mImageClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h0b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CashExchangeDialogNew(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cd = new CompositeDisposable();
        init(context);
    }

    public static final Unit buyDiamond$lambda$8(InterfaceC21185817oj interfaceC21185817oj, Throwable th) {
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        InterfaceC21148917im interfaceC21148917imRechargeCenter2;
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter2 = iRechargeService.rechargeCenter()) != null) {
            interfaceC21148917imRechargeCenter2.sync("exchange");
        }
        IRechargeService iRechargeService2 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService2 != null && (interfaceC21148917imRechargeCenter = iRechargeService2.rechargeCenter()) != null) {
            interfaceC21148917imRechargeCenter.syncExchangeInfo();
        }
        if (interfaceC21185817oj != null) {
            interfaceC21185817oj.LIZ(th);
        }
        return Unit.INSTANCE;
    }

    public final void buyDiamond(long j, InterfaceC21185817oj interfaceC21185817oj) {
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("diamond_count", Long.valueOf(j).toString());
        Integer num = 0;
        c1635670sYc.LIZ("given_diamond_count", num.toString());
        c1635670sYc.LIZ("currency", num.toString());
        c1635670sYc.LIZ("source", num.toString());
        RxUtilKt.LIZIZ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/wallet_api/income_exchange/", TypesJVMKt.getJavaType(Reflection.typeOf(IncomeExchangeOrder.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(j, interfaceC21185817oj, 16), 715), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(interfaceC21185817oj, 392), 716)), this.cd);
    }

    public static final Unit buyDiamond$lambda$6(long j, InterfaceC21185817oj interfaceC21185817oj, ExtraResponse extraResponse) {
        long availableDiamonds;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        InterfaceC21148917im interfaceC21148917imRechargeCenter2;
        InterfaceC21148917im interfaceC21148917imRechargeCenter3;
        InterfaceC21148917im interfaceC21148917imRechargeCenter4;
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter4 = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter4.getAvailableDiamonds();
        } else {
            availableDiamonds = 0;
        }
        long j2 = availableDiamonds + j;
        IRechargeService iRechargeService2 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService2 != null && (interfaceC21148917imRechargeCenter3 = iRechargeService2.rechargeCenter()) != null) {
            interfaceC21148917imRechargeCenter3.setAvailableDiamonds(j2);
        }
        IRechargeService iRechargeService3 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService3 != null && (interfaceC21148917imRechargeCenter2 = iRechargeService3.rechargeCenter()) != null) {
            interfaceC21148917imRechargeCenter2.sync("exchange");
        }
        IRechargeService iRechargeService4 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService4 != null && (interfaceC21148917imRechargeCenter = iRechargeService4.rechargeCenter()) != null) {
            interfaceC21148917imRechargeCenter.syncExchangeInfo();
        }
        C21166617ld.LJI(Long.valueOf(j), "live_detail");
        if (interfaceC21185817oj != null) {
            interfaceC21185817oj.LIZLLL(null);
        }
        return Unit.INSTANCE;
    }

    public static final void bindData$lambda$3(CashExchangeDialogNew cashExchangeDialogNew, long j, long j2, View view) {
        Boolean boolValueOf;
        boolean z;
        ToggleButton toggleButton = cashExchangeDialogNew.mToggleButton;
        if (toggleButton != null) {
            if (toggleButton.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            toggleButton.setChecked(!z);
        }
        long j3 = j + j2;
        int i = cashExchangeDialogNew.mExchangeReason;
        ToggleButton toggleButton2 = cashExchangeDialogNew.mToggleButton;
        if (toggleButton2 != null) {
            boolValueOf = Boolean.valueOf(toggleButton2.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LIZLLL(j3, j2, i, 4, boolValueOf);
    }

    public final void bindData(ExchangeType type, IImageModel iImageModel, final long j, InterfaceC21185817oj interfaceC21185817oj) {
        String strLJJIIJ;
        String strLJJIII;
        long availableDiamonds;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        Intrinsics.checkNotNullParameter(type, "type");
        adjustLayoutByImage(iImageModel);
        ExchangeInfo exchangeInfo = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo();
        String strLIZ = C950950akE.LIZ((int) (j * 10.0f));
        String strLIZ2 = C950950akE.LIZ(exchangeInfo.getExchangeBalance() - (((int) j) * 10));
        this.mCurrency = C1621630sBy.LJJIII(R.string.__res_0x7f11925a);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11924b);
        int[] iArr = C21175117n0.LIZ;
        switch (iArr[type.ordinal()]) {
            case 1:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11925f, this.mCurrency);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119246);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 3;
                break;
            case 2:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11928c, this.mCurrency);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11924a);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 2;
                break;
            case 3:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119269, this.mCurrency);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119249);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 2;
                break;
            case 4:
            case 5:
            case 6:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119269, this.mCurrency);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119247);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                break;
            case 7:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119243, this.mCurrency);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119248);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 7;
                break;
            default:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119269, this.mCurrency);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119247);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 2;
                break;
        }
        Intrinsics.checkNotNull(strLJJIII2);
        String strValueOf = String.valueOf(j);
        String str = this.mCurrency;
        if (str == null) {
            str = "";
        }
        String dialogContent = formatDialogContent(strLIZ, strLJJIII2, strValueOf, str, strLJJIII);
        int i = iArr[type.ordinal()];
        if (i != 4) {
            if (i != 5) {
                if (i == 6) {
                    this.mExchangeReason = 5;
                }
            } else {
                this.mExchangeReason = 4;
            }
        } else {
            this.mExchangeReason = 2;
        }
        TextView textView = this.mTitle;
        if (textView != null) {
            textView.setText(strLJJIIJ);
        }
        TextView textView2 = this.mContentText;
        if (textView2 != null) {
            textView2.setText(dialogContent);
        }
        TextView textView3 = this.mCostBalance;
        if (textView3 != null) {
            textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11924f, C950950akE.LIZ(exchangeInfo.getExchangeBalance()), strLIZ2));
        }
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        } else {
            availableDiamonds = 0;
        }
        TextView textView4 = this.mCancelButton;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS2S0200200_43(availableDiamonds, j, interfaceC21185817oj, this, 2));
        }
        ImageView imageView = this.mImageClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS2S0200200_43(availableDiamonds, j, interfaceC21185817oj, this, 3));
        }
        Button button = this.mConfirmButton;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS2S0200200_43(availableDiamonds, j, interfaceC21185817oj, this, 4));
        }
        View view = this.mToggleButtonContainer;
        if (view != null) {
            final long j2 = availableDiamonds;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.17p7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CashExchangeDialogNew.bindData$lambda$3(this.a, j2, j, view2);
                }
            });
        }
        C21166617ld.LJFF(this.mExchangeReason);
    }

    private final String formatDialogContent(String str, String str2, String str3, String str4, String str5) {
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11924d, str, str2, str3, str4, str5);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        return strLJJIIJ;
    }

    public static final void bindData$lambda$2(long j, long j2, CashExchangeDialogNew cashExchangeDialogNew, InterfaceC21185817oj interfaceC21185817oj, View view) {
        Boolean boolValueOf;
        long j3 = j + j2;
        int i = cashExchangeDialogNew.mExchangeReason;
        ToggleButton toggleButton = cashExchangeDialogNew.mToggleButton;
        if (toggleButton != null) {
            boolValueOf = Boolean.valueOf(toggleButton.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LIZLLL(j3, j2, i, 1, boolValueOf);
        cashExchangeDialogNew.buyDiamond(j2, interfaceC21185817oj);
        ToggleButton toggleButton2 = cashExchangeDialogNew.mToggleButton;
        if (toggleButton2 != null && toggleButton2.isChecked() && !C17Q7.LIZ()) {
            C21198317qk.LIZ(R.string.__res_0x7f119261, 0);
        }
        cashExchangeDialogNew.checkboxData();
        cashExchangeDialogNew.dismiss();
    }

    public static final void bindData$lambda$0(long j, long j2, CashExchangeDialogNew cashExchangeDialogNew, InterfaceC21185817oj interfaceC21185817oj, View view) {
        Boolean boolValueOf;
        long j3 = j + j2;
        int i = cashExchangeDialogNew.mExchangeReason;
        ToggleButton toggleButton = cashExchangeDialogNew.mToggleButton;
        if (toggleButton != null) {
            boolValueOf = Boolean.valueOf(toggleButton.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LIZLLL(j3, j2, i, 2, boolValueOf);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.CASH_EXCHANGE_GIFT_SEND_SHOWN_NUMBER;
        if (pluginProperty.LIZ().intValue() < 3) {
            C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
        }
        if (interfaceC21185817oj != null) {
            interfaceC21185817oj.LIZJ();
        }
        cashExchangeDialogNew.dismiss();
    }

    public static final void bindData$lambda$1(InterfaceC21185817oj interfaceC21185817oj, long j, long j2, CashExchangeDialogNew cashExchangeDialogNew, View view) {
        Boolean boolValueOf;
        if (interfaceC21185817oj != null) {
            interfaceC21185817oj.LIZJ();
        }
        long j3 = j + j2;
        int i = cashExchangeDialogNew.mExchangeReason;
        ToggleButton toggleButton = cashExchangeDialogNew.mToggleButton;
        if (toggleButton != null) {
            boolValueOf = Boolean.valueOf(toggleButton.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LIZLLL(j3, j2, i, 3, boolValueOf);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.CASH_EXCHANGE_GIFT_SEND_SHOWN_NUMBER;
        if (pluginProperty.LIZ().intValue() < 3) {
            C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
        }
        cashExchangeDialogNew.dismiss();
    }
}
