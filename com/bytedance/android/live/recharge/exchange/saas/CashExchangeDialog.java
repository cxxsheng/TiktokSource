package com.bytedance.android.live.recharge.exchange.saas;

import X.C1254790ieI;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C21078917Ua;
import X.C21160317kc;
import X.C21163017l3;
import X.C21166217lZ;
import X.C21166617ld;
import X.C21167817lp;
import X.C21174517mu;
import X.C21174817mx;
import X.C21176517nE;
import X.C21180417nr;
import X.C21185617oh;
import X.C21190817pX;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C289910BHu;
import X.C658270Pl8;
import X.C950950akE;
import X.InterfaceC20992016yZ;
import X.InterfaceC21148917im;
import X.InterfaceC21182517oC;
import X.InterfaceC21185817oj;
import Y.ACListenerS2S0200200_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS2S0200100_43;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.saas.CashExchangeDialog;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.order.BusinessType;
import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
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
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class CashExchangeDialog extends AppCompatDialog {
    public static final C21190817pX Companion = new Object() { // from class: X.17pX
    };
    public Button mCancelButton;
    public Button mConfirmButton;
    public TextView mContentText;
    public View mContentView;
    public Context mContext;
    public int mExchangeReason;
    public HSImageView mGiftIcon;
    public View mIconBgView;
    public View mRootView;
    public TextView mTitle;
    public ToggleButton mToggleButton;
    public View mToggleButtonContainer;

    private final void checkboxData() {
        ToggleButton toggleButton = this.mToggleButton;
        if (toggleButton != null && toggleButton.isChecked()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.CASH_EXCHANGE_GIFT_SEND_CHECKED;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = C1621630sBy.LIZJ(280.0f);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CashExchangeDialog(Context context) {
        this(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_saas_CashExchangeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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
        View view = this.mIconBgView;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        HSImageView hSImageView = this.mGiftIcon;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIJI(hSImageView);
        }
        View view2 = this.mContentView;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            View view3 = this.mContentView;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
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

    private final void init(Context context) {
        this.mContext = context;
        View view = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d394c, (ViewGroup) null);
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
        this.mIconBgView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.kzh);
        View view4 = this.mRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        this.mTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.title);
        View view5 = this.mRootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view5 = null;
        }
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.d0e);
        View view6 = this.mRootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view6 = null;
        }
        this.mContentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.content);
        View view7 = this.mRootView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view7 = null;
        }
        this.mToggleButton = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._0sz_res_0x7f0aae72);
        View view8 = this.mRootView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view8 = null;
        }
        this.mToggleButtonContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._0s0_res_0x7f0aae73);
        View view9 = this.mRootView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view9 = null;
        }
        this.mCancelButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.cuq);
        View view10 = this.mRootView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view10;
        }
        this.mConfirmButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cu8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CashExchangeDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public static final void bindData$lambda$2(CashExchangeDialog cashExchangeDialog, View view) {
        ToggleButton toggleButton = cashExchangeDialog.mToggleButton;
        if (toggleButton != null) {
            boolean z = false;
            if (toggleButton.isChecked()) {
                z = true;
            }
            toggleButton.setChecked(!z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void buyDiamond(long j, InterfaceC21185817oj interfaceC21185817oj) {
        new C21078917Ua("CashExchangeDialog", null).LIZIZ("buyDiamond begin.");
        C21176517nE c21176517nE = new C21176517nE((int) j, 0, 0);
        InterfaceC21182517oC interfaceC21182517oCLJII = C21160317kc.LJII(C21163017l3.LIZIZ());
        C21166217lZ c21166217lZ = new C21166217lZ();
        c21166217lZ.LJIIIIZZ("gift_sendgift");
        c21166217lZ.LJI("");
        c21166217lZ.LJ("");
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        C21174517mu c21174517muLJIJ = interfaceC21182517oCLJII.LJIJ(c21176517nE, new C21167817lp(c21166217lZ, (String) null, false, (int) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (JSONObject) objArr, (NoPasswordPayType) objArr2, (Map) objArr3, 4094), BusinessType.ExchangeOnly);
        Intrinsics.checkNotNullExpressionValue(C21180417nr.LIZ(c21174517muLJIJ.LJ, true).filter(new C21185617oh()).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new AObjectS2S0200100_43(c21174517muLJIJ, interfaceC21185817oj, j, 9), 339)), "subscribe(...)");
    }

    public final void bindData(ExchangeType type, IImageModel iImageModel, final long j, InterfaceC21185817oj interfaceC21185817oj) {
        String strLJJIIJ;
        String strLJJIII;
        final long availableDiamonds;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        Intrinsics.checkNotNullParameter(type, "type");
        adjustLayoutByImage(iImageModel);
        ExchangeInfo exchangeInfo = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo();
        int i = (int) (j * 10.0f);
        C950950akE.LIZ(i);
        C950950akE.LIZ(exchangeInfo.getExchangeBalance() - (((int) j) * 10));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119277);
        int[] iArr = C21174817mx.LIZ;
        switch (iArr[type.ordinal()]) {
            case 1:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11925e, String.valueOf(j));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11925d);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 3;
                break;
            case 2:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119268, String.valueOf(j));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11928b);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 2;
                break;
            case 3:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119268, String.valueOf(j));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119272);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 2;
                break;
            case 4:
            case 5:
            case 6:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119268, String.valueOf(j));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119263);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                break;
            case 7:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119268, String.valueOf(j));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119241);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 7;
                break;
            default:
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119268, String.valueOf(j));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119560);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.mExchangeReason = 2;
                break;
        }
        int i2 = iArr[type.ordinal()];
        if (i2 != 4) {
            if (i2 != 5) {
                if (i2 == 6) {
                    this.mExchangeReason = 5;
                }
            } else {
                this.mExchangeReason = 4;
            }
        } else {
            this.mExchangeReason = 2;
        }
        ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getHostContext();
        String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119245, String.valueOf(j), LiveCoinConfigUtils.INSTANCE.getCurrency(), ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getAppName(), C950950akE.LIZ(i));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
        TextView textView = this.mTitle;
        if (textView != null) {
            textView.setText(strLJJIIJ);
        }
        TextView textView2 = this.mContentText;
        if (textView2 != null) {
            textView2.setText(strLJJIIJ2);
        }
        Button button = this.mConfirmButton;
        if (button != null) {
            button.setText(strLJJIII);
        }
        Button button2 = this.mCancelButton;
        if (button2 != null) {
            button2.setText(strLJJIII2);
        }
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        } else {
            availableDiamonds = 0;
        }
        Button button3 = this.mCancelButton;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS2S0200200_43(availableDiamonds, j, this, interfaceC21185817oj, 0));
        }
        Button button4 = this.mConfirmButton;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS2S0200200_43(availableDiamonds, j, this, interfaceC21185817oj, 1));
        }
        View view = this.mToggleButtonContainer;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS80S0100000_43(this, 138));
        }
        ToggleButton toggleButton = this.mToggleButton;
        if (toggleButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(toggleButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.17ox
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    CashExchangeDialog.bindData$lambda$3(null, availableDiamonds, j, this, compoundButton, z);
                }
            });
        }
        C21166617ld.LJFF(this.mExchangeReason);
    }

    public static final void bindData$lambda$0(long j, long j2, CashExchangeDialog cashExchangeDialog, InterfaceC21185817oj interfaceC21185817oj, View view) {
        Boolean boolValueOf;
        long j3 = j + j2;
        int i = cashExchangeDialog.mExchangeReason;
        ToggleButton toggleButton = cashExchangeDialog.mToggleButton;
        if (toggleButton != null) {
            boolValueOf = Boolean.valueOf(toggleButton.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LIZJ(j3, j2, i, 2, boolValueOf);
        if (interfaceC21185817oj != null) {
            interfaceC21185817oj.LIZJ();
        }
        cashExchangeDialog.checkboxData();
        cashExchangeDialog.dismiss();
    }

    public static final void bindData$lambda$1(long j, long j2, CashExchangeDialog cashExchangeDialog, InterfaceC21185817oj interfaceC21185817oj, View view) {
        Boolean boolValueOf;
        long j3 = j + j2;
        int i = cashExchangeDialog.mExchangeReason;
        ToggleButton toggleButton = cashExchangeDialog.mToggleButton;
        if (toggleButton != null) {
            boolValueOf = Boolean.valueOf(toggleButton.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LIZJ(j3, j2, i, 1, boolValueOf);
        cashExchangeDialog.checkboxData();
        cashExchangeDialog.buyDiamond(j2, interfaceC21185817oj);
        cashExchangeDialog.dismiss();
    }

    public static final void bindData$lambda$3(CompoundButton.OnCheckedChangeListener onCheckedChangeListener, long j, long j2, CashExchangeDialog cashExchangeDialog, CompoundButton compoundButton, boolean z) {
        Boolean boolValueOf;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
        long j3 = j + j2;
        int i = cashExchangeDialog.mExchangeReason;
        ToggleButton toggleButton = cashExchangeDialog.mToggleButton;
        if (toggleButton != null) {
            boolValueOf = Boolean.valueOf(toggleButton.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LIZJ(j3, j2, i, 3, boolValueOf);
    }
}
