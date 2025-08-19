package com.bytedance.android.live.recharge.exchange.dialog;

import X.AbstractC21185717oi;
import X.C1148780ftJ;
import X.C1148810ftM;
import X.C1148820ftN;
import X.C1254790ieI;
import X.C1481450oXs;
import X.C1486800ogV;
import X.C1580540r7h;
import X.C15979067i;
import X.C1621630sBy;
import X.C1635670sYc;
import X.C1637570sbg;
import X.C1638160scd;
import X.C1641000shD;
import X.C1643180skj;
import X.C1645460soP;
import X.C17HY;
import X.C17N2;
import X.C17OA;
import X.C17Q6;
import X.C17Q7;
import X.C17Q8;
import X.C1865307Ce;
import X.C20470314wc;
import X.C20470414wd;
import X.C21065917Pa;
import X.C21146617iP;
import X.C21147117iU;
import X.C21161317km;
import X.C21166417lb;
import X.C21166617ld;
import X.C21167317lk;
import X.C21167617ln;
import X.C21170417mF;
import X.C21174917my;
import X.C21178417nX;
import X.C21188817pD;
import X.C21190717pW;
import X.C21198317qk;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C274780Aj3;
import X.C791650Uum;
import X.C945080aal;
import X.C946760adT;
import X.InterfaceC1148790ftK;
import X.InterfaceC1429805bx;
import X.InterfaceC1458510nws;
import X.InterfaceC15980067j;
import X.InterfaceC21185817oj;
import X.InterfaceC21186817ot;
import X.InterfaceC21188417p9;
import X.InterfaceC921800ZzD;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.live.recharge.exchange.dialog.CashExchangeDialogNew;
import com.bytedance.android.live.recharge.exchange.model.ReqFrom;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceKey;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.platform.business.IExchangeStatusService;
import com.bytedance.android.live.recharge.trace.ExchangeTraceEvent;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.deviceregister.DeviceRegisterManager;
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
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class CashExchangeDialogNew extends AbsCashExchangeDialog implements InterfaceC1429805bx {
    public static final C21190717pW Companion = new Object() { // from class: X.17pW
    };
    public final boolean absCashExchangeDialogFrequency;
    public JSONObject currencyType;
    public C21167317lk dateCalculator;
    public String exchangeReasonNew;
    public LifecycleRegistry lifecycleRegistry;
    public Button mConfirmButton;
    public TextView mContentText;
    public View mContentView;
    public Context mContext;
    public TextView mCostBalance;
    public String mCurrency;
    public Disposable mDisposable;
    public C21166417lb mExchangeDialogVm;
    public int mExchangeReason;
    public Dialog mExchangeTipDialog;
    public HSImageView mGiftIcon;
    public ViewGroup mGoldAwardView;
    public ImageView mImageClose;
    public String mRequestPage;
    public View mRootView;
    public TextView mTaskAwardTv;
    public TextView mTitle;
    public ToggleButton mToggleButton;
    public View mToggleButtonContainer;
    public final CompositeDisposable subscriptions;

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.lifecycleRegistry;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        this.subscriptions.clear();
    }

    private final void checkboxData() {
        Boolean boolValueOf;
        if (!this.absCashExchangeDialogFrequency) {
            ToggleButton toggleButton = this.mToggleButton;
            if (toggleButton != null) {
                boolValueOf = Boolean.valueOf(toggleButton.isChecked());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                C17Q7.LIZJ(true);
                if (C17N2.LIZ() < 3) {
                    C17N2.LIZJ.setValue(null, C17N2.LIZ[1], Integer.valueOf(C17N2.LIZ() + 1));
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                return;
            }
            C17Q7.LIZJ(false);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = C1621630sBy.LIZJ(280.0f);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
        Preference preference = C17N2.LIZIZ;
        KProperty<?>[] kPropertyArr = C17N2.LIZ;
        Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) preference.getValue(null, kPropertyArr[0]));
        String deviceId = DeviceRegisterManager.getDeviceId();
        this.dateCalculator.getClass();
        String str = new SimpleDateFormat("yyyy-MM-dd-HH-mm").format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNull(str);
        mutableMap.put(deviceId, str);
        preference.setValue(null, kPropertyArr[0], mutableMap);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AbsCashExchangeDialog absCashExchangeDialog) {
        super.show();
        DialogLancet.injectIfEnable(absCashExchangeDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AbsCashExchangeDialog absCashExchangeDialog) {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absCashExchangeDialog);
        C1254790ieI.LIZ(absCashExchangeDialog);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CashExchangeDialogNew(Context context) {
        this(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    private final void recordExchangeTraceParams(Map<String, String> map) {
        C17Q6.LIZJ(map);
        C17Q6.LIZIZ(ExchangeTraceKey.KEY_IS_LACK_DIAMOND_DIALOG, ProfileManager.VERSION);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AbsCashExchangeDialog absCashExchangeDialog) {
        Intrinsics.checkNotNull(absCashExchangeDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(absCashExchangeDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(absCashExchangeDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(absCashExchangeDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AbsCashExchangeDialog absCashExchangeDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absCashExchangeDialog);
        } else {
            ModalEventMonitor.record(3, absCashExchangeDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absCashExchangeDialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPayStateChange(C21170417mF c21170417mF) {
        Integer numValueOf;
        if (c21170417mF != null && (numValueOf = Integer.valueOf(c21170417mF.LIZ)) != null) {
            if (numValueOf.intValue() == 5 || numValueOf.intValue() == 6) {
                this.lifecycleRegistry.markState(Lifecycle.State.DESTROYED);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AbsCashExchangeDialog absCashExchangeDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(absCashExchangeDialog);
        if (absCashExchangeDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((absCashExchangeDialog instanceof BottomSheetDialog) || (absCashExchangeDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (absCashExchangeDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(absCashExchangeDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(absCashExchangeDialog);
    }

    private final void recordAutoExchangeStatus(boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        sb.append(str);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        C17Q8 c17q8 = C17Q8.LIZ;
        c17q8.getClass();
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        C17Q8.LJ.setValue(c17q8, C17Q8.LIZIZ[3], strRelease);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AbsCashExchangeDialog absCashExchangeDialog) {
        INVOKESPECIAL_com_bytedance_android_live_recharge_exchange_dialog_CashExchangeDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(absCashExchangeDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((absCashExchangeDialog instanceof Dialog) && absCashExchangeDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(absCashExchangeDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (absCashExchangeDialog instanceof Dialog) && absCashExchangeDialog != null) {
                c2252541CzJ.LJIIIIZZ(absCashExchangeDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (absCashExchangeDialog instanceof Dialog) && absCashExchangeDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(absCashExchangeDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (absCashExchangeDialog instanceof Dialog) && absCashExchangeDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(absCashExchangeDialog));
        }
    }

    private final void adjustLayoutByImage(IImageModel iImageModel) {
        ViewGroup.LayoutParams layoutParams;
        List<String> urls;
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null && !urls.isEmpty()) {
            HSImageView hSImageView = this.mGiftIcon;
            if (hSImageView != null) {
                ImageLoader.LJIIJJI(hSImageView, iImageModel);
                return;
            }
            return;
        }
        HSImageView hSImageView2 = this.mGiftIcon;
        if (hSImageView2 != null) {
            C1638160scd.LIZLLL(hSImageView2);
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

    private final void init(Context context) {
        MutableLiveData<C21170417mF> mutableLiveData;
        this.mContext = context;
        C21166417lb c21166417lb = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3949, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        View view = this.mRootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        this.mGiftIcon = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j0g);
        View view2 = this.mRootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        this.mTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.title);
        View view3 = this.mRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d0e);
        View view4 = this.mRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        this.mContentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.content);
        View view5 = this.mRootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view5 = null;
        }
        this.mToggleButton = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._0sz_res_0x7f0aae72);
        View view6 = this.mRootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view6 = null;
        }
        this.mToggleButtonContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0s0_res_0x7f0aae73);
        View view7 = this.mRootView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view7 = null;
        }
        this.mConfirmButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.hz5);
        View view8 = this.mRootView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view8 = null;
        }
        this.mGoldAwardView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.z1e);
        View view9 = this.mRootView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view9 = null;
        }
        this.mTaskAwardTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.z1g);
        View view10 = this.mRootView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view10 = null;
        }
        this.mCostBalance = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.e9c);
        View view11 = this.mRootView;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view11 = null;
        }
        this.mImageClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.h0b);
        C1481450oXs.LIZ().getClass();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC21188417p9 interfaceC21188417p9 = (InterfaceC21188417p9) ((InterfaceC1458510nws) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC21188417p9.class));
        if (interfaceC21188417p9 instanceof C21166417lb) {
            c21166417lb = (C21166417lb) interfaceC21188417p9;
        }
        this.mExchangeDialogVm = c21166417lb;
        this.lifecycleRegistry.markState(Lifecycle.State.STARTED);
        C21166417lb c21166417lb2 = this.mExchangeDialogVm;
        if (c21166417lb2 != null && (mutableLiveData = c21166417lb2.a) != null) {
            mutableLiveData.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 90));
        }
    }

    public static final Unit setDialogUI$lambda$10$lambda$9(CashExchangeDialogNew cashExchangeDialogNew, JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        C946760adT.LIZ(extra, cashExchangeDialogNew.currencyType);
        return Unit.INSTANCE;
    }

    public static final Unit setDialogUI$lambda$12(CashExchangeDialogNew cashExchangeDialogNew, JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        C946760adT.LIZ(extra, cashExchangeDialogNew.currencyType);
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.live.recharge.exchange.dialog.AbsCashExchangeDialog
    public void buyDiamond(long j, InterfaceC21185817oj interfaceC21185817oj) {
        C21166417lb c21166417lb = this.mExchangeDialogVm;
        if (c21166417lb != null) {
            c21166417lb.gW0(j, interfaceC21185817oj, false, 0, 0);
        }
    }

    public static final void setDialogUI$lambda$11(CashExchangeDialogNew cashExchangeDialogNew, View view) {
        boolean z;
        ToggleButton toggleButton = cashExchangeDialogNew.mToggleButton;
        boolean zIsChecked = false;
        if (toggleButton != null) {
            if (toggleButton.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            toggleButton.setChecked(true ^ z);
        }
        ToggleButton toggleButton2 = cashExchangeDialogNew.mToggleButton;
        if (toggleButton2 != null) {
            zIsChecked = toggleButton2.isChecked();
        }
        cashExchangeDialogNew.recordAutoExchangeStatus(zIsChecked);
    }

    private final void trySetLayoutTopMargin(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CashExchangeDialogNew(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.subscriptions = new CompositeDisposable();
        this.mRequestPage = "gift_sendgift";
        this.dateCalculator = new C21167317lk();
        this.lifecycleRegistry = new LifecycleRegistry(this);
        this.absCashExchangeDialogFrequency = C21167617ln.LIZJ();
        this.currencyType = new JSONObject();
        this.exchangeReasonNew = "";
        init(context);
    }

    private final String formatDialogContent(String str, String str2, String str3, String str4, String str5) {
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11924d, str, str2, str3, str4, str5);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        return strLJJIIJ;
    }

    public static final void setDialogUI$lambda$7(InterfaceC21185817oj interfaceC21185817oj, long j, long j2, CashExchangeDialogNew cashExchangeDialogNew, int i, View view) {
        Boolean boolValueOf;
        if (interfaceC21185817oj != null) {
            interfaceC21185817oj.LIZJ();
        }
        long j3 = j + j2;
        ToggleButton toggleButton = cashExchangeDialogNew.mToggleButton;
        if (toggleButton != null) {
            boolValueOf = Boolean.valueOf(toggleButton.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LJ(j3, j2, 3, boolValueOf, Integer.valueOf(i), "close");
        if (C17N2.LIZ() < 3) {
            C17N2.LIZJ.setValue(null, C17N2.LIZ[1], Integer.valueOf(C17N2.LIZ() + 1));
        }
        cashExchangeDialogNew.lifecycleRegistry.markState(Lifecycle.State.DESTROYED);
        cashExchangeDialogNew.dismiss();
    }

    @Override // com.bytedance.android.live.recharge.exchange.dialog.AbsCashExchangeDialog
    public void bindData(ExchangeType type, IImageModel iImageModel, long j, String str, boolean z, Map<String, String> extraMap, InterfaceC21185817oj interfaceC21185817oj) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        realBindDialog(str, type, iImageModel, j, z, extraMap, interfaceC21185817oj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void setDialogUI$lambda$10(long j, long j2, CashExchangeDialogNew cashExchangeDialogNew, int i, InterfaceC21185817oj interfaceC21185817oj, boolean z, View view) {
        Boolean boolValueOf;
        boolean z2;
        ToggleButton toggleButton;
        if (C1645460soP.LIZ() == 6) {
            HashMap map = (HashMap) C17N2.LJIIIIZZ.getValue(null, C17N2.LIZ[7]);
            map.put("click_exchange", 1L);
            map.put("click_exchange_timestamp", Long.valueOf(System.currentTimeMillis()));
            C17N2.LIZLLL(map);
        }
        long j3 = j + j2;
        ToggleButton toggleButton2 = cashExchangeDialogNew.mToggleButton;
        if (toggleButton2 != null) {
            boolValueOf = Boolean.valueOf(toggleButton2.isChecked());
        } else {
            boolValueOf = null;
        }
        C21166617ld.LJ(j3, j2, 1, boolValueOf, Integer.valueOf(i), "main_btn");
        cashExchangeDialogNew.checkboxData();
        cashExchangeDialogNew.buyDiamond(j2, interfaceC21185817oj);
        ToggleButton toggleButton3 = cashExchangeDialogNew.mToggleButton;
        boolean z3 = true;
        if ((toggleButton3 == null || toggleButton3.isChecked() != z) && C20470414wd.LIZ()) {
            RechargeScope rechargeScopeLIZLLL = C1481450oXs.LIZ().LIZLLL();
            ScopeManager.LIZ.getClass();
            IExchangeStatusService iExchangeStatusService = (IExchangeStatusService) ScopeManager.LJFF(rechargeScopeLIZLLL, IExchangeStatusService.class);
            if (iExchangeStatusService != null && iExchangeStatusService.isExchangeStatusUnsync()) {
                int value = ReqFrom.UnKnown.getValue();
                ToggleButton toggleButton4 = cashExchangeDialogNew.mToggleButton;
                if (toggleButton4 != null && toggleButton4.isChecked()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iExchangeStatusService.syncExchangeStatus(value, z2);
            }
        }
        ToggleButton toggleButton5 = cashExchangeDialogNew.mToggleButton;
        if (toggleButton5 != null && toggleButton5.isChecked() && !z && !cashExchangeDialogNew.absCashExchangeDialogFrequency) {
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119260, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()), 0);
        }
        if (cashExchangeDialogNew.absCashExchangeDialogFrequency && (toggleButton = cashExchangeDialogNew.mToggleButton) != null && toggleButton.isChecked()) {
            ToggleButton toggleButton6 = cashExchangeDialogNew.mToggleButton;
            if (toggleButton6 == null || !toggleButton6.isChecked()) {
                z3 = false;
            }
            C17N2.LJII.setValue(null, C17N2.LIZ[6], Boolean.valueOf(z3));
        }
        C21065917Pa.LIZ(ExchangeTraceEvent.DIAMOND_AUTO_EXCHANGE.getEventType(), "dialog_confirm", new AObjectS332S0100000_43(cashExchangeDialogNew, 255));
        cashExchangeDialogNew.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v50, types: [T, java.lang.Object, java.lang.String] */
    private final void realBindDialog(final String str, final ExchangeType exchangeType, IImageModel iImageModel, final long j, final boolean z, final Map<String, String> map, final InterfaceC21185817oj interfaceC21185817oj) {
        AbstractC21185717oi abstractC21185717oiLIZ;
        Integer numValueOf;
        Integer numValueOf2;
        final int iIntValue;
        String strLJJIII;
        String strLJJIII2;
        recordExchangeTraceParams(map);
        adjustLayoutByImage(iImageModel);
        final ExchangeInfo exchangeInfo = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo();
        final String strLIZ = C791650Uum.LIZ(j * 10);
        if (C20470314wc.LIZ()) {
            abstractC21185717oiLIZ = C21188817pD.LIZ;
        } else {
            abstractC21185717oiLIZ = C21178417nX.LIZ();
        }
        InterfaceC921800ZzD service = C21161317km.a.getService(InterfaceC21186817ot.class);
        Intrinsics.checkNotNull(service);
        final long jLIZIZ = ((InterfaceC21186817ot) service).LIZIZ(abstractC21185717oiLIZ);
        int i = (int) j;
        String strLIZIZ = C791650Uum.LIZIZ(jLIZIZ - (i * 10));
        Integer numValueOf3 = null;
        if (exchangeInfo != null) {
            numValueOf = Integer.valueOf(exchangeInfo.getLeftAmount());
        } else {
            numValueOf = null;
        }
        Integer numValueOf4 = Integer.valueOf(i);
        if (exchangeInfo != null) {
            numValueOf2 = Integer.valueOf(exchangeInfo.getRebateLimit());
            numValueOf3 = Integer.valueOf(exchangeInfo.getGiftAmount());
        } else {
            numValueOf2 = null;
        }
        if (numValueOf2 != null && numValueOf2.intValue() != 0 && numValueOf != null && numValueOf4 != null && numValueOf3 != null) {
            iIntValue = ((numValueOf.intValue() + numValueOf4.intValue()) / numValueOf2.intValue()) * numValueOf3.intValue();
        } else {
            iIntValue = 0;
        }
        Button button = this.mConfirmButton;
        if (button != null) {
            button.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119264, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        }
        LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
        this.mCurrency = liveCoinConfigUtils.getCurrency();
        TextView textView = this.mCostBalance;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11924f, C791650Uum.LIZIZ(jLIZIZ), strLIZIZ));
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = "";
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        if (C21167617ln.LIZLLL() && !C20470314wc.LIZ()) {
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("diamond_count", Long.valueOf(j).toString());
            Integer num = 0;
            c1635670sYc.LIZ("source", num.toString());
            Integer num2 = 1;
            c1635670sYc.LIZ("exchange_type", num2.toString());
            Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/wallet_api/trial_exchange_income/", TypesJVMKt.getJavaType(Reflection.typeOf(C1580540r7h.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).singleOrError();
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            final int i2 = iIntValue;
            Disposable disposableSubscribe = singleSingleOrError.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.17oD
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CashExchangeDialogNew.realBindDialog$lambda$3(this.a, objectRef, objectRef2, j, jLIZIZ, exchangeInfo, str, exchangeType, z, iIntValue, map, interfaceC21185817oj, (ExtraResponse) obj);
                }
            }, 505), new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.17oY
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CashExchangeDialogNew.realBindDialog$lambda$5(objectRef, objectRef2, this, strLIZ, j, str, exchangeType, z, i2, map, interfaceC21185817oj, (Throwable) obj);
                }
            }, 506));
            RxUtilKt.LIZIZ(disposableSubscribe, this.subscriptions);
            Intrinsics.checkNotNull(disposableSubscribe);
            return;
        }
        if (C20470314wc.LIZ()) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11924c);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11924b);
        }
        switch (C21174917my.LIZ[exchangeType.ordinal()]) {
            case 1:
            case 2:
                ?? LJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11925f, liveCoinConfigUtils.getCurrencyDesc());
                Intrinsics.checkNotNullExpressionValue(LJJIIJ, "getString(...)");
                objectRef.element = LJJIIJ;
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119246);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                TextView textView2 = this.mCostBalance;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119254, C791650Uum.LIZIZ(jLIZIZ), strLIZIZ));
                }
                Button button2 = this.mConfirmButton;
                if (button2 != null) {
                    button2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11926f, liveCoinConfigUtils.getCurrencyDesc()));
                    break;
                }
                break;
            case 3:
                ?? LJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11928c, liveCoinConfigUtils.getCurrencyDesc());
                Intrinsics.checkNotNullExpressionValue(LJJIIJ2, "getString(...)");
                objectRef.element = LJJIIJ2;
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11924a);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                Button button3 = this.mConfirmButton;
                if (button3 != null) {
                    button3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119289, liveCoinConfigUtils.getCurrencyDesc()));
                    break;
                }
                break;
            case 4:
                ?? LJJIIJ3 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119269, liveCoinConfigUtils.getCurrencyDesc());
                Intrinsics.checkNotNullExpressionValue(LJJIIJ3, "getString(...)");
                objectRef.element = LJJIIJ3;
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119249);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                break;
            case 5:
            case 6:
            case 7:
                ?? LJJIIJ4 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119269, liveCoinConfigUtils.getCurrencyDesc());
                Intrinsics.checkNotNullExpressionValue(LJJIIJ4, "getString(...)");
                objectRef.element = LJJIIJ4;
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119247);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                break;
            case 8:
                ?? LJJIIJ5 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119269, liveCoinConfigUtils.getCurrencyDesc());
                Intrinsics.checkNotNullExpressionValue(LJJIIJ5, "getString(...)");
                objectRef.element = LJJIIJ5;
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119247);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                break;
            case 9:
                ?? LJJIIJ6 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119243, liveCoinConfigUtils.getCurrencyDesc());
                Intrinsics.checkNotNullExpressionValue(LJJIIJ6, "getString(...)");
                objectRef.element = LJJIIJ6;
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119248);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                break;
            default:
                ?? LJJIIJ7 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119269, liveCoinConfigUtils.getCurrencyDesc());
                Intrinsics.checkNotNullExpressionValue(LJJIIJ7, "getString(...)");
                objectRef.element = LJJIIJ7;
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119247);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                break;
        }
        Intrinsics.checkNotNull(strLJJIII);
        String strValueOf = String.valueOf(j);
        String str3 = this.mCurrency;
        if (str3 != null) {
            str2 = str3;
        }
        setDialogUI(str, exchangeType, (String) objectRef.element, formatDialogContent(strLIZ, strLJJIII, strValueOf, str2, strLJJIII2), j, z, iIntValue, map, interfaceC21185817oj);
    }

    private final void setDialogUI(String str, ExchangeType exchangeType, String str2, String str3, final long j, final boolean z, final int i, Map<String, String> map, final InterfaceC21185817oj interfaceC21185817oj) {
        boolean z2;
        Button button;
        String strLJJIIJ;
        String str4 = "7";
        switch (C21174917my.LIZ[exchangeType.ordinal()]) {
            case 1:
                this.exchangeReasonNew = GeckoXAdapter.DEFAULT_BUCKET_ID;
                break;
            case 2:
                this.exchangeReasonNew = "13";
                break;
            case 3:
                this.exchangeReasonNew = "14";
                break;
            case 4:
            default:
                this.exchangeReasonNew = "";
                break;
            case 5:
                this.exchangeReasonNew = "5";
                String str5 = map.get("gift_source");
                if (!StringUtils.isEmpty(str5)) {
                    if (!Intrinsics.areEqual(str5, "convenient") && (str4 = (String) ((Map) C21146617iP.LJI.getValue(null, C21146617iP.LIZ[5])).get(str5)) == null) {
                        str4 = "";
                    }
                    this.exchangeReasonNew = str4;
                    break;
                }
                break;
            case 6:
                this.exchangeReasonNew = "7";
                break;
            case 7:
                this.exchangeReasonNew = "12";
                break;
            case 8:
                this.exchangeReasonNew = "10";
                break;
            case 9:
                this.exchangeReasonNew = "11";
                break;
        }
        InterfaceC1148790ftK<?> interfaceC1148790ftK = C1148780ftJ.LIZ.get(C1148810ftM.class);
        Intrinsics.checkNotNull(interfaceC1148790ftK, "null cannot be cast to non-null type com.bytedance.android.livesdk.revenue.log.IRevLiveLogFilter<T of com.bytedance.android.live.recharge.utils.LiveLogger.getFilter>");
        interfaceC1148790ftK.LIZ(new C1148820ftN(this.exchangeReasonNew, 6));
        TextView textView = this.mTitle;
        if (textView != null) {
            textView.setText(str2);
        }
        TextView textView2 = this.mContentText;
        if (textView2 != null) {
            textView2.setText(str3);
        }
        final long availableDiamonds = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds();
        ImageView imageView = this.mImageClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.17ov
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CashExchangeDialogNew.setDialogUI$lambda$7(interfaceC21185817oj, availableDiamonds, j, this, i, view);
                }
            });
        }
        Button button2 = this.mConfirmButton;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new View.OnClickListener() { // from class: X.17ow
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CashExchangeDialogNew.setDialogUI$lambda$10(availableDiamonds, j, this, i, interfaceC21185817oj, z, view);
                }
            });
        }
        View view = this.mToggleButtonContainer;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS80S0100000_43(this, 113));
        }
        if (C1641000shD.LIZIZ() && ((Number) C17OA.LIZJ.getValue(null, C17OA.LIZ[1])).intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || (C1641000shD.LIZIZ() && ((Number) C17OA.LIZJ.getValue(null, C17OA.LIZ[1])).intValue() == 2)) {
            TextView textView3 = this.mTitle;
            if (textView3 != null) {
                C1638160scd.LIZLLL(textView3);
            }
            trySetLayoutTopMargin(this.mContentText, C1621630sBy.LIZJ(25.0f));
            TextView textView4 = this.mContentText;
            if (textView4 != null) {
                textView4.setTypeface(Typeface.DEFAULT_BOLD);
            }
            TextView textView5 = this.mCostBalance;
            if (textView5 != null) {
                textView5.setTextSize(14.0f);
            }
            Button button3 = this.mConfirmButton;
            if (button3 != null) {
                button3.setText(str2);
            }
            if (i > 0) {
                Button button4 = this.mConfirmButton;
                if (button4 != null) {
                    button4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119262, str2, String.valueOf(i)));
                }
                if ((exchangeType == ExchangeType.EXCHANGE_TYPE_GIFT || exchangeType == ExchangeType.EXCHANGE_TYPE_FAST_GIFT || exchangeType == ExchangeType.EXCHANGE_TYPE_GIFT_GUIDE) && (button = this.mConfirmButton) != null) {
                    button.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11928d, String.valueOf(i)));
                }
            }
        }
        if ((C1641000shD.LIZIZ() || C1641000shD.LIZJ()) && ((C21147117iU) C21146617iP.LIZIZ.getValue(null, C21146617iP.LIZ[0])).LIZIZ()) {
            ((ToggleButton) findViewById(R.id._0sz_res_0x7f0aae72)).setChecked(z);
            TextView textView6 = (TextView) findViewById(R.id._1qk_res_0x7f0ab45d);
            if (this.absCashExchangeDialogFrequency) {
                strLJJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f119657);
            } else {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a81e, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc());
            }
            textView6.setText(strLJJIIJ);
        } else {
            TextView textView7 = (TextView) findViewById(R.id._1qk_res_0x7f0ab45d);
            if (textView7 != null) {
                textView7.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a81e, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
            }
        }
        if (!TextUtils.isEmpty(str)) {
            ViewGroup viewGroup = this.mGoldAwardView;
            if (viewGroup != null) {
                C1638160scd.LJ(viewGroup);
            }
            TextView textView8 = this.mTaskAwardTv;
            if (textView8 != null) {
                textView8.setText(str);
            }
        }
        C1148780ftJ.LIZLLL("livesdk_exchange_paypopup_show", new HashMap(), IRoom.class, C274780Aj3.class, C1148810ftM.class);
        C21065917Pa.LIZ(ExchangeTraceEvent.DIAMOND_AUTO_EXCHANGE.getEventType(), "show_prompt_dialog", new AObjectS332S0100000_43(this, 254));
        if (C21167617ln.LIZLLL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, java.lang.String] */
    public static final Unit realBindDialog$lambda$5(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, CashExchangeDialogNew cashExchangeDialogNew, String str, long j, String str2, ExchangeType exchangeType, boolean z, int i, Map map, InterfaceC21185817oj interfaceC21185817oj, Throwable th) {
        ?? LJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119269, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc());
        Intrinsics.checkNotNullExpressionValue(LJJIIJ, "getString(...)");
        objectRef.element = LJJIIJ;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11924b);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strValueOf = String.valueOf(j);
        String str3 = cashExchangeDialogNew.mCurrency;
        if (str3 == null) {
            str3 = "";
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119247);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        ?? dialogContent = cashExchangeDialogNew.formatDialogContent(str, strLJJIII, strValueOf, str3, strLJJIII2);
        objectRef2.element = dialogContent;
        cashExchangeDialogNew.exchangeReasonNew = "trial_exchange_income_error";
        cashExchangeDialogNew.setDialogUI(str2, exchangeType, (String) objectRef.element, dialogContent, j, z, i, map, interfaceC21185817oj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object, java.lang.String] */
    public static final Unit realBindDialog$lambda$3(CashExchangeDialogNew cashExchangeDialogNew, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, long j, long j2, ExchangeInfo exchangeInfo, String str, ExchangeType exchangeType, boolean z, int i, Map map, InterfaceC21185817oj interfaceC21185817oj, ExtraResponse extraResponse) {
        C1580540r7h c1580540r7h = (C1580540r7h) extraResponse.LIZJ;
        int i2 = c1580540r7h.a;
        int i3 = c1580540r7h.b;
        cashExchangeDialogNew.currencyType = C21167617ln.LIZ(i2, i3);
        LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
        ?? LJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119253, liveCoinConfigUtils.getCurrencyDesc());
        Intrinsics.checkNotNullExpressionValue(LJJIIJ, "getString(...)");
        objectRef.element = LJJIIJ;
        if (i3 == 0) {
            ?? LJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119255, String.valueOf(j), liveCoinConfigUtils.getCurrency());
            Intrinsics.checkNotNullExpressionValue(LJJIIJ2, "getString(...)");
            objectRef2.element = LJJIIJ2;
            TextView textView = cashExchangeDialogNew.mCostBalance;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119256, C791650Uum.LIZIZ(j2)));
            }
        } else if (i2 != 0) {
            ?? LJJIIJ3 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119251, String.valueOf(j), liveCoinConfigUtils.getCurrency());
            Intrinsics.checkNotNullExpressionValue(LJJIIJ3, "getString(...)");
            objectRef2.element = LJJIIJ3;
            TextView textView2 = cashExchangeDialogNew.mCostBalance;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119252, C791650Uum.LIZIZ(i2), C791650Uum.LIZIZ(i3)));
            }
        } else {
            ?? LJJIIJ4 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119257, String.valueOf(j), liveCoinConfigUtils.getCurrency());
            Intrinsics.checkNotNullExpressionValue(LJJIIJ4, "getString(...)");
            objectRef2.element = LJJIIJ4;
            TextView textView3 = cashExchangeDialogNew.mCostBalance;
            if (textView3 != null) {
                textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119258, Integer.valueOf(exchangeInfo.getMaxGoldCount()), liveCoinConfigUtils.getCurrency()));
            }
        }
        Button button = cashExchangeDialogNew.mConfirmButton;
        if (button != null) {
            button.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119250, liveCoinConfigUtils.getCurrencyDesc()));
        }
        C21166417lb c21166417lb = cashExchangeDialogNew.mExchangeDialogVm;
        if (c21166417lb != null) {
            c21166417lb.d = i3;
            c21166417lb.c = i2;
        }
        cashExchangeDialogNew.setDialogUI(str, exchangeType, (String) objectRef.element, (String) objectRef2.element, j, z, i, map, interfaceC21185817oj);
        return Unit.INSTANCE;
    }
}
