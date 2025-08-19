package com.bytedance.android.ec.common.impl.sku;

import X.C348190DeA;
import X.C348920DfL;
import X.C349300Dfx;
import X.C349430DgA;
import X.C350570Di0;
import X.C415730GBs;
import Y.AObjectS147S0100000_7;
import Y.ATListenerS617S0100000_7;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.common.api.opt.ECLiveClearScreen;
import com.bytedance.android.ec.common.impl.sku.SkuPanelFragment;
import com.bytedance.android.ec.common.impl.sku.module.SkuPanelGroupModule;
import com.bytedance.android.ec.common.impl.view.FixedDialog;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.event.RefreshSelectedPoiInfoEvent;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.model.sku.UpdatedSkuPanelInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class SkuPanelFragment extends BottomSheetDialogFragment implements QViewModelOwner, ISkuPanelService, SceneInterface {
    public static final C348190DeA Companion = new C348190DeA();
    public Function2<? super SkuParams, ? super Long, Unit> adLogCallBack;
    public BottomSheetBehavior<FrameLayout> behavior;
    public Function1<? super SkuShowAndDismissState, Unit> behaviorCallBack;
    public Function1<? super SkuCartResult, Unit> cartListener;
    public Context ctx;
    public long enterTime;
    public Function1<? super String, Unit> finishPlaybackPageListener;
    public Function0<String> promotionListEntranceInfo;
    public Function1<? super SkuProductDetailInfo, Unit> refreshDetailInfoCallback;
    public View rootView;
    public boolean shouldScrollToDouInstallment;
    public Function1<? super SkuCheckResult, Unit> skuCheckResultCallback;
    public ISkuLiveService skuLiveService;
    public final Lazy viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SkuViewModel.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 6), 7), new ALambdaS838S0100000_7(this, 8));
    public final QUIManager uiManager = new QUIManager();
    public C348920DfL closeHalfSkuSubscriber = new IECJsEventSubscriber() { // from class: X.0DfL
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            View view = this.LIZ.getView();
            if (view != null) {
                final SkuPanelFragment skuPanelFragment = this.LIZ;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Dfi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        skuPanelFragment.dismissAllowingStateLoss();
                    }
                });
            }
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/ec/common/impl/sku/SkuPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SkuPanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.bytedance.android.ec.common.api.ISkuPanelService
    public String getProductId() {
        String productId = getViewModel().b.getProductId();
        if (productId == null) {
            return "";
        }
        return productId;
    }

    public final SkuViewModel getViewModel() {
        return (SkuViewModel) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        super.onDestroy();
        this.uiManager.unbind(SkuPanelGroupModule.class);
        changeClearScreenUpon(4);
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(SkuPanelFragment.class, "a1.b5267", true);
    }

    private final void initScribe() {
        getViewModel().K.observe(this, new AObjectS147S0100000_7(this, 3));
        getViewModel().L.observe(this, new AObjectS147S0100000_7(this, 4));
    }

    private final void scrollIfNeeded() {
        final ScrollView scrollView;
        View view = this.rootView;
        if (view != null) {
            scrollView = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk_);
        } else {
            scrollView = null;
        }
        if (this.shouldScrollToDouInstallment && scrollView != null) {
            TimonTransmit.android_view_View_postDelayed(scrollView, new Runnable() { // from class: X.0Dfm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ScrollView scrollView2 = scrollView;
                    scrollView2.scrollTo(0, scrollView2.getBottom());
                }
            }, 500L);
        }
    }

    private final void sendShowEvent() {
        if (ECSettingKeys.getECOM_SKU_JS_EVENT_OPT()) {
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "stage", "will_show");
            ECLiveHybridUtil.enqueueEvent("ecom.sku.show", jSONObject);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.sku10", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e.toString());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (this.ctx == null) {
            Context context = super.getContext();
            Context contextPluginContext = null;
            if (context != null) {
                contextPluginContext = PluginResourcesKt.pluginContext(context, true);
            }
            this.ctx = contextPluginContext;
        }
        return this.ctx;
    }

    private final void postDurationEvent() {
        SkuViewModel.hl1(getViewModel(), "product_params_duration", new Pair[]{TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - getViewModel().b.getResumeTime())), TuplesKt.to("close_method", getViewModel().v1)}, null, null, null, 28);
    }

    private final void sendDismissEvent() {
        if (ECSettingKeys.getECOM_SKU_JS_EVENT_OPT()) {
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "sku_session_id", getViewModel().b.getSkuSessionId());
            KtSafeMethodExtensionKt.safePut(jSONObject, "stage", "will_dismiss");
            KtSafeMethodExtensionKt.safePut(jSONObject, "close_type", Integer.valueOf(getViewModel().v4.getCloseType()));
            ECLiveHybridUtil.enqueueEvent("ecom.sku.dismiss", jSONObject);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
        ECLiveHybridUtil.unregisterJsEventSubscriber("closeHalfSku", this.closeHalfSkuSubscriber);
        ProductPoiInfoHelper productPoiInfoHelper = ProductPoiInfoHelper.INSTANCE;
        ECLiveHybridUtil.unregisterJsEventSubscriber("updateSelectedShop", productPoiInfoHelper.getJsEventSubscriber());
        ECLiveHybridUtil.unregisterJsEventSubscriber("CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE", C349300Dfx.LIZ);
        if (!getViewModel().b.isFromAnchorV3()) {
            productPoiInfoHelper.clearSelectedData();
        }
    }

    private final void initArguments() {
        SkuParams skuParams;
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("sku_param");
        }
        if ((serializable instanceof SkuParams) && (skuParams = (SkuParams) serializable) != null) {
            getViewModel().tl1(skuParams, this.skuLiveService, BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this)), this.promotionListEntranceInfo, this.adLogCallBack, this.finishPlaybackPageListener, this.refreshDetailInfoCallback, this.cartListener, this.skuCheckResultCallback);
            getViewModel().ol1();
            this.shouldScrollToDouInstallment = skuParams.getScrollToDouInstallment();
        }
    }

    public final void setAdLogCallBack(Function2<? super SkuParams, ? super Long, Unit> function2) {
        this.adLogCallBack = function2;
    }

    public final void setBehaviorCallBack(Function1<? super SkuShowAndDismissState, Unit> function1) {
        this.behaviorCallBack = function1;
    }

    public final void setCartListener(Function1<? super SkuCartResult, Unit> function1) {
        this.cartListener = function1;
    }

    public final void setFinishPlaybackPageListener(Function1<? super String, Unit> function1) {
        this.finishPlaybackPageListener = function1;
    }

    public final void setLiveSkuService(ISkuLiveService iSkuLiveService) {
        this.skuLiveService = iSkuLiveService;
    }

    public final void setPromotionListEntranceInfo(Function0<String> function0) {
        this.promotionListEntranceInfo = function0;
    }

    public final void setRefreshDetailInfoCallback(Function1<? super SkuProductDetailInfo, Unit> function1) {
        this.refreshDetailInfoCallback = function1;
    }

    public final void setSkuCheckResultCallback(Function1<? super SkuCheckResult, Unit> function1) {
        this.skuCheckResultCallback = function1;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecommendInfoUpdate(C349430DgA event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().ol1();
    }

    @Override // com.bytedance.android.ec.common.api.ISkuPanelService
    public void updateCampaign(UpdatedSkuPanelInfo updatedSkuPanelInfo) {
        Intrinsics.checkNotNullParameter(updatedSkuPanelInfo, "updatedSkuPanelInfo");
        getViewModel().El1(updatedSkuPanelInfo);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Deu
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Integer heightPercent;
                    Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    AppCompatDialog appCompatDialog = (AppCompatDialog) dialogInterface;
                    View viewFindViewById = appCompatDialog.findViewById(R.id.ehu);
                    if (viewFindViewById != null) {
                        SharedUtils.Companion companion = SharedUtils.Companion;
                        SkuParams skuParams = this.a.getViewModel().b;
                        if (skuParams != null) {
                            heightPercent = skuParams.getHeightPercent();
                        } else {
                            heightPercent = null;
                        }
                        int heightByPercent = companion.getHeightByPercent(heightPercent, (int) (C292820BSz.LIZ(this.a.getActivity()) * 0.73f));
                        viewFindViewById.getLayoutParams().height = heightByPercent;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, viewFindViewById.getLayoutParams());
                        SkuPanelFragment skuPanelFragment = this.a;
                        final BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        bottomSheetBehaviorFrom.setPeekHeight(heightByPercent);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setHideable(false);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0B9z
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i == 1) {
                                    bottomSheetBehaviorFrom.setState(3);
                                }
                            }
                        });
                        skuPanelFragment.behavior = bottomSheetBehaviorFrom;
                    }
                    View viewFindViewById2 = appCompatDialog.findViewById(R.id.v9__res_0x7f0a9185);
                    if (viewFindViewById2 != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById2, new ATListenerS617S0100000_7(this.a, 0));
                    }
                }
            });
        }
        this.uiManager.bind(SkuPanelGroupModule.class, null);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FixedDialog(context, getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        EventBusWrapper.register(this);
        ECLiveHybridUtil.registerJsEventSubscriber("closeHalfSku", this.closeHalfSkuSubscriber);
        ECLiveHybridUtil.registerJsEventSubscriber("updateSelectedShop", ProductPoiInfoHelper.INSTANCE.getJsEventSubscriber());
        ECLiveHybridUtil.registerJsEventSubscriber("CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE", C349300Dfx.LIZ);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        postDurationEvent();
        getViewModel().g1.setValue(new Action<>(Boolean.TRUE));
        Function1<? super SkuShowAndDismissState, Unit> function1 = this.behaviorCallBack;
        if (function1 != null) {
            function1.invoke(new SkuShowAndDismissState(false, getViewModel().p1, new SkuPageState()));
        }
        sendDismissEvent();
        getViewModel().cl1(false);
        super.onDismiss(dialog);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshSelectedPoiInfo(RefreshSelectedPoiInfoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ProductSelectPoiInfo poiInfo = event.getPoiInfo();
        if (poiInfo != null && !poiInfo.equals(getViewModel().u1.getValue())) {
            getViewModel().u1.setValue(event.getPoiInfo());
        }
    }

    private final void changeClearScreenUpon(int i) {
        ILiveCommerceService iLiveCommerceService;
        SkuParams skuParams = getViewModel().b;
        if (skuParams.getSceneType() == 201 && Intrinsics.areEqual(skuParams.getMethod(), "live_card_buy") && 1 != 0 && (iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class)) != null) {
            Boolean boolValueOf = Boolean.valueOf(iLiveCommerceService.shouldUseClearScreenAbilityFromCard());
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                ECLiveClearScreen.INSTANCE.clearScreen(i, "clear_screen_upon_card");
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        IECBuyNowService buyNowService;
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b5267", string);
        SkuViewModel viewModel = getViewModel();
        viewModel.getClass();
        viewModel.O4 = new WeakReference<>(this);
        setStyle(0, R.style.__res_0x7f120b08);
        initArguments();
        ECLiveHybridUtil.registerJsEventSubscriber("updateSelectedShop", ProductPoiInfoHelper.INSTANCE.getJsEventSubscriber());
        ECLiveHybridUtil.registerJsEventSubscriber("CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE", C349300Dfx.LIZ);
        changeClearScreenUpon(1);
        IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
        if (iPreConnectAbilityLIZ != null) {
            PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415730GBs.LIZ, null);
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
            buyNowService.clearCurrentChainMonitor();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        scrollIfNeeded();
        initScribe();
        IEcTurnaroundService iECTurnaroundService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECTurnaroundService();
        if (iECTurnaroundService != null) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            iECTurnaroundService.tryAddBackThirdPartyAppBtn(window);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.enterTime = System.currentTimeMillis();
        try {
            Function1<? super SkuShowAndDismissState, Unit> function1 = this.behaviorCallBack;
            if (function1 != null) {
                function1.invoke(new SkuShowAndDismissState(true, null, new SkuPageState()));
            }
            sendShowEvent();
            List<Fragment> fragments = manager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull((List) fragments);
            if ((!(fragment instanceof SkuPanelFragment) || !((SkuPanelFragment) fragment).isVisible()) && (currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity()) != null && !currentActivity.isFinishing()) {
                super.showNow(manager, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.sku10", "snow", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d34a8, viewGroup, false);
        } else {
            viewInflate = null;
        }
        this.rootView = viewInflate;
        QUIManager qUIManager = this.uiManager;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        SkuPanelGroupModule skuPanelGroupModule = new SkuPanelGroupModule((ViewGroup) viewInflate, getViewModel().b);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(skuPanelGroupModule, contextRequireContext, this);
        return this.uiManager.rootView();
    }
}
