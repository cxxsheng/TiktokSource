package com.bytedance.android.ec.common.impl.sku;

import X.C0DU9;
import X.C334640CxP;
import X.C348160De7;
import X.C348180De9;
import X.C348930DfM;
import X.C349060DfZ;
import X.C349130Dfg;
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
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import com.bytedance.android.ec.common.impl.sku.SkuPanelOptimizeFragment;
import com.bytedance.android.ec.common.impl.sku.module.SkuPanelGroupOptimizeModule;
import com.bytedance.android.ec.common.impl.view.FixedDialog;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.OpenDebugPanelSource;
import com.bytedance.android.ec.model.event.RefreshSelectedPoiInfoEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnCreateEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnDestroyEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnPauseEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnResumeEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnStartEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnStopEvent;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuParamsKt;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.model.sku.UpdatedSkuPanelInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class SkuPanelOptimizeFragment extends BottomSheetDialogFragment implements QViewModelOwner, ISkuPanelService, SceneInterface {
    public static final C348180De9 Companion = new C348180De9();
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
    public final Lazy viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SkuViewModel.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 9), 10), new ALambdaS838S0100000_7(this, 11));
    public final QUIManager uiManager = new QUIManager();
    public C348930DfM closeHalfSkuSubscriber = new IECJsEventSubscriber() { // from class: X.0DfM
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            View view = this.LIZ.getView();
            if (view != null) {
                final SkuPanelOptimizeFragment skuPanelOptimizeFragment = this.LIZ;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0DfO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        skuPanelOptimizeFragment.getViewModel().v4.updateCloseType(2);
                        skuPanelOptimizeFragment.dismissAllowingStateLoss();
                    }
                });
            }
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/ec/common/impl/sku/SkuPanelOptimizeFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SkuPanelOptimizeFragment";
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
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        EventBusWrapper.post(new SkuPanelOnPauseEvent());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        EventBusWrapper.post(new SkuPanelOnResumeEvent());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        EventBusWrapper.post(new SkuPanelOnStartEvent());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        EventBusWrapper.post(new SkuPanelOnStopEvent());
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(SkuPanelOptimizeFragment.class, "a1.b5267", true);
    }

    private final void scrollIfNeeded() {
        final NestedScrollView nestedScrollView;
        View view = this.rootView;
        if (view != null) {
            nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk_);
        } else {
            nestedScrollView = null;
        }
        if (this.shouldScrollToDouInstallment && nestedScrollView != null) {
            TimonTransmit.android_view_View_postDelayed(nestedScrollView, new Runnable() { // from class: X.0Dfj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NestedScrollView nestedScrollView2 = nestedScrollView;
                    nestedScrollView2.scrollTo(0, nestedScrollView2.getBottom());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.sku5", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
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

    private final void initScribe() {
        getViewModel().K.observe(this, new AObjectS147S0100000_7(this, 5));
        getViewModel().L.observe(this, new AObjectS147S0100000_7(this, 6));
        getViewModel().i.observe(this, new AObjectS147S0100000_7(this, 7));
        getViewModel().J4.observe(this, new AObjectS147S0100000_7(this, 8));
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

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        super.onDestroy();
        C348160De7 c348160De7Remove = C348160De7.LJFF.remove(getViewModel().b.getMonitorId());
        if (c348160De7Remove != null) {
            c348160De7Remove.LJ.getClass();
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LJIILJJIL().LJIIIZ.invoke();
        }
        this.uiManager.unbind(SkuPanelGroupOptimizeModule.class);
        changeClearScreenUpon(4);
        EventBusWrapper.post(new SkuPanelOnDestroyEvent());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
        ECLiveHybridUtil.unregisterJsEventSubscriber("closeHalfSku", this.closeHalfSkuSubscriber);
        ProductPoiInfoHelper productPoiInfoHelper = ProductPoiInfoHelper.INSTANCE;
        ECLiveHybridUtil.unregisterJsEventSubscriber("updateSelectedShop", productPoiInfoHelper.getJsEventSubscriber());
        ECLiveHybridUtil.unregisterJsEventSubscriber("CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE", C349300Dfx.LIZ);
        C349130Dfg.LIZ = null;
        C349060DfZ c349060DfZ = C349130Dfg.LIZIZ;
        ECLiveHybridUtil.unregisterJsEventSubscriber("prescribeIMPageClose", c349060DfZ);
        ECLiveHybridUtil.unregisterJsEventSubscriber("reloadSKUPanel", c349060DfZ);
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
            skuParams.setResumeTime(System.currentTimeMillis());
            getViewModel().tl1(skuParams, this.skuLiveService, BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this)), this.promotionListEntranceInfo, this.adLogCallBack, this.finishPlaybackPageListener, this.refreshDetailInfoCallback, this.cartListener, this.skuCheckResultCallback);
            getViewModel().ol1();
            this.shouldScrollToDouInstallment = skuParams.getScrollToDouInstallment();
        }
    }

    private final void postDurationEvent() {
        SkuViewModel.hl1(getViewModel(), "product_params_duration", new Pair[]{TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - getViewModel().b.getResumeTime())), TuplesKt.to("close_method", getViewModel().v1)}, null, null, null, 28);
        SkuViewModel.hl1(getViewModel(), "product_params_duration_new", new Pair[]{TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - getViewModel().b.getResumeTime())), TuplesKt.to("close_method", getViewModel().v1)}, null, null, null, 28);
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FixedDialog(context, getTheme());
    }

    public final void scrollToUncheckSpec(int i) {
        NestedScrollView nestedScrollView;
        View view = this.rootView;
        if (view != null && (nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk_)) != null) {
            nestedScrollView.smoothScrollTo(0, i);
        }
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

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        AppCompatDialog appCompatDialog;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Dep
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Integer heightPercent;
                    Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    AppCompatDialog appCompatDialog2 = (AppCompatDialog) dialogInterface;
                    View viewFindViewById = appCompatDialog2.findViewById(R.id.ehu);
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
                        if (ECExperiments.LJJIJLIJ() != 1 && ECExperiments.LJJIJLIJ() != 2) {
                            SkuPanelOptimizeFragment skuPanelOptimizeFragment = this.a;
                            final BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                            bottomSheetBehaviorFrom.setPeekHeight(heightByPercent);
                            bottomSheetBehaviorFrom.setSkipCollapsed(true);
                            bottomSheetBehaviorFrom.setHideable(false);
                            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0BA0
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
                            skuPanelOptimizeFragment.behavior = bottomSheetBehaviorFrom;
                        } else {
                            SkuPanelOptimizeFragment skuPanelOptimizeFragment2 = this.a;
                            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom2 = BottomSheetBehavior.from(viewFindViewById);
                            bottomSheetBehaviorFrom2.setPeekHeight(heightByPercent);
                            skuPanelOptimizeFragment2.behavior = bottomSheetBehaviorFrom2;
                        }
                        viewFindViewById.setBackgroundColor(0);
                    }
                    View viewFindViewById2 = appCompatDialog2.findViewById(R.id.v9__res_0x7f0a9185);
                    if (viewFindViewById2 != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById2, new ATListenerS617S0100000_7(this.a, 1));
                    }
                    String maskBackgroundColor = this.a.getViewModel().b.getMaskBackgroundColor();
                    if (C337620D5h.LIZJ(maskBackgroundColor)) {
                        try {
                            ViewGroup viewGroup3 = (ViewGroup) appCompatDialog2.findViewById(R.id.container);
                            if (viewGroup3 != null) {
                                viewGroup3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(maskBackgroundColor));
                            }
                            Window window = ((BottomSheetDialog) dialogInterface).getWindow();
                            if (window != null) {
                                window.setDimAmount(0.0f);
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.SkuPanelOptimizeFragment$onActivityCreated$1", "os", "java/lang/Exception", ProfileManager.VERSION);
                            Window window2 = appCompatDialog2.getWindow();
                            if (window2 != null) {
                                window2.setDimAmount(SkuParamsKt.adjustValid(this.a.getViewModel().b.getMaskAlpha()));
                                return;
                            }
                            return;
                        }
                    }
                    Window window3 = appCompatDialog2.getWindow();
                    if (window3 != null) {
                        window3.setDimAmount(SkuParamsKt.adjustValid(this.a.getViewModel().b.getMaskAlpha()));
                    }
                }
            });
        }
        Dialog dialog2 = getDialog();
        if ((dialog2 instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog2) != null && (viewGroup = (ViewGroup) appCompatDialog.findViewById(R.id.ehu)) != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewParent parent = viewGroup.getParent();
            if ((parent instanceof CoordinatorLayout) && (viewGroup2 = (ViewGroup) parent) != null) {
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
            }
        }
        this.uiManager.bind(SkuPanelGroupOptimizeModule.class, null);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        postDurationEvent();
        getViewModel().g1.setValue(new Action<>(Boolean.TRUE));
        SkuRestoreState skuRestoreState = getViewModel().p1;
        if (skuRestoreState != null) {
            skuRestoreState.setLastBehavior(getViewModel().v1);
        }
        Function1<? super SkuShowAndDismissState, Unit> function1 = this.behaviorCallBack;
        if (function1 != null) {
            function1.invoke(new SkuShowAndDismissState(false, getViewModel().p1, getViewModel().v4));
        }
        sendDismissEvent();
        getViewModel().cl1(false);
        super.onDismiss(dialog);
        FragmentActivity activity = getActivity();
        if (activity != null && (activity instanceof SkuPanelActivity)) {
            ((SkuPanelActivity) activity).finish();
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
        setStyle(0, R.style.__res_0x7f120b09);
        initArguments();
        ECLiveHybridUtil.registerJsEventSubscriber("updateSelectedShop", ProductPoiInfoHelper.INSTANCE.getJsEventSubscriber());
        ECLiveHybridUtil.registerJsEventSubscriber("CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE", C349300Dfx.LIZ);
        C349130Dfg.LIZ = new ALambdaS891S0100000_7(this, 7);
        C349060DfZ c349060DfZ = C349130Dfg.LIZIZ;
        ECLiveHybridUtil.registerJsEventSubscriber("prescribeIMPageClose", c349060DfZ);
        ECLiveHybridUtil.registerJsEventSubscriber("reloadSKUPanel", c349060DfZ);
        changeClearScreenUpon(1);
        IECWeakNetService iECWeakNetServiceLIZ = C334640CxP.LIZ();
        if (iECWeakNetServiceLIZ != null) {
            iECWeakNetServiceLIZ.tryOpenECWeakNetOpt();
        }
        IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
        if (iPreConnectAbilityLIZ != null) {
            PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415730GBs.LIZ, null);
        }
        EventBusWrapper.post(new SkuPanelOnCreateEvent());
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
            buyNowService.clearCurrentChainMonitor();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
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
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fp9);
            Intrinsics.checkNotNull(textView);
            C0DU9.LJII(textView, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.0D5Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, C0D5Q.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(C0D5Q c0d5q, View view2) {
                    String simpleName;
                    IDebugShoppingService iDebugShoppingServiceDebugShopping;
                    c0d5q.getClass();
                    IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                    if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                        iDebugShoppingServiceDebugShopping.openDebugPanel(OpenDebugPanelSource.SKU);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c0d5q.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.SkuPanelOptimizeFragment$onViewCreated$1$1", "com_bytedance_android_ec_common_impl_sku_SkuPanelOptimizeFragment$onViewCreated$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            String tag = getViewModel().b.getProcessMonitorRdTag();
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (Intrinsics.areEqual(tag, "SkuSchemaHandler-startFromSchema")) {
                str = "线上sku\nschema重构";
            } else {
                str = "线上sku\n非schema重构";
            }
            textView.setText(str);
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
            if ((!(fragment instanceof SkuPanelOptimizeFragment) || !((SkuPanelOptimizeFragment) fragment).isVisible()) && (currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity()) != null && !currentActivity.isFinishing()) {
                super.showNow(manager, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.sku5", "snow", "java/lang/Exception", ProfileManager.VERSION);
            try {
                ECExceptionMonitor.ensureNotReachHere(e);
                ECEventService eCEventService = ECEventService.INSTANCE;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                jSONObject.put("EVENT_PAGE_TECHNOLOGY", "Native_Android");
                jSONObject.put(PushMessageHelper.ERROR_TYPE, "CRASH");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error_msg", e.getMessage());
                jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                eCEventService.logV3("sku_error_monitor", jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.sk.sku5", "snow", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d34a9, viewGroup, false);
        } else {
            viewInflate = null;
        }
        this.rootView = viewInflate;
        QUIManager qUIManager = this.uiManager;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        SkuPanelGroupOptimizeModule skuPanelGroupOptimizeModule = new SkuPanelGroupOptimizeModule((ViewGroup) viewInflate, getViewModel().b);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(skuPanelGroupOptimizeModule, contextRequireContext, this);
        return this.uiManager.rootView();
    }
}
