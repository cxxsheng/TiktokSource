package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.IECPendantStateListener;
import com.bytedance.android.ec.common.api.IECPendantStateService;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.debug.ECDebugContextRegistry;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.view.ECMultiDispatchFrameLayout;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.StoreSizeConfig;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.bytedance.android.shopping.store.home.module.ECShopRootModule;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager;
import com.bytedance.android.shopping.store.home.preload.resource.ECStoreResourcePreloadManager;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.lifecycle.ShopEventListenCenter;
import com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoInfoVO;
import com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoVO;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0NYC, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NYC extends ECStoreTabKitFragmentBase {
    public static final /* synthetic */ int r = 0;

    @Override // com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/home/ECStoreTabKitFragment";
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECStoreTabKitFragment";
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(C0NYC.class, "a1.b6269", true);
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.k.unbind(ECShopRootModule.class);
    }

    @Override // X.AbstractC603220NeX, X.InterfaceC603750NfO
    public final Integer xE() {
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJJI()) {
            return null;
        }
        return Integer.valueOf(R.id.g_a_res_0x7f0a3327);
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        IECPendantStateService iECPendantStateService;
        IECPendantStateListener pendantStateListener;
        super.onPause();
        Context context = getContext();
        if (context != null && (iECPendantStateService = (IECPendantStateService) ECSdk.INSTANCE.getService(IECPendantStateService.class)) != null && (pendantStateListener = iECPendantStateService.getPendantStateListener("XiguaPendant")) != null) {
            String userId = zV().f.getStoreAccountParam().getUserId();
            if (userId == null) {
                userId = "";
            }
            pendantStateListener.onHide(userId, context, "shop");
        }
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onDestroy() {
        WeakReference<Function1<String, Unit>> weakReference;
        Function1<String, Unit> function1;
        IECPendantStateService iECPendantStateService;
        IECPendantStateListener pendantStateListener;
        super.onDestroy();
        Lazy<ECStoreDataFutureManager> lazy = ECStoreDataFutureManager.LJIIIIZZ;
        C599530NWq.LIZ().LIZJ();
        ECDebugContextRegistry.INSTANCE.unregister(this);
        Context context = getContext();
        if (context != null && (iECPendantStateService = (IECPendantStateService) ECSdk.INSTANCE.getService(IECPendantStateService.class)) != null && (pendantStateListener = iECPendantStateService.getPendantStateListener("XiguaPendant")) != null) {
            String userId = zV().f.getStoreAccountParam().getUserId();
            if (userId == null) {
                userId = "";
            }
            pendantStateListener.onDestroy(userId, context, "shop");
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (!this.l && !zV().i) {
            fragmentActivityRequireActivity.overridePendingTransition(0, R.anim.__res_0x7f01012b);
        }
        if (fragmentActivityRequireActivity.isTaskRoot() && !zV().f.isCroppedStyle()) {
            ECRouterService.INSTANCE.openMainPage(fragmentActivityRequireActivity);
        }
        C0NYJ.LIZ.remove(Integer.valueOf(fragmentActivityRequireActivity.hashCode()));
        C0NYJ.LIZIZ.remove(Integer.valueOf(fragmentActivityRequireActivity.hashCode()));
        if (zV().f.getNeedShowMallBackView() && (weakReference = ECStoreTabKitFragmentBase.q) != null && (function1 = weakReference.get()) != null) {
            function1.invoke("topTabMall");
        }
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        ECStoreParam eCStoreParam;
        String string;
        String queryParameter;
        String strLJ;
        JSONObject jSONObjectLIZLLL;
        JSONObject json;
        JSONObject jSONObjectLIZLLL2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("store_param");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof ECStoreParam) || (eCStoreParam = (ECStoreParam) serializable) == null || !vV()) {
            return;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("schema");
        } else {
            string = null;
        }
        this.j = Uri.parse(string);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Uri uri = this.j;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("source_btm_token");
        } else {
            queryParameter = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(fragmentActivityRequireActivity, "a1.b6269", queryParameter);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        boolean z = false;
        btmSDK.setBcmPageParams(PageFinder.via((Fragment) this), BcmParams.Companion.fromMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_location", eCStoreParam.getEntranceLocation()))), false);
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            Context context = getContext();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                jSONObjectLIZLLL2 = C0NYP.LIZLLL(activity);
            } else {
                jSONObjectLIZLLL2 = null;
            }
            c599500NWnLIZ.LJJIJIL(context, eCStoreParam, jSONObjectLIZLLL2, PageType.DEFAULT);
        }
        IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
        if (iPreConnectAbilityLIZ != null) {
            PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415750GBu.LIZ, null);
        }
        wV();
        C0NXE c0nxeRl1 = zV().rl1();
        if (c0nxeRl1 != null) {
            final Context context2 = getContext();
            C0NXB c0nxb = new C0NXB(context2) { // from class: X.0NYE
                public final Context LIZ;

                {
                    this.LIZ = context2;
                }

                @Override // X.C0NXB
                public final C0NYW LIZ(ECStoreParam ecStoreParam, C0NXQ headerInfo) {
                    StoreV3LiveRoomVO storeV3LiveRoomVO;
                    boolean z2;
                    boolean z3;
                    int screen_height;
                    int i;
                    ShopHeaderVideoVO shopHeaderVideoVO;
                    List<ShopHeaderVideoInfoVO> feedData;
                    int screen_height2;
                    int navigationBarBgHeight;
                    Intrinsics.checkNotNullParameter(ecStoreParam, "ecStoreParam");
                    Intrinsics.checkNotNullParameter(headerInfo, "headerInfo");
                    boolean z4 = true;
                    if (ecStoreParam.isCroppedStyle()) {
                        screen_height = SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT();
                        i = 4;
                        z2 = true;
                    } else {
                        C0NX9 c0nx9 = headerInfo.LJI;
                        if (c0nx9 != null) {
                            storeV3LiveRoomVO = c0nx9.LIZ;
                        } else {
                            storeV3LiveRoomVO = null;
                        }
                        z2 = false;
                        if (storeV3LiveRoomVO != null && LiveUtil.INSTANCE.isLivePluginInstalled()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 && !headerInfo.LIZIZ()) {
                            screen_height2 = ((SharedUtils.Companion.getSCREEN_HEIGHT() - C0NXI.LIZ(R.dimen.__res_0x7f070551, this.LIZ)) - C0NXI.LIZ(R.dimen.__res_0x7f07053a, this.LIZ)) + C0NXI.LIZ(R.dimen.__res_0x7f07053b, this.LIZ);
                            navigationBarBgHeight = ScreenUtils.getNavigationBarBgHeight(ECUIExtensionsKt.findFragmentActivity(this.LIZ));
                        } else {
                            C0NX9 c0nx92 = headerInfo.LJI;
                            if (c0nx92 != null && (shopHeaderVideoVO = c0nx92.LIZIZ) != null && (feedData = shopHeaderVideoVO.getFeedData()) != null && (!feedData.isEmpty()) && !headerInfo.LIZIZ()) {
                                screen_height2 = (SharedUtils.Companion.getSCREEN_HEIGHT() - C0NXI.LIZ(R.dimen.__res_0x7f07053f, this.LIZ)) - C0NXI.LIZ(R.dimen.__res_0x7f07053a, this.LIZ);
                                navigationBarBgHeight = ScreenUtils.getNavigationBarBgHeight(ECUIExtensionsKt.findFragmentActivity(this.LIZ));
                            } else {
                                screen_height = SharedUtils.Companion.getSCREEN_HEIGHT() - ScreenUtils.getStatusBarHeight();
                                i = 3;
                                z2 = true;
                                z4 = false;
                            }
                        }
                        screen_height = screen_height2 - navigationBarBgHeight;
                        i = 3;
                    }
                    return new C0NYW(z4, screen_height, i, z2);
                }
            };
            C0NXM c0nxm = new C0NXM(getContext());
            ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("shop_frame"), "initTransformer", null, 2, null);
            c0nxeRl1.LJ = eCStoreParam;
            c0nxeRl1.LIZ = c0nxb;
            c0nxeRl1.LIZIZ = c0nxm;
        }
        BcmRawChain bcmChainByFinder = btmSDK.getBcmChainByFinder(PageFinder.via(getView()), 20, false);
        ECStoreViewModel eCStoreViewModelZV = zV();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Uri uri2 = this.j;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            strLJ = C0NYP.LJ(activity2);
        } else {
            strLJ = null;
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            jSONObjectLIZLLL = C0NYP.LIZLLL(activity3);
        } else {
            jSONObjectLIZLLL = null;
        }
        if (bcmChainByFinder != null && (json = bcmChainByFinder.toJSON()) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        }
        eCStoreViewModelZV.zl1(contextRequireContext, eCStoreParam, uri2, strLJ, jSONObjectLIZLLL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        zV().f.setBtmPageId(btmSDK.getPageId(PageFinder.via((Fragment) this)));
        Uri uri3 = this.j;
        if (uri3 != null && uri3.getBooleanQueryParameter("disable_enter_anim", false)) {
            z = true;
        }
        this.l = z;
        if (!z && !zV().i) {
            requireActivity().overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        }
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View view2;
        ECMultiDispatchFrameLayout eCMultiDispatchFrameLayout;
        C599400NWd c599400NWd;
        Intrinsics.checkNotNullParameter(view, "view");
        C0NYT c0nyt = new C0NYT(view);
        C0NXE c0nxeRl1 = zV().rl1();
        Map<? extends ShopContainerType, ? extends C0NXF<? extends View>> map = MapsKt__MapsKt.toMap(c0nyt.LIZIZ);
        c0nxeRl1.getClass();
        Intrinsics.checkNotNullParameter(map, "map");
        c0nxeRl1.LIZLLL.putAll(map);
        ECLogService eCLogService = ECLogService.INSTANCE;
        ILogger.DefaultImpls.w$default(eCLogService.tag("shop_frame"), "initContainer", null, 2, null);
        if (c0nxeRl1.LJI != null && c0nxeRl1.LJII != null) {
            ILogger.DefaultImpls.w$default(eCLogService.tag("shop_frame"), "updateContainer with hold data", null, 2, null);
            C0NXQ c0nxq = c0nxeRl1.LJI;
            Intrinsics.checkNotNull(c0nxq);
            StoreSizeConfig storeSizeConfig = c0nxeRl1.LJII;
            Intrinsics.checkNotNull(storeSizeConfig);
            c0nxeRl1.LIZ(c0nxq, storeSizeConfig);
        }
        this.k.bind(ECShopRootModule.class, null);
        this.e.bind(null, view, null);
        if (zV().f.getNeedShowMallBackView()) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0NYH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function2<String, WindowManager, Unit> function2;
                    WeakReference<Function2<String, WindowManager, Unit>> weakReference = ECStoreTabKitFragmentBase.p;
                    if (weakReference != null && (function2 = weakReference.get()) != null) {
                        function2.invoke("topTabMall", null);
                    }
                }
            });
        }
        ShopEventListenCenter.LIZ.onShow(null);
        zV().gl1(getContext());
        ECShopABSettings.LIZ.getClass();
        if ((ECShopABSettings.LJIIL() == 2 || ECShopABSettings.LJIIL() == 100) && (view2 = getView()) != null && (eCMultiDispatchFrameLayout = (ECMultiDispatchFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.g_w_res_0x7f0a32c5)) != null) {
            eCMultiDispatchFrameLayout.d.add(new C599900NYb(this));
        }
        ECStorePerfMonitor eCStorePerfMonitorLIZ = C599520NWp.LIZ(Long.valueOf(zV().f.getLifecycleMonitorId()));
        if (eCStorePerfMonitorLIZ != null && (c599400NWd = eCStorePerfMonitorLIZ.LJIIJ) != null) {
            c599400NWd.LIZJ(4, null);
        }
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJJI()) {
            i = R.layout.__res_0x7f0d0ebe;
        } else {
            i = R.layout.__res_0x7f0d0ebd;
        }
        QUIManager qUIManager = this.k;
        FrameLayout frameLayout = new FrameLayout(requireContext());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DialogFragment dialogFragment = null;
        Context contextPluginContext = PluginResourcesKt.pluginContext(contextRequireContext, true);
        View viewLIZ = ECStoreResourcePreloadManager.LIZJ.getValue().LIZ(i, contextPluginContext);
        if (viewLIZ == null) {
            viewLIZ = ShoppingAsyncInflater.Companion.get(new ContextThemeWrapper(PluginResourcesKt.pluginContext(contextPluginContext, true), R.style.__res_0x7f12046b)).getView(i, viewGroup, false);
        }
        C048J.LIZ(frameLayout, viewLIZ);
        ECShopRootModule eCShopRootModule = new ECShopRootModule(frameLayout, this, zV().i);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        C0NO8.LIZ(qUIManager, eCShopRootModule, contextRequireContext2, this);
        zV().f7288m.LIZIZ(this, new AObjectS152S0100000_14(this, 35), false);
        Lifecycle lifecycle = getLifecycle();
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof DialogFragment) {
            dialogFragment = (DialogFragment) parentFragment;
        }
        View viewRootView = this.k.rootView();
        Intrinsics.checkNotNull(viewRootView, "null cannot be cast to non-null type android.widget.FrameLayout");
        lifecycle.addObserver(new C0D59(dialogFragment, (FrameLayout) viewRootView, zV()));
        return this.k.rootView();
    }
}
