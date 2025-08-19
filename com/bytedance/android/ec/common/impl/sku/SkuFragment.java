package com.bytedance.android.ec.common.impl.sku;

import X.C338520D8t;
import X.C347080DcN;
import X.C348190DeA;
import X.C348910DfK;
import X.C349300Dfx;
import X.C349430DgA;
import Y.AObjectS147S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.TokenModel;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.common.impl.sku.SkuFragment;
import com.bytedance.android.ec.common.impl.sku.module.SkuPanelGroupModule;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.event.RefreshSelectedPoiInfoEvent;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.model.sku.UpdatedSkuPanelInfo;
import com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class SkuFragment extends PrerenderDialogFragment implements QViewModelOwner, ISkuPanelService {
    public static final Companion Companion = new Companion();
    public static final Map<String, SkuFragment> skuFragments = new LinkedHashMap();
    public Function2<? super SkuParams, ? super Long, Unit> adLogCallBack;
    public Function1<? super SkuShowAndDismissState, Unit> behaviorCallBack;
    public Function1<? super SkuCartResult, Unit> cartListener;
    public Context ctx;
    public long enterTime;
    public Function1<? super String, Unit> finishPlaybackPageListener;
    public boolean hasExecutedIniArgument;
    public boolean hasPostEvent;
    public Function0<String> promotionListEntranceInfo;
    public Function1<? super SkuProductDetailInfo, Unit> refreshDetailInfoCallback;
    public Function1<? super SkuCheckResult, Unit> skuCheckResultCallback;
    public ISkuLiveService skuLiveService;
    public final Lazy viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SkuViewModel.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 3), 4), new ALambdaS838S0100000_7(this, 5));
    public final QUIManager uiManager = new QUIManager();
    public C348910DfK closeHalfSkuSubscriber = new IECJsEventSubscriber() { // from class: X.0DfK
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            View view = this.LIZ.getView();
            if (view != null) {
                final SkuFragment skuFragment = this.LIZ;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Dfh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        skuFragment.dismissAllowingStateLoss();
                    }
                });
            }
        }
    };

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/ec/common/impl/sku/SkuFragment";
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SkuFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    private final SkuViewModel getViewModel() {
        return (SkuViewModel) this.viewModel$delegate.getValue();
    }

    @Override // com.bytedance.android.ec.common.api.ISkuPanelService
    public String getProductId() {
        String productId = getViewModel().b.getProductId();
        if (productId == null) {
            return "";
        }
        return productId;
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.android.ec.opt.prerender.PrerenderDialog.HideListener
    public void onHideFinished() {
        super.onHideFinished();
        hideOrDismiss(false);
        this.hasExecutedIniArgument = false;
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.android.ec.opt.prerender.PrerenderDialog.HideListener
    public void onHideStarted() {
        getViewModel().N.setValue(Boolean.TRUE);
        super.onHideStarted();
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.android.ec.opt.prerender.PrerenderDialog.ShadowViewClickListener
    public void onShadowViewClick() {
        super.onShadowViewClick();
        SkuViewModel viewModel = getViewModel();
        viewModel.getClass();
        viewModel.v1 = "slide";
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.android.ec.opt.prerender.PrerenderDialog.ShowListener
    public void onShowFinished() {
        super.onShowFinished();
        ECLiveHybridUtil.registerJsEventSubscriber("CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE", C349300Dfx.LIZ);
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(SkuFragment.class, "a1.b5267", true);
    }

    private final void initScribe() {
        getViewModel().K.observe(this, new AObjectS147S0100000_7(this, 1));
        getViewModel().L.observe(this, new AObjectS147S0100000_7(this, 2));
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.sku15", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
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

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() throws JSONException {
        super.onDestroyView();
        skuFragments.remove(getViewModel().b.getSkuPrerenderId());
        this.uiManager.unbind(SkuPanelGroupModule.class);
        hideOrDismiss(true);
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
        ECLiveHybridUtil.unregisterJsEventSubscriber("closeHalfSku", this.closeHalfSkuSubscriber);
        ECLiveHybridUtil.unregisterJsEventSubscriber("updateSelectedShop", ProductPoiInfoHelper.INSTANCE.getJsEventSubscriber());
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.android.ec.opt.prerender.PrerenderDialog.ShowListener
    public void onShowStarted() {
        super.onShowStarted();
        if (!this.hasExecutedIniArgument) {
            initArguments();
        }
        this.enterTime = System.currentTimeMillis();
        this.hasPostEvent = false;
        Function1<? super SkuShowAndDismissState, Unit> function1 = this.behaviorCallBack;
        if (function1 != null) {
            function1.invoke(new SkuShowAndDismissState(true, null, new SkuPageState()));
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
        }
    }

    private final void postDurationEvent() {
        if (!this.hasPostEvent) {
            this.hasPostEvent = true;
            SkuViewModel.hl1(getViewModel(), "product_params_duration", new Pair[]{TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - getViewModel().b.getResumeTime())), TuplesKt.to("close_method", getViewModel().v1)}, null, null, null, 28);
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

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        EventBusWrapper.register(this);
        ECLiveHybridUtil.registerJsEventSubscriber("closeHalfSku", this.closeHalfSkuSubscriber);
        ECLiveHybridUtil.registerJsEventSubscriber("updateSelectedShop", ProductPoiInfoHelper.INSTANCE.getJsEventSubscriber());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshSelectedPoiInfo(RefreshSelectedPoiInfoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ProductSelectPoiInfo poiInfo = event.getPoiInfo();
        if (poiInfo != null && !poiInfo.equals(getViewModel().u1.getValue())) {
            getViewModel().u1.setValue(event.getPoiInfo());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Bundle arguments = getArguments();
        Integer heightPercent = null;
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b5267", string);
        SkuViewModel viewModel = getViewModel();
        viewModel.getClass();
        viewModel.O4 = new WeakReference<>(this);
        if (!this.hasExecutedIniArgument) {
            this.hasExecutedIniArgument = true;
            initArguments();
        }
        hideOnClickShadow(true);
        hideOnKeyBack(true);
        SharedUtils.Companion companion = SharedUtils.Companion;
        SkuParams skuParams = getViewModel().b;
        if (skuParams != null) {
            heightPercent = skuParams.getHeightPercent();
        }
        setContentHeight(companion.getHeightByPercent(heightPercent, companion.getPREFERRED_DIALOG_HEIGHT()));
        setWindowAnimation(R.style.__res_0x7f1205a5, 300L);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void hideOrDismiss(boolean r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L87
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r2 = r5.getViewModel()
            java.util.List<java.lang.Integer> r0 = r2.f5290O
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<java.lang.String> r0 = r2.R
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.lang.String r0 = ""
            r2.Q = r0
            r1 = 0
            r2.S = r1
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.common.impl.sku.model.SkuTermInfoItem> r0 = r2.U
            r0.setValue(r1)
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo> r0 = r2.T
            r0.setValue(r1)
            java.lang.ref.WeakReference<java.util.Map<java.lang.String, com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo>> r0 = r2.V
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L32
            r0.clear()
        L32:
            r0 = -1
            r2.W = r0
        L35:
            r5.postDurationEvent()
        L38:
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r5.getViewModel()
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.core.data.Action<java.lang.Boolean>> r2 = r0.g1
            com.bytedance.android.ec.core.data.Action r1 = new com.bytedance.android.ec.core.data.Action
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.<init>(r0)
            r2.setValue(r1)
            kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.sku.SkuShowAndDismissState, kotlin.Unit> r4 = r5.behaviorCallBack
            r3 = 0
            if (r4 == 0) goto L60
            com.bytedance.android.ec.model.sku.SkuShowAndDismissState r2 = new com.bytedance.android.ec.model.sku.SkuShowAndDismissState
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r5.getViewModel()
            com.bytedance.android.ec.model.sku.SkuRestoreState r1 = r0.p1
            com.bytedance.android.ec.model.sku.SkuPageState r0 = new com.bytedance.android.ec.model.sku.SkuPageState
            r0.<init>()
            r2.<init>(r3, r1, r0)
            r4.invoke(r2)
        L60:
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r5.getViewModel()
            r0.cl1(r3)
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r1 = r5.getViewModel()
            r0 = 1
            r1.d = r0
            X.0Dfe r1 = X.C349300Dfx.LIZ
            java.lang.String r0 = "CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE"
            com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.unregisterJsEventSubscriber(r0, r1)
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r5.getViewModel()
            com.bytedance.android.ec.model.sku.SkuParams r0 = r0.b
            boolean r0 = r0.isFromAnchorV3()
            if (r0 != 0) goto L86
            com.bytedance.android.ec.core.utils.ProductPoiInfoHelper r0 = com.bytedance.android.ec.core.utils.ProductPoiInfoHelper.INSTANCE
            r0.clearSelectedData()
        L86:
            return
        L87:
            boolean r0 = r5.isShowing()
            if (r0 == 0) goto L38
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.SkuFragment.hideOrDismiss(boolean):void");
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        initScribe();
        super.onViewCreated(view, bundle);
        this.uiManager.bind(SkuPanelGroupModule.class, null);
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
        QUIManager qUIManager = this.uiManager;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        SkuPanelGroupModule skuPanelGroupModule = new SkuPanelGroupModule((ViewGroup) viewInflate, getViewModel().b);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(skuPanelGroupModule, contextRequireContext, this);
        return this.uiManager.rootView();
    }

    public static final class Companion {
        public static ISkuPanelService LIZ(FragmentManager fragmentManager, SkuParams skuParams, ISkuLiveService iSkuLiveService, IBtmModel iBtmModel, Function0 function0, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15) {
            String str;
            Bundle arguments;
            String strTakeIfNotEmpty;
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(skuParams, "skuParams");
            String skuPrerenderId = skuParams.getSkuPrerenderId();
            if (skuPrerenderId.length() > 0) {
                String sourceBtmToken = null;
                if (1 != 0) {
                    IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
                    if (iVisitUnit != null) {
                        iVisitUnit.hookToDirectCall(VisitActions.PDP_OUT_SKU.getKey(), new ALambdaS532S0200000_7(skuParams, (SkuParams) function0, (Function0<String>) 0));
                    }
                    CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                    String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_SKU_PANEL_DURATION, null);
                    commerceMonitorManager.setCategory(strCreateDurationMonitor, "sku_from", skuParams.getMethod());
                    String roomId = skuParams.getRoomId();
                    if (roomId == null) {
                        roomId = "";
                    }
                    commerceMonitorManager.setExtraLog(strCreateDurationMonitor, "room_id", roomId);
                    String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) skuParams.getMethod(), new String[]{"_"}, false, 0, 6, (Object) null));
                    if (str2 != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str2)) != null) {
                        commerceMonitorManager.setCategory(strCreateDurationMonitor, "tag", strTakeIfNotEmpty);
                    }
                    commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.DURATION, null);
                    C338520D8t.LIZ.getClass();
                    C338520D8t.LJFF(null, "ec_perf_duration_sku_panel", "initial");
                    skuParams.setMonitorId(strCreateDurationMonitor);
                    Companion companion = SkuFragment.Companion;
                    int sceneType = skuParams.getSceneType();
                    companion.getClass();
                    if (sceneType == 201) {
                        str = "livesdk_ecom_sku_should_open";
                    } else {
                        str = "ecom_sku_should_open";
                    }
                    C347080DcN c347080DcN = new C347080DcN(str);
                    String skuFrom = skuParams.getMethod();
                    Intrinsics.checkNotNullParameter(skuFrom, "skuFrom");
                    c347080DcN.LIZ("sku_from", skuFrom);
                    String promotionId = skuParams.getPromotionId();
                    Intrinsics.checkNotNullParameter(promotionId, "promotionId");
                    c347080DcN.LIZ("promotion_id", promotionId);
                    String authorId = skuParams.getAuthorId();
                    Intrinsics.checkNotNullParameter(authorId, "authorId");
                    c347080DcN.LIZ("author_id", authorId);
                    c347080DcN.LIZ("room_id", skuParams.getRoomId());
                    c347080DcN.LIZIZ();
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sku_from", skuParams.getMethod()), TuplesKt.to("promotion_id", skuParams.getPromotionId()), TuplesKt.to("author_id", skuParams.getAuthorId()), TuplesKt.to("room_id", skuParams.getRoomId()));
                    mapMutableMapOf.putAll(StringExtensionsKt.toMap(skuParams.asJsonDescription()));
                    C338520D8t.LJ(ECHybridGsonUtilKt.toJSONObject(mapMutableMapOf));
                    Map<String, SkuFragment> map = SkuFragment.skuFragments;
                    SkuFragment skuFragment = map.get(skuPrerenderId);
                    if (skuFragment == null) {
                        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(currentActivity);
                            shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d34ab).addTarget(R.layout.__res_0x7f0d34a5).addTarget(R.layout.__res_0x7f0d34a3).addTarget(R.layout.__res_0x7f0d349e).addTarget(R.layout.__res_0x7f0d34a2).commit();
                            shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d349d).addTarget(R.layout.__res_0x7f0d34b6).addTarget(R.layout.__res_0x7f0d34af).addTarget(R.layout.__res_0x7f0d340f).addTarget(R.layout.__res_0x7f0d345e).commit();
                        }
                        skuFragment = new SkuFragment();
                        skuFragment.setAttachParentId(skuPrerenderId);
                        map.put(skuPrerenderId, skuFragment);
                        skuFragment.commit(fragmentManager, "EC_SKU_FRAGMENT");
                    }
                    if (iBtmModel instanceof BtmModel) {
                        sourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken((BtmModel) iBtmModel);
                    } else if (iBtmModel instanceof TokenModel) {
                        sourceBtmToken = ((TokenModel) iBtmModel).getSourceBtmToken();
                    }
                    if (skuFragment.getArguments() == null) {
                        arguments = new Bundle();
                    } else {
                        arguments = skuFragment.getArguments();
                    }
                    skuFragment.setArguments(arguments);
                    Bundle arguments2 = skuFragment.getArguments();
                    if (arguments2 != null) {
                        arguments2.putSerializable("sku_param", skuParams);
                        arguments2.putString("source_btm_token", sourceBtmToken);
                    }
                    skuFragment.setPromotionListEntranceInfo(function0);
                    skuFragment.setBehaviorCallBack(function12);
                    skuFragment.setAdLogCallBack(function2);
                    skuFragment.setFinishPlaybackPageListener(function1);
                    skuFragment.setLiveSkuService(iSkuLiveService);
                    skuFragment.setRefreshDetailInfoCallback(function13);
                    skuFragment.setCartListener(function14);
                    skuFragment.setSkuCheckResultCallback(function15);
                    skuFragment.show();
                    return skuFragment;
                }
            }
            SkuPanelFragment.Companion.getClass();
            return C348190DeA.LIZ(fragmentManager, skuParams, iSkuLiveService, iBtmModel, function0, function2, function1, function12, function13, function14, function15);
        }
    }
}
