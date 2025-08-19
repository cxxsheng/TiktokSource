package X;

import O.O;
import X.C337620D5h;
import X.C361660Dzt;
import X.C361700Dzx;
import X.InterfaceC361720Dzz;
import Y.AActionS573S0100000_7;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.TokenModel;
import com.bytedance.android.ec.base.router.ECRouterManager;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.buynow.BuyNowPrefetchPitayaJudger;
import com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.SkuUltimateBuyDebugConfig;
import com.bytedance.android.ec.model.BuyNowMonitorContext;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.OrderListGetSchemaResponse;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.order.UltimateBuySingleSkuParams;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuSchemaModel;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.model.sku.UpdatedSkuPanelInfo;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.QueryMethod;
import com.bytedance.android.shopping.abscontainer.arch.platform.slice.PlatformSliceSDK;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.ECAnchorV3Helper;
import com.bytedance.android.shopping.api.ICommerceInteractiveLayout;
import com.bytedance.android.shopping.api.IECBoughtService;
import com.bytedance.android.shopping.api.IECMallService;
import com.bytedance.android.shopping.api.IECVisualSearchService;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.IFullScreenMallService;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3StoreService;
import com.bytedance.android.shopping.api.mall.ECMallHostType;
import com.bytedance.android.shopping.api.mall.IECMallComponent;
import com.bytedance.android.shopping.api.sku.ISkuStandardCallBack;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyOrderExParams;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.buynow.data.remote.BuyNowApi;
import com.bytedance.android.shopping.buynow.opt.BuyNowPrefetcher;
import com.bytedance.android.shopping.buynow.starter.BuyNowStarter;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.ultimate.data.remote.UltimateBuyNowApi;
import com.bytedance.android.shopping.collect.container.CollectYataFragment;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenPoint;
import com.bytedance.android.shopping.collect.monitor.fps.CollectYataFpsMonitor;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import com.bytedance.android.shopping.collect.slice.CollectYataTemplateManager;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.data.api.IECCartService;
import com.bytedance.android.shopping.data.api.IECOrderListService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import com.bytedance.android.shopping.data.api.IECYataService;
import com.bytedance.android.shopping.hybrid.EShoppingBridgeProvider;
import com.bytedance.android.shopping.infeed.routers.InFeedProductRouter;
import com.bytedance.android.shopping.inflow.common.data.repo.MixedProductFeedRepository;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.MixedProductFeedActivity;
import com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootExecutor;
import com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootExecutorV2;
import com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootHelper;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.android.shopping.model.PrefetchExtraParams;
import com.bytedance.android.shopping.model.abscontainer.PerformancePointType;
import com.bytedance.android.shopping.model.buynow.BuyNowPrefetchType;
import com.bytedance.android.shopping.new_cart.hybrid.CartHybridDialogFragment;
import com.bytedance.android.shopping.new_cart.hybrid.CartHybridDialogPrams;
import com.bytedance.android.shopping.new_cart.router.NewCartStarter;
import com.bytedance.android.shopping.new_cart.router.NewNativeCartRouter;
import com.bytedance.android.shopping.orderlist.common.controller.OrderListPreloadController;
import com.bytedance.android.shopping.orderlist.common.model.OrderListPreloadResultCode;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonApi;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonRepository;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonYataRequest;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.starter.NativeOrderListRouter;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListStarter;
import com.bytedance.android.shopping.orderlist.search.starter.NativeOrderSearchResultRouter;
import com.bytedance.android.shopping.router.ProductFeedRouter;
import com.bytedance.android.shopping.service.ECAnchorV3Service;
import com.bytedance.android.shopping.sku.common.ability.SkuAbilityType;
import com.bytedance.android.shopping.sku.common.controller.SkuCommonBigPicCacheController;
import com.bytedance.android.shopping.sku.common.controller.SkuHandleEventOpportunity;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataOpenSkuChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataPageShowChain;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuEmptyContainerActivity;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.sku.inner.repo.composer.SkuYataExParamsComposer;
import com.bytedance.android.shopping.sku.outer.business.ultimate.UltimateBuyOrderSchemaParser;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaParams;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaRouterHandler;
import com.bytedance.android.shopping.skubuy.platform.container.PlatformSkuBuyContainer;
import com.bytedance.android.shopping.skubuy.platform.schema.PlatformSkuBuySchemaModel;
import com.bytedance.android.shopping.skubuy.starter.SkuBuyPageInfo;
import com.bytedance.android.shopping.yata.init.YataLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import dagger.internal.Preconditions;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS36S0100100_7;
import kotlin.jvm.internal.ALambdaS6S0100200_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DSU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DSU {
    public InterfaceC343270DRa<InterfaceC343440DRr> LIZ;
    public InterfaceC343270DRa<IECAnchorV3Service> LIZIZ;
    public InterfaceC343270DRa<IECAnchorV3StoreService> LIZJ;
    public InterfaceC343270DRa<IECVisualSearchService> LIZLLL;
    public InterfaceC343270DRa<IECBoughtService> LJ;
    public InterfaceC343270DRa<IFullScreenMallService> LJFF;
    public InterfaceC343270DRa<IECBuyNowService> LJI;
    public InterfaceC343270DRa<IECCartService> LJII;
    public InterfaceC343270DRa<InterfaceC357400Dt1> LJIIIIZZ;
    public InterfaceC343270DRa<IECOrderListService> LJIIIZ;
    public InterfaceC343270DRa<IECSkuYataService> LJIIJ;
    public InterfaceC343270DRa<IECYataService> LJIIJJI;
    public InterfaceC343270DRa<IECMallService> LJIIL;

    public C0DSU(final C343380DRl c343380DRl, final C343360DRj c343360DRj, final C343340DRh c343340DRh, final C343370DRk c343370DRk, final C343390DRm c343390DRm, final C343350DRi c343350DRi, final C343420DRp c343420DRp, final C343430DRq c343430DRq, final C343400DRn c343400DRn, final C343410DRo c343410DRo, final C343650DSm c343650DSm) {
        this.LIZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC343440DRr>(c343380DRl) { // from class: X.0DSd
            public final C343380DRl LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                EShoppingBridgeProvider eShoppingBridgeProvider = EShoppingBridgeProvider.LIZ;
                Preconditions.checkNotNullFromProvides(eShoppingBridgeProvider);
                return eShoppingBridgeProvider;
            }

            {
                this.LIZ = c343380DRl;
            }
        });
        this.LIZIZ = C548560LWp.LIZ(new InterfaceC343630DSk<IECAnchorV3Service>(c343380DRl) { // from class: X.0DSZ
            public final C343380DRl LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                ECAnchorV3Service eCAnchorV3Service = ECAnchorV3Service.LIZ;
                Preconditions.checkNotNullFromProvides(eCAnchorV3Service);
                return eCAnchorV3Service;
            }

            {
                this.LIZ = c343380DRl;
            }
        });
        this.LIZJ = C548560LWp.LIZ(new InterfaceC343630DSk<IECAnchorV3StoreService>(c343380DRl) { // from class: X.0DSY
            public final C343380DRl LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                ECAnchorV3Helper eCAnchorV3Helper = ECAnchorV3Helper.LIZ;
                Preconditions.checkNotNullFromProvides(eCAnchorV3Helper);
                return eCAnchorV3Helper;
            }

            {
                this.LIZ = c343380DRl;
            }
        });
        this.LIZLLL = C548560LWp.LIZ(new InterfaceC343630DSk<IECVisualSearchService>(c343400DRn) { // from class: X.0DSg
            public final C343400DRn LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                C20628615h3 c20628615h3 = C20628615h3.LIZ;
                Preconditions.checkNotNullFromProvides(c20628615h3);
                return c20628615h3;
            }

            {
                this.LIZ = c343400DRn;
            }
        });
        this.LJ = C548560LWp.LIZ(new InterfaceC343630DSk<IECBoughtService>(c343650DSm) { // from class: X.0DSe
            public final C343650DSm LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                IECBoughtService iECBoughtService = new IECBoughtService() { // from class: X.0DSl
                    @Override // com.bytedance.android.shopping.api.IECBoughtService
                    public final Fragment createBoughtFragment() {
                        return new Fragment();
                    }
                };
                Preconditions.checkNotNullFromProvides(iECBoughtService);
                return iECBoughtService;
            }

            {
                this.LIZ = c343650DSm;
            }
        });
        this.LJFF = C548560LWp.LIZ(new InterfaceC343630DSk<IFullScreenMallService>(c343350DRi) { // from class: X.0DSX
            public final C343350DRi LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                C342000DMd c342000DMd = new IFullScreenMallService() { // from class: X.0DMd
                    @Override // com.bytedance.android.shopping.api.IFullScreenMallService
                    public final ICommerceInteractiveLayout getCommerceInteractiveLayout(Activity activity, Fragment fragment) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        return new C341980DMb(activity, fragment);
                    }
                };
                Preconditions.checkNotNullFromProvides(c342000DMd);
                return c342000DMd;
            }

            {
                this.LIZ = c343350DRi;
            }
        });
        this.LJI = C548560LWp.LIZ(new InterfaceC343630DSk<IECBuyNowService>(c343360DRj) { // from class: X.0DSb
            public final C343360DRj LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                IECBuyNowService iECBuyNowService = new IECBuyNowService() { // from class: X.0DgV
                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final void clearCurrentChainMonitor() {
                        C349650DgW.LJ = null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final void reportEnterSubmitOrders(IOrderSchema schema, String str) {
                        Intrinsics.checkNotNullParameter(schema, "schema");
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final IChainMonitor getCurrentChainMonitor() {
                        return LIZ();
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final C0D12<InterfaceC349760Dgh> startupSkuBuyController() {
                        return new AbstractC349690Dga<InterfaceC349760Dgh>() { // from class: X.0Dgb
                            @Override // X.C0D12
                            /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
                            public final InterfaceC349760Dgh LIZJ() {
                                return LJ();
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v8, types: [X.0DhG] */
                            @Override // X.AbstractC349690Dga
                            public final void LIZLLL(Context context) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                                JSONObject jSONObjectLIZ;
                                AppendScene appendScene;
                                JSONObject entranceInfoJsonObject;
                                String strValueOf;
                                int i;
                                Intrinsics.checkNotNullParameter(context, "context");
                                LJ().replaceOrAppendParam("panel_width", String.valueOf(C350050DhA.LIZIZ()));
                                LJ().replaceOrAppendParam("panel_height", String.valueOf(C350050DhA.LIZ()));
                                String queryParam = LJ().getQueryParam("id");
                                if (queryParam == null) {
                                    queryParam = "";
                                }
                                C348940DfN c348940DfNLIZ = SkuCommonBigPicCacheController.LIZ(queryParam);
                                String string = null;
                                if (c348940DfNLIZ != null) {
                                    if (c348940DfNLIZ.LIZ) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    String strValueOf2 = String.valueOf(i);
                                    if (strValueOf2 != null) {
                                        LJ().replaceOrAppendParam("spec_mode", strValueOf2);
                                    }
                                }
                                C348940DfN c348940DfNLIZ2 = SkuCommonBigPicCacheController.LIZ(queryParam);
                                if (c348940DfNLIZ2 != null && (strValueOf = String.valueOf(c348940DfNLIZ2.LIZIZ / 1000)) != null) {
                                    LJ().replaceOrAppendParam("spec_mode_time", strValueOf);
                                }
                                IEntranceInfo entranceInfo = LJ().getEntranceInfo();
                                if (entranceInfo != null && (entranceInfoJsonObject = entranceInfo.getEntranceInfoJsonObject()) != null) {
                                    jSONObjectLIZ = C280700Asb.LIZ(entranceInfoJsonObject);
                                } else {
                                    jSONObjectLIZ = null;
                                }
                                TokenModel tokenModel = new TokenModel(LIZJ().getQueryParam("source_btm_token"));
                                if (Intrinsics.areEqual("yata_skubuy", "yata_skubuy")) {
                                    appendScene = AppendScene.UltimateBuy;
                                } else {
                                    appendScene = AppendScene.UnKnown;
                                }
                                JSONObject jSONObjectAppendEntranceInfoWhenBuyNow = EcomBcmTracker.appendEntranceInfoWhenBuyNow(tokenModel, jSONObjectLIZ, appendScene);
                                if (jSONObjectAppendEntranceInfoWhenBuyNow == null) {
                                    jSONObjectAppendEntranceInfoWhenBuyNow = new JSONObject();
                                }
                                jSONObjectAppendEntranceInfoWhenBuyNow.remove("recommend_info");
                                InterfaceC349760Dgh interfaceC349760DghLJ = LJ();
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAppendEntranceInfoWhenBuyNow);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                interfaceC349760DghLJ.setFixEntranceInfoStr(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                AbstractC349690Dga.LJI(this, PerformancePointType.PARSE_SCHEMA_END);
                                for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
                                    LJ().skuBuyTimestamp().put(entry.getKey(), entry.getValue());
                                }
                                final String string2 = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                InterfaceC349760Dgh interfaceC349760DghLJ2 = LJ();
                                IEntranceInfo entranceInfo2 = LJ().getEntranceInfo();
                                if (entranceInfo2 != null) {
                                    string = entranceInfo2.getString("recommend_info");
                                }
                                SkuBuyPageInfo skuBuyPageInfo = new SkuBuyPageInfo("yata_skubuy", string2, interfaceC349760DghLJ2, string);
                                final InterfaceC349760Dgh interfaceC349760DghLJ3 = LJ();
                                new C356600Drj(new C350180DhN(skuBuyPageInfo, new InterfaceC356010Dqm(interfaceC349760DghLJ3, string2) { // from class: X.0DhG
                                    public final InterfaceC349760Dgh LIZ;
                                    public final String LIZIZ;
                                    public final C350150DhK LIZJ;

                                    @Override // X.InterfaceC356010Dqm
                                    public final C350150DhK LIZIZ() {
                                        return this.LIZJ;
                                    }

                                    @Override // X.InterfaceC356010Dqm
                                    public final QueryMethod LIZLLL() {
                                        return QueryMethod.POST;
                                    }

                                    @Override // X.InterfaceC356010Dqm
                                    public final String LIZJ() {
                                        String strValueOf3;
                                        int iLIZ = C355660DqD.LIZ();
                                        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                                        if (eCAppInfoService.isSaas()) {
                                            strValueOf3 = String.valueOf(C355660DqD.LIZ);
                                        } else {
                                            strValueOf3 = "3";
                                        }
                                        String queryParam2 = this.LIZ.getQueryParam("shape");
                                        String str = "";
                                        if (queryParam2 == null) {
                                            queryParam2 = "";
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("/order/component/confirmOrder/");
                                        sb.append("?b_type_new=");
                                        sb.append(iLIZ);
                                        sb.append("&sub_b_type=");
                                        sb.append(strValueOf3);
                                        sb.append("&buy_render_shape=");
                                        sb.append(queryParam2);
                                        String strRelease = StringBuilderCache.release(sb);
                                        if (eCAppInfoService.isSaas()) {
                                            String strLIZIZ = C355660DqD.LIZIZ();
                                            if (strLIZIZ != null) {
                                                str = strLIZIZ;
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(strRelease);
                                            sb2.append("&webcast_appid=");
                                            sb2.append(str);
                                            return StringBuilderCache.release(sb2);
                                        }
                                        return strRelease;
                                    }

                                    @Override // X.InterfaceC356010Dqm
                                    public final Map<String, Object> LIZ() throws JSONException {
                                        Integer intOrNull;
                                        String strLIZ;
                                        Integer numValueOf;
                                        int iIntValue;
                                        Integer intOrNull2;
                                        Integer intOrNull3;
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                                        Map mutableMap;
                                        Map<String, Object> mapLJFF;
                                        Integer intOrNull4;
                                        Integer intOrNull5;
                                        Integer intOrNull6;
                                        AddressResult address$default;
                                        JSONObject jSONObject;
                                        SlcDisplayMetrics slcDisplayMetricsLIZ = PlatformSliceSDK.LIZ(C351960DkF.LIZ());
                                        Pair[] pairArr = new Pair[15];
                                        int i2 = C355660DqD.LIZ;
                                        pairArr[0] = TuplesKt.to("user_id", ECUserService.INSTANCE.getCurrentUserId());
                                        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                                        pairArr[1] = TuplesKt.to("device_id", eCAppInfoService.getServerDeviceId());
                                        pairArr[2] = TuplesKt.to(Constants.APP_ID, String.valueOf(C355660DqD.LIZ));
                                        pairArr[3] = TuplesKt.to(Constants.EXTRA_KEY_APP_VERSION, eCAppInfoService.getAppVersionName());
                                        String appVersion = eCAppInfoService.getAppVersion();
                                        if (appVersion != null) {
                                            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(appVersion);
                                        } else {
                                            intOrNull = null;
                                        }
                                        pairArr[4] = TuplesKt.to("version_code", intOrNull);
                                        pairArr[5] = TuplesKt.to("os", "android");
                                        pairArr[6] = TuplesKt.to("page_type", "yata_android");
                                        Context applicationContext = eCAppInfoService.getApplicationContext();
                                        if (applicationContext == null) {
                                            strLIZ = null;
                                        } else {
                                            strLIZ = C362870E4k.LIZ(applicationContext, "HIDE_NO_PWD_CONFIRM");
                                        }
                                        pairArr[7] = TuplesKt.to("hide_pwd_confirm", Boolean.valueOf(C337620D5h.LJIIJJI(strLIZ, false)));
                                        Pair[] pairArr2 = new Pair[4];
                                        pairArr2[0] = TuplesKt.to("bottom_offset", 0);
                                        pairArr2[1] = TuplesKt.to("system_navigation_bar_height", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(ScreenUtils.getNavigationBarBackgroundHeight(eCAppInfoService.getApplicationContext())), slcDisplayMetricsLIZ)));
                                        pairArr2[2] = TuplesKt.to("iesec_buy_now_opt_footer_margin", Boolean.TRUE);
                                        try {
                                            numValueOf = Integer.valueOf(StatusBarUtils.getStatusBarHeight(eCAppInfoService.getApplicationContext()));
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.a.sh.skubuy.pla.uti.PlatformScreenUtil", "gstabarhe", "java/lang/Throwable", ProfileManager.VERSION);
                                            Object objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                            Result.m1869exceptionOrNullimpl(objCreateFailure);
                                            numValueOf = null;
                                        }
                                        if (numValueOf != null) {
                                            iIntValue = numValueOf.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        pairArr2[3] = TuplesKt.to("status_bar_height", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(iIntValue), slcDisplayMetricsLIZ)));
                                        pairArr[8] = TuplesKt.to("client_params", MapsKt__MapsKt.mapOf(pairArr2));
                                        pairArr[9] = TuplesKt.to("entrance_info", this.LIZ.getFixEntranceInfoStr());
                                        pairArr[10] = TuplesKt.to("buynow_session_id", this.LIZIZ);
                                        int i3 = C355660DqD.LIZ;
                                        ECAppInfoService eCAppInfoService2 = ECAppInfoService.INSTANCE;
                                        pairArr[11] = TuplesKt.to("is_accessible", Boolean.valueOf(C352630DlK.LIZIZ(eCAppInfoService2.getApplicationContext())));
                                        pairArr[12] = TuplesKt.to("systemFontScale", eCAppInfoService2.getCurrentFontScale());
                                        Pair[] pairArr3 = new Pair[5];
                                        pairArr3[0] = TuplesKt.to("page_type", "YATA_Android");
                                        String appVersion2 = eCAppInfoService2.getAppVersion();
                                        if (appVersion2 != null) {
                                            intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(appVersion2);
                                        } else {
                                            intOrNull2 = null;
                                        }
                                        pairArr3[1] = TuplesKt.to("version_code", intOrNull2);
                                        pairArr3[2] = TuplesKt.to(Constants.APP_ID, String.valueOf(C355660DqD.LIZ));
                                        pairArr3[3] = TuplesKt.to("yata_version", "1.21.0");
                                        pairArr3[4] = TuplesKt.to("slice_version", "2.24");
                                        pairArr[13] = TuplesKt.to("client_version", MapsKt__MapsKt.mapOf(pairArr3));
                                        String queryParam2 = this.LIZ.getQueryParam("height_percent");
                                        if (queryParam2 != null) {
                                            intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam2);
                                        } else {
                                            intOrNull3 = null;
                                        }
                                        pairArr[14] = TuplesKt.to("height_percent", intOrNull3);
                                        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                                        Map<String, String> simplifyQueryParams = this.LIZ.getSimplifyQueryParams();
                                        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
                                        if (iAddressService != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, null, "a1.b7411.c0.d0", 0, 4, null)) != null && (jSONObject = address$default.toJSONObject(true, null, null)) != null) {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        } else {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
                                        }
                                        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 != null) {
                                            simplifyQueryParams.put("ec_address_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                                        }
                                        Map<String, Object> megaObject = this.LIZ.getMegaObject();
                                        if (megaObject != null) {
                                            mutableMap = MapsKt__MapsKt.toMutableMap(megaObject);
                                        } else {
                                            mutableMap = null;
                                        }
                                        if (mutableMap != null) {
                                            mutableMap.remove("entrance_info");
                                        }
                                        if (mutableMap != null) {
                                            mutableMap.remove("log_data");
                                        }
                                        if (mutableMap != null) {
                                            mutableMap.remove("sku_log_data");
                                        }
                                        Pair[] pairArr4 = new Pair[6];
                                        pairArr4[0] = TuplesKt.to("biometric_params", ProfileManager.VERSION);
                                        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
                                        pairArr4[1] = TuplesKt.to("is_jailbreak", companion.getInstance().getJailBreak());
                                        pairArr4[2] = TuplesKt.to("cj_sdk", companion.getInstance().getSDKVersion());
                                        pairArr4[3] = TuplesKt.to("bio_type", companion.getInstance().getBioType());
                                        pairArr4[4] = TuplesKt.to("installed_union_pay_app", Boolean.valueOf(C347850Ddc.LJ()));
                                        JSONObject jSONObjectLIZIZ = C347850Ddc.LIZIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("buy_now_page_type", "ultimateBuyNow"), TuplesKt.to("eztf_source_page", C337620D5h.LJIIIZ(this.LIZ.getQueryParam("eztf_sdk_extra")))));
                                        if (jSONObjectLIZIZ == null) {
                                            mapLJFF = null;
                                        } else {
                                            mapLJFF = StringExtensionsKt.LJFF(jSONObjectLIZIZ);
                                        }
                                        pairArr4[5] = TuplesKt.to("finance_risk", mapLJFF);
                                        Map mapMapOf2 = MapsKt__MapsKt.mapOf(pairArr4);
                                        Pair[] pairArr5 = new Pair[6];
                                        pairArr5[0] = TuplesKt.to("ex_params", MapsKt__MapsKt.mapOf(TuplesKt.to("extra_info", C02TR.LJ(mapMapOf)), TuplesKt.to("query_items", C02TR.LJ(simplifyQueryParams)), TuplesKt.to("mega_object", C02TR.LJ(mutableMap)), TuplesKt.to("cj_info", C02TR.LJ(mapMapOf2))));
                                        String queryParam3 = this.LIZ.getQueryParam("ultimate_buy_ab");
                                        if (queryParam3 != null) {
                                            intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam3);
                                        } else {
                                            intOrNull4 = null;
                                        }
                                        pairArr5[1] = TuplesKt.to("ultimate_buy_ab", intOrNull4);
                                        String queryParam4 = this.LIZ.getQueryParam("ultimate_buy_version");
                                        if (queryParam4 != null) {
                                            intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam4);
                                        } else {
                                            intOrNull5 = null;
                                        }
                                        pairArr5[2] = TuplesKt.to("ultimate_buy_version", intOrNull5);
                                        String queryParam5 = this.LIZ.getQueryParam("is_single_sku");
                                        if (queryParam5 != null) {
                                            intOrNull6 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam5);
                                        } else {
                                            intOrNull6 = null;
                                        }
                                        pairArr5[3] = TuplesKt.to("is_single_sku", intOrNull6);
                                        pairArr5[4] = TuplesKt.to("yata_version", "1.21.0");
                                        pairArr5[5] = TuplesKt.to("yata_protocol_info", this.LIZJ.LIZ.LIZ());
                                        return MapsKt__MapsKt.mapOf(pairArr5);
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(interfaceC349760DghLJ3, "schemaModel");
                                        Intrinsics.checkNotNullParameter(string2, "sessionID");
                                        this.LIZ = interfaceC349760DghLJ3;
                                        this.LIZIZ = string2;
                                        ECSettingKeys.getBUYNOW_SUPPORT_LONG_LINK();
                                        this.LIZJ = new C350150DhK(new C363220E5t(ECSettingKeys.getBUYNOW_SUPPORT_LONG_LINK(), 2));
                                    }
                                }, PlatformSkuBuyContainer.class), context).LIZ();
                            }

                            @Override // X.AbstractC349690Dga
                            public final void LJFF(EntranceInfoScene entranceInfoScene, String schema) {
                                Intrinsics.checkNotNullParameter(schema, "schema");
                                Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
                                this.LIZIZ = new PlatformSkuBuySchemaModel(schema, entranceInfoScene);
                            }
                        };
                    }

                    {
                        ECRouterManager eCRouterManager = ECRouterManager.INSTANCE;
                        eCRouterManager.addRouter(new IECRouter() { // from class: X.0DgX
                            public static final /* synthetic */ int LIZ = 0;

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final String schema() {
                                return "buy_now";
                            }

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final boolean supportDeepLink() {
                                return IECRouter.DefaultImpls.supportDeepLink(this);
                            }

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final boolean open(Context context, Uri uri, boolean z) {
                                IChainMonitor currentChainMonitor;
                                long jLongValue;
                                BuyNowMonitorContext buyNowMonitorContext;
                                Long clickBtnTime;
                                FragmentActivity fragmentActivity;
                                FragmentManager supportFragmentManager;
                                IECSkuYataService skuYataService;
                                IECBuyNowService buyNowService;
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                Lazy lazy = BuyNowLog.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("BuyNowRouter open uri: ");
                                sb.append(uri);
                                BuyNowLog.LIZLLL("BuyNowRouter", StringBuilderCache.release(sb));
                                ECSdk eCSdk = ECSdk.INSTANCE;
                                IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                                if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
                                    currentChainMonitor = buyNowService.getCurrentChainMonitor();
                                } else {
                                    currentChainMonitor = null;
                                }
                                if (currentChainMonitor != null) {
                                    IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.PARSE_SCHEMA_START, null, 2, null);
                                }
                                String queryParameter = uri.getQueryParameter("source_btm_token");
                                String queryParameter2 = uri.getQueryParameter("ultimate_buy_ab");
                                String str = "0";
                                if (queryParameter2 == null) {
                                    queryParameter2 = "0";
                                }
                                int iLJIILJJIL = C337620D5h.LJIILJJIL(queryParameter2, 0);
                                String queryParameter3 = uri.getQueryParameter("ultimate_buy_version");
                                if (queryParameter3 != null) {
                                    str = queryParameter3;
                                }
                                int iLJIILJJIL2 = C337620D5h.LJIILJJIL(str, 0);
                                if (currentChainMonitor != null) {
                                    IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.PARSE_SCHEMA_END, null, 2, null);
                                }
                                Boolean boolValueOf = Boolean.FALSE;
                                if (iLJIILJJIL > 0) {
                                    if (iLJIILJJIL2 > 0) {
                                        new C349590DgQ(uri, null, null, false).LIZ();
                                        return true;
                                    }
                                    String queryParameter4 = uri.getQueryParameter("is_single_sku");
                                    if (queryParameter4 == null) {
                                        queryParameter4 = GeckoXAdapter.INVALID_BUCKET_ID;
                                    }
                                    int iLJIILJJIL3 = C337620D5h.LJIILJJIL(queryParameter4, -1);
                                    if (iLJIILJJIL3 > 0) {
                                        BuyNowLog.LIZLLL("BuyNowRouter", "try ultimate buy");
                                        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                                        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                            IEShoppingService iEShoppingService2 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                                            if (iEShoppingService2 != null && (skuYataService = iEShoppingService2.getSkuYataService()) != null) {
                                                boolValueOf = Boolean.valueOf(skuYataService.showUltimateBuyPanelSingleSku(supportFragmentManager, uri, iLJIILJJIL, iLJIILJJIL3, queryParameter));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("ultimate buy isUltimateBuyConsumed:");
                                            sb2.append(boolValueOf);
                                            BuyNowLog.LIZLLL("BuyNowRouter", StringBuilderCache.release(sb2));
                                        }
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("isSingleSku is not Valid ");
                                        sb3.append(iLJIILJJIL3);
                                        BuyNowLog.LIZLLL("BuyNowRouter", StringBuilderCache.release(sb3));
                                    }
                                }
                                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("BuyNowStarter create open buy now ");
                                    sb4.append(uri);
                                    BuyNowLog.LIZLLL("BuyNowRouter", StringBuilderCache.release(sb4));
                                    C349650DgW c349650DgW = C349650DgW.LJ;
                                    if (c349650DgW != null && (buyNowMonitorContext = c349650DgW.LIZ) != null && (clickBtnTime = buyNowMonitorContext.getClickBtnTime()) != null) {
                                        jLongValue = clickBtnTime.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    if (System.currentTimeMillis() - jLongValue >= 100000) {
                                        c349650DgW = null;
                                    }
                                    C349730Dge.LIZ(uri, c349650DgW, null, null, null, null, queryParameter, false).LJIJI(context);
                                }
                                return true;
                            }
                        });
                        eCRouterManager.addRouter(new IECRouter() { // from class: X.0DgY
                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final String schema() {
                                return "continue_pay";
                            }

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final boolean supportDeepLink() {
                                return IECRouter.DefaultImpls.supportDeepLink(this);
                            }

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final boolean open(Context context, Uri uri, boolean z) {
                                long jLongValue;
                                BuyNowMonitorContext buyNowMonitorContext;
                                Long clickBtnTime;
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                Lazy lazy = BuyNowLog.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ContinuePayRouter open uri: ");
                                sb.append(uri);
                                BuyNowLog.LIZLLL("ContinuePayRouter", StringBuilderCache.release(sb));
                                String queryParameter = uri.getQueryParameter("source_btm_token");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("BuyNowStarter create open buy now ");
                                sb2.append(uri);
                                BuyNowLog.LIZLLL("ContinuePayRouter", StringBuilderCache.release(sb2));
                                C349650DgW c349650DgW = C349650DgW.LJ;
                                if (c349650DgW != null && (buyNowMonitorContext = c349650DgW.LIZ) != null && (clickBtnTime = buyNowMonitorContext.getClickBtnTime()) != null) {
                                    jLongValue = clickBtnTime.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (System.currentTimeMillis() - jLongValue >= 100000) {
                                    c349650DgW = null;
                                }
                                C349730Dge.LIZ(uri, c349650DgW, null, null, null, null, queryParameter, false).LJIJI(context);
                                return true;
                            }
                        });
                        BuyNowPrefetchPitayaJudger.LJ();
                    }

                    public static C349650DgW LIZ() {
                        long jLongValue;
                        BuyNowMonitorContext buyNowMonitorContext;
                        Long clickBtnTime;
                        C349650DgW c349650DgW = C349650DgW.LJ;
                        if (c349650DgW != null && (buyNowMonitorContext = c349650DgW.LIZ) != null && (clickBtnTime = buyNowMonitorContext.getClickBtnTime()) != null) {
                            jLongValue = clickBtnTime.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (System.currentTimeMillis() - jLongValue >= 100000) {
                            return null;
                        }
                        return c349650DgW;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final void prefetchOnProductDetail(IOrderSchema orderSchema) {
                        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
                        orderSchema.markInBuyNowSide();
                        BuyNowPrefetcher.LJI(orderSchema);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final boolean isBuyNowApi(Class<Object> service) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        if (!BuyNowApi.class.isAssignableFrom(service) && !UltimateBuyNowApi.class.isAssignableFrom(service)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final void prefetchOnVideo(IOrderSchema orderSchema) {
                        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
                        orderSchema.markInBuyNowSide();
                        ECLogService.INSTANCE.tag("BuyNowPrefetcher").d("prefetchOnVideo");
                        BuyNowPrefetcher.LIZJ(orderSchema);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final IChainMonitor createChainMonitor(BuyNowMonitorContext monitorContext) {
                        Context context;
                        Intrinsics.checkNotNullParameter(monitorContext, "monitorContext");
                        WeakReference<Context> context2 = monitorContext.getContext();
                        if (context2 != null && (context = context2.get()) != null) {
                            ShoppingAsyncTask.INSTANCE.run(new C0D4I(context));
                        }
                        synchronized (C349650DgW.LIZLLL) {
                            C349650DgW c349650DgW = C349650DgW.LJ;
                            if (c349650DgW == null) {
                                C349650DgW c349650DgW2 = new C349650DgW(monitorContext);
                                C349650DgW.LJ = c349650DgW2;
                                return c349650DgW2;
                            }
                            c349650DgW.LIZJ = true;
                            C349650DgW.LJ = null;
                            return null;
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final String getRequestForOriginBuyNow(IOrderSchema orderSchema) {
                        IECBuyNowService buyNowService;
                        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
                        orderSchema.markInBuyNowSide();
                        UltimateBuySingleSkuParams ultimateBuySingleSkuParams = orderSchema.getUltimateBuySingleSkuParams();
                        if (ultimateBuySingleSkuParams != null) {
                            int iLJIILJJIL = C337620D5h.LJIILJJIL(orderSchema.getQueryParam("ultimate_buy_ab"), 0);
                            UltimateBuyOrderExParams ultimateBuyOrderExParamsLIZIZ = UltimateBuyOrderSchemaParser.LIZIZ(orderSchema);
                            C349610DgS c349610DgS = new C349610DgS(orderSchema, ultimateBuySingleSkuParams);
                            List<Integer> list = C349680DgZ.LIZ;
                            if (C349680DgZ.LIZ(iLJIILJJIL, c349610DgS.LJFF, c349610DgS.LJ)) {
                                C349630DgU.LIZJ(c349610DgS.LJIIIZ, true, true);
                                Map<String, Object> mapLIZ = c349610DgS.LIZ();
                                IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                                if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
                                    return IECBuyNowService.DefaultImpls.getUltimateRequestForDiff$default(buyNowService, null, null, new UltimateBuyParams(ultimateBuyOrderExParamsLIZIZ, mapLIZ, iLJIILJJIL, 1, c349610DgS.LJIIIZ, 0), new UltimateBuyStyleParams(C349630DgU.LIZ(c349610DgS.LJIIIZ), Float.valueOf(c349610DgS.LJIIIZ.getMaskAlpha())), null, 1, null);
                                }
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final void reportEnterSubmitOrders(final String schema, final String str) {
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        Disposable disposableSubscribe = Completable.fromAction(new Action() { // from class: X.0Dcl
                            @Override // io.reactivex.functions.Action
                            public final void run() throws JSONException {
                                Object obj;
                                String queryParameter;
                                JSONObject jSONObjectOrNull;
                                Uri uri = Uri.parse(schema);
                                EventActionImpl eventActionImpl = new EventActionImpl();
                                Pair[] pairArr = new Pair[4];
                                pairArr[0] = TuplesKt.to("btm", str);
                                String queryParameter2 = null;
                                if (uri != null && (queryParameter = uri.getQueryParameter("eztf_sdk_extra")) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(queryParameter)) != null) {
                                    obj = jSONObjectOrNull.get("source_page");
                                } else {
                                    obj = null;
                                }
                                pairArr[1] = TuplesKt.to("eztf_source_page", obj);
                                if (uri != null) {
                                    queryParameter2 = uri.getQueryParameter("entrance_info");
                                }
                                pairArr[2] = TuplesKt.to("entrance_info", queryParameter2);
                                pairArr[3] = TuplesKt.to("EVENT_PAGE_TECHNOLOGY", C347310Dck.LIZ(uri));
                                eventActionImpl.LIZJ("enter_submit_orders", MapsKt__MapsKt.mapOf(pairArr));
                            }
                        }).subscribeOn(Schedulers.io()).subscribe();
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        C325090Ci0.LIZIZ(disposableSubscribe);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final String getBuyNowRequest(String orderSchema, EntranceInfoScene entranceInfoScene) {
                        IOrderSchema iOrderSchemaConvertToOrderSchema;
                        JSONObject entranceInfoJsonObject;
                        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
                        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
                        try {
                            IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                            if (iECCommonService != null && (iOrderSchemaConvertToOrderSchema = iECCommonService.convertToOrderSchema(orderSchema, entranceInfoScene)) != null) {
                                iOrderSchemaConvertToOrderSchema.markInBuyNowSide();
                                ECMegaUrlDataUtils.INSTANCE.getClass();
                                ECMegaUrlDataUtils.LIZ(iOrderSchemaConvertToOrderSchema);
                                IEntranceInfo iEntranceInfoEntranceInfoInMega = iOrderSchemaConvertToOrderSchema.entranceInfoInMega();
                                if (iEntranceInfoEntranceInfoInMega == null) {
                                    iEntranceInfoEntranceInfoInMega = iOrderSchemaConvertToOrderSchema.entranceInfoInUrl();
                                }
                                if (iEntranceInfoEntranceInfoInMega == null) {
                                    entranceInfoJsonObject = null;
                                } else {
                                    entranceInfoJsonObject = iEntranceInfoEntranceInfoInMega.getEntranceInfoJsonObject();
                                }
                                iOrderSchemaConvertToOrderSchema.LIZJ(entranceInfoJsonObject);
                                return GsonUtil.toJson(new C350090DhE(iOrderSchemaConvertToOrderSchema, null).LIZ(true).LIZ);
                            }
                            Result.m1866constructorimpl(null);
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.se.buy15", "gbuynowre", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return null;
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final void openBuyNowPage(Context context, IOrderSchema orderSchema) {
                        FragmentActivity fragmentActivity;
                        FragmentManager supportFragmentManager;
                        IECSkuYataService skuYataService;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
                        orderSchema.markInBuyNowSide();
                        ECMegaUrlDataUtils.INSTANCE.getClass();
                        ECMegaUrlDataUtils.LIZ(orderSchema);
                        String queryParam = orderSchema.getQueryParam("ultimate_buy_ab");
                        if (queryParam == null) {
                            queryParam = "0";
                        }
                        int iLJIILJJIL = C337620D5h.LJIILJJIL(queryParam, 0);
                        orderSchema.LJ();
                        if (BuyNowPerformanceOpt.LJ()) {
                            if (iLJIILJJIL <= 0) {
                                C0DVY.LIZ(orderSchema, null);
                                return;
                            }
                            return;
                        }
                        String queryParam2 = orderSchema.getQueryParam("source_btm_token");
                        Boolean boolValueOf = Boolean.FALSE;
                        if (iLJIILJJIL > 0 && !orderSchema.LIZIZ()) {
                            String queryParam3 = orderSchema.getQueryParam("is_single_sku");
                            if (queryParam3 == null) {
                                queryParam3 = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            int iLJIILJJIL2 = C337620D5h.LJIILJJIL(queryParam3, -1);
                            if (iLJIILJJIL2 > 0) {
                                BuyNowLog.LIZLLL("BuyNowRouter", "try ultimate buy");
                                Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                    IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                                    if (iEShoppingService != null && (skuYataService = iEShoppingService.getSkuYataService()) != null) {
                                        boolValueOf = Boolean.valueOf(skuYataService.showUltimateBuyPanelSingleSku(supportFragmentManager, orderSchema, iLJIILJJIL, iLJIILJJIL2, queryParam2));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("ultimate buy isUltimateBuyConsumed:");
                                    sb.append(boolValueOf);
                                    BuyNowLog.LIZLLL("BuyNowRouter", StringBuilderCache.release(sb));
                                }
                            } else {
                                Lazy lazy = BuyNowLog.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("isSingleSku is not Valid ");
                                sb2.append(iLJIILJJIL2);
                                BuyNowLog.LIZLLL("BuyNowRouter", StringBuilderCache.release(sb2));
                            }
                        }
                        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            BuyNowLog.LIZLLL("BuyNowRouter", "BuyNowStarter create open buy now");
                            C349740Dgf.LIZ(orderSchema, LIZ(), null, queryParam2, 12).LJIIJJI(context);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final void appendParams(Map<String, Object> targetParams, String str) throws JSONException {
                        Boolean boolValueOf;
                        String string;
                        SharedPreferences sharedPreferences;
                        Intrinsics.checkNotNullParameter(targetParams, "targetParams");
                        if (str == null) {
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Uri uri = Uri.parse(str);
                        if (ECSettingKeys.getIEC_BUYNOW_H5_PRE_FETCH()) {
                            Intrinsics.checkNotNull(uri);
                            String queryParameter = uri.getQueryParameter("url");
                            if (queryParameter != null) {
                                boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "ecommerce_buynow_yata/html/index.html", false, 2, (Object) null));
                            } else {
                                boolValueOf = null;
                            }
                            if (C337620D5h.LJIIIIZZ(boolValueOf)) {
                                if (!Intrinsics.areEqual(uri.getQueryParameter("is_pre_render"), ProfileManager.VERSION) || !C337620D5h.LJIIIIZZ(Boolean.valueOf(uri.getQueryParameterNames().contains("prerender_cache_key")))) {
                                    targetParams.put("buynow_is_prefetch", 1);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("biometric_params", ProfileManager.VERSION);
                                    TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
                                    jSONObject.put("is_jailbreak", companion.getInstance().getJailBreak());
                                    jSONObject.put("cj_sdk", companion.getInstance().getSDKVersion());
                                    jSONObject.put("bio_type", companion.getInstance().getBioType());
                                    jSONObject.put("finance_risk", companion.getInstance().getFinanceRisk());
                                    jSONObject.put("installed_union_pay_app", C347850Ddc.LJ());
                                    targetParams.put("buynow_cj_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                    String queryParameter2 = uri.getQueryParameter("mega_object_id");
                                    if (queryParameter2 != null || (queryParameter2 = uri.getQueryParameter("rifle_mega_object_id")) != null) {
                                        targetParams.put("buynow_mega_object", String.valueOf(ECMegaUrlDataUtils.INSTANCE.getMegaObjectById(queryParameter2)));
                                    }
                                    targetParams.put("buynow_user_id", ECUserService.INSTANCE.getCurrentUserId());
                                    Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                                    if (applicationContext != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "js_kv_methods_20191113", 0)) != null) {
                                        string = sharedPreferences.getString("HIDE_NO_PWD_CONFIRM", null);
                                    } else {
                                        string = null;
                                    }
                                    targetParams.put("buynow_hide_pwd_confirm", string);
                                    targetParams.put("buynow_prefetch_query_start", Long.valueOf(jCurrentTimeMillis));
                                    targetParams.put("buynow_prefetch_query_end", Long.valueOf(System.currentTimeMillis()));
                                    targetParams.put("system_navigation_bar_height", Integer.valueOf(ScreenUtils.getNavigationBarBackgroundHeight(null)));
                                }
                            }
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final void prefetchBuyNowOnLiveRoom(C0OP6 c0op6, PrefetchExtraParams extraParams, BuyNowPrefetchType type) {
                        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                        Intrinsics.checkNotNullParameter(type, "type");
                        BuyNowPrefetcher.LJFF(c0op6, extraParams, type);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final String getUltimateBuyRequestForSingle(Uri uri, int i, int i2, String str) {
                        IECBuyNowService buyNowService;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        UltimateBuyOrderExParams ultimateBuyOrderExParamsLIZ = UltimateBuyOrderSchemaParser.LIZ(uri);
                        C349500DgH c349500DgH = new C349500DgH(uri);
                        List<Integer> list = C349680DgZ.LIZ;
                        if (C349680DgZ.LIZ(i, c349500DgH.LIZJ, c349500DgH.LIZIZ)) {
                            C349630DgU.LIZJ(c349500DgH.LJIILJJIL, true, true);
                            Map<String, Object> mapLIZ = c349500DgH.LIZ();
                            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                            if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
                                return IECBuyNowService.DefaultImpls.getUltimateRequestForDiff$default(buyNowService, null, null, new UltimateBuyParams(ultimateBuyOrderExParamsLIZ, mapLIZ, i, i2, c349500DgH.LJIILJJIL, 0), new UltimateBuyStyleParams(C349630DgU.LIZ(c349500DgH.LJIILJJIL), Float.valueOf(c349500DgH.LJIILJJIL.getMaskAlpha())), str, 1, null);
                            }
                            return null;
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final String prefetchUltimateBuy(Uri uri, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams styleParams, String str) {
                        C350400Dhj c350400Dhj;
                        Intrinsics.checkNotNullParameter(ultimateBuyParams, "ultimateBuyParams");
                        Intrinsics.checkNotNullParameter(styleParams, "styleParams");
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            ultimateBuyParams.getSkuParams();
                            BuyNowStarter buyNowStarterLIZ = C349730Dge.LIZ(uri, null, string, ultimateBuyParams, styleParams, new C349770Dgi(null, null, null, null), str, false);
                            if (ECSettingKeys.getPDP_PRELOAD_USE_PITAYA()) {
                                Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
                                C350220DhR c350220DhR = buyNowStarterLIZ.l;
                                if (c350220DhR != null) {
                                    c350400Dhj = c350220DhR.d;
                                } else {
                                    c350400Dhj = null;
                                }
                                if (!UltimateBuyCacheHelper.LIZ(c350400Dhj)) {
                                    BuyNowLog.LIZLLL("BuyNowPrefetchPitayaJudger", "resp cache is NOT valid");
                                    return GsonProtectorUtils.toJson(GsonHelper.get(), buyNowStarterLIZ.LJIJ(currentActivity, true, true));
                                }
                                BuyNowLog.LIZLLL("BuyNowPrefetchPitayaJudger", "resp cache is valid");
                            } else {
                                BuyNowLog.LIZLLL("BuyNowPrefetchPitayaJudger", "Old Prefetch Chain");
                                return GsonProtectorUtils.toJson(GsonHelper.get(), buyNowStarterLIZ.LJIJ(currentActivity, true, true));
                            }
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final String getUltimateRequestForDiff(Uri uri, FragmentManager fragmentManager, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams styleParams, String str) {
                        Intrinsics.checkNotNullParameter(ultimateBuyParams, "ultimateBuyParams");
                        Intrinsics.checkNotNullParameter(styleParams, "styleParams");
                        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            return null;
                        }
                        ultimateBuyParams.getSkuParams();
                        return GsonProtectorUtils.toJson(GsonHelper.get(), C349730Dge.LIZ(uri, null, "forDiff", ultimateBuyParams, styleParams, new C349770Dgi(null, null, null, null), str, true).LJIJ(currentActivity, true, false));
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECBuyNowService
                    public final String showUltimateBuyNowPanel(Uri uri, FragmentManager fragmentManager, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams styleParams, String str, Object obj, Function1<? super String, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12, Function1<? super SkuProductDetailInfo, Unit> function13) {
                        Intrinsics.checkNotNullParameter(ultimateBuyParams, "ultimateBuyParams");
                        Intrinsics.checkNotNullParameter(styleParams, "styleParams");
                        Disposable disposableSubscribe = Completable.fromAction(new AActionS573S0100000_7(ultimateBuyParams, 12)).subscribeOn(Schedulers.io()).subscribe();
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        C325090Ci0.LIZIZ(disposableSubscribe);
                        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                        ISkuLiveService iSkuLiveService = null;
                        if (currentActivity != null) {
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            C349650DgW c349650DgWLIZ = LIZ();
                            ultimateBuyParams.getSkuParams();
                            if (obj instanceof ISkuLiveService) {
                                iSkuLiveService = (ISkuLiveService) obj;
                            }
                            C349730Dge.LIZ(uri, c349650DgWLIZ, string, ultimateBuyParams, styleParams, new C349770Dgi(iSkuLiveService, function1, function12, function13), str, false).LJIJI(currentActivity);
                            return string;
                        }
                        BuyNowLog.LIZLLL("BuyNowService", "showSkuBuyNowPanel, current activity 为null");
                        return null;
                    }
                };
                Preconditions.checkNotNullFromProvides(iECBuyNowService);
                return iECBuyNowService;
            }

            {
                this.LIZ = c343360DRj;
            }
        });
        this.LJII = C548560LWp.LIZ(new InterfaceC343630DSk<IECCartService>(c343340DRh) { // from class: X.0DSa
            public final C343340DRh LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                IECCartService iECCartService = new IECCartService() { // from class: X.0DzM
                    {
                        ECRouterManager.INSTANCE.addRouter(new NewNativeCartRouter());
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECCartService
                    public final Fragment getCartFragmentInstance(Context context, Map<String, String> params) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(params, "params");
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        return new NewCartStarter(string).LIZJ(context, params);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECCartService
                    public final Pair<Boolean, String> LIZ(Context context, JSONObject params) {
                        List<String> listSplit$default;
                        Serializable serializable;
                        DialogFragment dialogFragment;
                        CartHybridDialogPrams cartHybridDialogPrams;
                        List listSplit$default2;
                        String str;
                        int iIntValue;
                        Integer intOrNull;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(params, "params");
                        CartHybridDialogPrams cartHybridDialogPrams2 = new CartHybridDialogPrams(null, 73, C357840Dtj.LIZIZ(75), true, "1711276032", false, null, false, null, null, null);
                        if (params.has("schema")) {
                            cartHybridDialogPrams2.setSchema(params.optString("schema"));
                        }
                        Map mapLIZIZ = C346300Db7.LIZIZ(cartHybridDialogPrams2.getSchema());
                        if (mapLIZIZ.containsKey("height_percent")) {
                            String str2 = (String) mapLIZIZ.get("height_percent");
                            if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                                iIntValue = intOrNull.intValue();
                            } else {
                                iIntValue = 73;
                            }
                            cartHybridDialogPrams2.setHeightPercent(iIntValue);
                        }
                        if (params.has("heightPercent")) {
                            cartHybridDialogPrams2.setHeightPercent(params.optInt("heightPercent", 73));
                        }
                        if (params.has("bottomOffset")) {
                            cartHybridDialogPrams2.setBottomOffset(params.optInt("bottomOffset", C357840Dtj.LIZIZ(75)));
                        }
                        if (params.has("hasMask")) {
                            cartHybridDialogPrams2.setHasMask(params.optBoolean("hasMask", true));
                        }
                        if (params.has("maskColor")) {
                            cartHybridDialogPrams2.setMaskColor(params.optString("maskColor"));
                        }
                        if (params.has("maskClickDisable")) {
                            cartHybridDialogPrams2.setMaskClickDisable(params.optBoolean("maskClickDisable", false));
                        }
                        if (params.has("type")) {
                            cartHybridDialogPrams2.setType(params.optString("type"));
                        }
                        if (params.has("enablePullUp")) {
                            cartHybridDialogPrams2.setEnablePullUp(params.optBoolean("enablePullUp", false));
                        }
                        if (params.has("closeTriggerEvent")) {
                            cartHybridDialogPrams2.setCloseTriggerEvent(params.optString("closeTriggerEvent"));
                        }
                        if (params.has("closeTriggerParams")) {
                            cartHybridDialogPrams2.setCloseTriggerParams(params.optJSONObject("closeTriggerParams"));
                        }
                        if (params.has("popupCode")) {
                            cartHybridDialogPrams2.setPopupCode(params.optString("popupCode"));
                        }
                        if (Intrinsics.areEqual(params.optString("state"), "open")) {
                            String schema = cartHybridDialogPrams2.getSchema();
                            if (schema != null && schema.length() != 0) {
                                CartHybridDialogFragment.Companion.getClass();
                                Activity activity = PluginHelper.getActivity(context);
                                if (activity instanceof FragmentActivity) {
                                    FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                    CartHybridDialogFragment cartHybridDialogFragment = new CartHybridDialogFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putSerializable("params", cartHybridDialogPrams2);
                                    cartHybridDialogFragment.setArguments(bundle);
                                    String popupCode = cartHybridDialogPrams2.getPopupCode();
                                    if (popupCode != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) popupCode, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default2)) != null && str.length() != 0) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("CartHybridDialogFragment");
                                        sb.append(str);
                                        cartHybridDialogFragment.show(supportFragmentManager, StringBuilderCache.release(sb));
                                        return new Pair<>(Boolean.TRUE, null);
                                    }
                                    return new Pair<>(Boolean.FALSE, "popupCode is null or empty");
                                }
                                return new Pair<>(Boolean.FALSE, "context is null");
                            }
                            return new Pair<>(Boolean.FALSE, "schema is null");
                        }
                        CartHybridDialogFragment.Companion.getClass();
                        Activity activity2 = PluginHelper.getActivity(context);
                        if (activity2 instanceof FragmentActivity) {
                            FragmentManager supportFragmentManager2 = ((FragmentActivity) activity2).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                            String popupCode2 = cartHybridDialogPrams2.getPopupCode();
                            if (popupCode2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) popupCode2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                                for (String str3 : listSplit$default) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("CartHybridDialogFragment");
                                    sb2.append(str3);
                                    Fragment fragmentFindFragmentByTag = supportFragmentManager2.findFragmentByTag(StringBuilderCache.release(sb2));
                                    if (fragmentFindFragmentByTag != null) {
                                        Bundle arguments = fragmentFindFragmentByTag.getArguments();
                                        if (arguments != null) {
                                            serializable = arguments.getSerializable("params");
                                        } else {
                                            serializable = null;
                                        }
                                        if ((serializable instanceof CartHybridDialogPrams) && (cartHybridDialogPrams = (CartHybridDialogPrams) serializable) != null) {
                                            String closeTriggerEvent = cartHybridDialogPrams.getCloseTriggerEvent();
                                            JSONObject closeTriggerParams = cartHybridDialogPrams.getCloseTriggerParams();
                                            if (closeTriggerEvent != null && closeTriggerParams != null) {
                                                ECLiveHybridUtil.enqueueEvent(closeTriggerEvent, closeTriggerParams);
                                            }
                                        }
                                        if ((fragmentFindFragmentByTag instanceof CartHybridDialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                                            dialogFragment.dismissAllowingStateLoss();
                                        }
                                    } else {
                                        return new Pair<>(Boolean.FALSE, "target fragment not find");
                                    }
                                }
                            }
                            return new Pair<>(Boolean.TRUE, null);
                        }
                        return new Pair<>(Boolean.FALSE, "context is null");
                    }
                };
                Preconditions.checkNotNullFromProvides(iECCartService);
                return iECCartService;
            }

            {
                this.LIZ = c343340DRh;
            }
        });
        this.LJIIIIZZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC357400Dt1>(c343370DRk) { // from class: X.0DSc
            public final C343370DRk LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC357400Dt1 interfaceC357400Dt1 = new InterfaceC357400Dt1() { // from class: X.0DsT
                    @Override // X.InterfaceC357400Dt1
                    public final CollectYataFragment LIZ(Context context, Map params) throws JSONException {
                        Bundle arguments;
                        String strTakeIfNotEmpty;
                        String strTakeIfNotEmpty2;
                        String strTakeIfNotEmpty3;
                        String strTakeIfNotEmpty4;
                        String strTakeIfNotEmpty5;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(params, "params");
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        C357240Dsl c357240Dsl = new C357240Dsl(string);
                        LinkedHashMap linkedHashMap = (LinkedHashMap) params;
                        String str = (String) linkedHashMap.get("sec_uid");
                        if (str != null && AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                            c357240Dsl.LIZIZ = str;
                        }
                        String str2 = (String) linkedHashMap.get("uid");
                        if (str2 != null && (strTakeIfNotEmpty5 = StringUtilsKt.takeIfNotEmpty(str2)) != null) {
                            c357240Dsl.LIZJ = strTakeIfNotEmpty5;
                        }
                        String str3 = (String) linkedHashMap.get("ecom_scene_id");
                        if (str3 != null && (strTakeIfNotEmpty4 = StringUtilsKt.takeIfNotEmpty(str3)) != null) {
                            c357240Dsl.LIZLLL = strTakeIfNotEmpty4;
                        }
                        String str4 = (String) linkedHashMap.get("previous_page");
                        if (str4 != null && (strTakeIfNotEmpty3 = StringUtilsKt.takeIfNotEmpty(str4)) != null) {
                            c357240Dsl.LJFF = strTakeIfNotEmpty3;
                        }
                        if (c357240Dsl.LJFF.length() == 0) {
                            c357240Dsl.LJFF = "personal_homepage";
                        }
                        String str5 = (String) linkedHashMap.get("uid");
                        if (str5 != null && (strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(str5)) != null) {
                            c357240Dsl.LJI = strTakeIfNotEmpty2;
                        }
                        c357240Dsl.LJII = Intrinsics.areEqual(linkedHashMap.get("is_from_personal"), ProfileManager.VERSION);
                        String str6 = (String) linkedHashMap.get("collect_experiment_value");
                        if (str6 != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str6)) != null) {
                            c357240Dsl.LJIIIIZZ = Integer.parseInt(strTakeIfNotEmpty);
                        }
                        CollectParams collectParams = new CollectParams(c357240Dsl.LIZIZ, c357240Dsl.LIZJ, c357240Dsl.LJI, c357240Dsl.LIZLLL, c357240Dsl.LJ, c357240Dsl.LJFF, c357240Dsl.LJII, c357240Dsl.LIZ, c357240Dsl.LJIIIIZZ);
                        C357050DsS c357050DsS = new C357050DsS(collectParams);
                        String string2 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        C357050DsS.LJII.put(string2, c357050DsS);
                        collectParams.setMonitorId(string2);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                        jSONObject.put("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
                        jSONObject.put("page_name", "collect_list_page");
                        jSONObject.put("previous_page", collectParams.getPreviousPage());
                        String session_id = collectParams.getSession_id();
                        String str7 = "";
                        if (session_id == null) {
                            session_id = "";
                        }
                        jSONObject.put("session_id", session_id);
                        CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor = new CollectYataFirstScreenDurationMonitor(collectParams.getMonitorId(), C280700Asb.LIZ(jSONObject));
                        c357050DsS.LIZJ = collectYataFirstScreenDurationMonitor;
                        CollectYataFirstScreenDurationMonitor.LIZ(collectYataFirstScreenDurationMonitor, CollectYataFirstScreenPoint.START);
                        String monitorId = collectParams.getMonitorId();
                        if (monitorId != null) {
                            str7 = monitorId;
                        }
                        JSONObject baseParams = C280700Asb.LIZ(jSONObject);
                        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
                        C352090DkS c352090DkS = new C352090DkS(baseParams);
                        C352090DkS.LIZIZ.put(str7, c352090DkS);
                        c357050DsS.LIZLLL = c352090DkS;
                        c357050DsS.LJ = new CollectYataFpsMonitor(collectParams, C280700Asb.LIZ(jSONObject));
                        CommerceMonitorManager.INSTANCE.createAndReportMonitor(MonitorScenes.EC_PERF_PAGE_START_COLLECT, null, c357050DsS.LIZ(), null);
                        CollectYataFragment collectYataFragment = new CollectYataFragment();
                        if (collectYataFragment.getArguments() == null) {
                            arguments = new Bundle();
                        } else {
                            arguments = collectYataFragment.getArguments();
                        }
                        collectYataFragment.setArguments(arguments);
                        Bundle arguments2 = collectYataFragment.getArguments();
                        if (arguments2 != null) {
                            arguments2.putSerializable("collect_params", collectParams);
                        }
                        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                        if (applicationContext != null) {
                            CollectYataTemplateManager.LIZIZ(applicationContext);
                        }
                        return collectYataFragment;
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC357400Dt1);
                return interfaceC357400Dt1;
            }

            {
                this.LIZ = c343370DRk;
            }
        });
        this.LJIIIZ = C548560LWp.LIZ(new InterfaceC343630DSk<IECOrderListService>(c343420DRp) { // from class: X.0DSi
            public final C343420DRp LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                IECOrderListService iECOrderListService = new IECOrderListService() { // from class: X.0Dzs
                    {
                        ECRouterManager eCRouterManager = ECRouterManager.INSTANCE;
                        eCRouterManager.addRouter(new NativeOrderListRouter());
                        eCRouterManager.addRouter(new NativeOrderSearchResultRouter());
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECOrderListService
                    public final Fragment getOrderListFragment() {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        OrderListParams orderListParams = new OrderListParams();
                        orderListParams.setTabId(0);
                        orderListParams.setSourceBtmToken(null);
                        orderListParams.setSchemaParamsMap(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("hide_guess_you_like", "0"), TuplesKt.to("technology", "native"), TuplesKt.to("is_new_entry_from_mall", ProfileManager.VERSION)));
                        return OrderListFragment.Companion.LIZ(orderListParams, string, null);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECOrderListService
                    public final void LIZ(final Map map, final Function1 schemaProcessor, final C02UZ resultCallBack) {
                        Object obj;
                        Intrinsics.checkNotNullParameter(schemaProcessor, "schemaProcessor");
                        Intrinsics.checkNotNullParameter(resultCallBack, "resultCallBack");
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        OrderListPreloadController.LIZ = true;
                        if (OrderListPreloadController.LIZIZ) {
                            OrderListPreloadResultCode orderListPreloadResultCode = OrderListPreloadResultCode.ALREADY_REQUESTING;
                            resultCallBack.onResult(false, orderListPreloadResultCode.getCode(), orderListPreloadResultCode.getMsg());
                            OrderListPreloadController.LJII = Integer.valueOf(orderListPreloadResultCode.getCode());
                            OrderListPreloadController.LJIIJ = System.currentTimeMillis() - jCurrentTimeMillis;
                            return;
                        }
                        if (OrderListPreloadController.LIZJ > 0) {
                            OrderListPreloadResultCode orderListPreloadResultCode2 = OrderListPreloadResultCode.ALREADY_IN_ORDER_LIST;
                            resultCallBack.onResult(false, orderListPreloadResultCode2.getCode(), orderListPreloadResultCode2.getMsg());
                            OrderListPreloadController.LJII = Integer.valueOf(orderListPreloadResultCode2.getCode());
                            OrderListPreloadController.LJIIJ = System.currentTimeMillis() - jCurrentTimeMillis;
                            return;
                        }
                        if (map != null) {
                            obj = map.get("enter_from");
                        } else {
                            obj = null;
                        }
                        if (String.valueOf(obj).length() == 0) {
                            OrderListPreloadResultCode orderListPreloadResultCode3 = OrderListPreloadResultCode.INVALID_ENTER_FROM;
                            resultCallBack.onResult(false, orderListPreloadResultCode3.getCode(), orderListPreloadResultCode3.getMsg());
                            OrderListPreloadController.LJII = Integer.valueOf(orderListPreloadResultCode3.getCode());
                            OrderListPreloadController.LJIIJ = System.currentTimeMillis() - jCurrentTimeMillis;
                            return;
                        }
                        OrderListPreloadController.LIZIZ = true;
                        final long jCurrentTimeMillis2 = System.currentTimeMillis();
                        OrderCommonApi.LIZ.getClass();
                        ((OrderCommonApi) ECNetworkService.INSTANCE.create("https://ec.ecombdapi.com/", OrderCommonApi.class)).getOrderListSchema(map).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<OrderListGetSchemaResponse, Unit>() { // from class: com.bytedance.android.shopping.orderlist.common.service.OrderListService$doOrderListPreload$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(OrderListGetSchemaResponse orderListGetSchemaResponse) {
                                String str;
                                Function1<String, String> function1 = schemaProcessor;
                                Map<String, String> data = orderListGetSchemaResponse.getData();
                                if (data == null || (str = data.get("schema")) == null) {
                                    str = "";
                                }
                                final String strInvoke = function1.invoke(str);
                                if (strInvoke.length() == 0) {
                                    InterfaceC361720Dzz interfaceC361720Dzz = resultCallBack;
                                    OrderListPreloadResultCode orderListPreloadResultCode4 = OrderListPreloadResultCode.SCHEMA_PROCESSOR_INVALID;
                                    interfaceC361720Dzz.onResult(false, orderListPreloadResultCode4.getCode(), orderListPreloadResultCode4.getMsg());
                                    OrderListPreloadController.LJII = Integer.valueOf(orderListPreloadResultCode4.getCode());
                                    OrderListPreloadController.LJIIJ = System.currentTimeMillis() - jCurrentTimeMillis;
                                    OrderListPreloadController.LIZIZ = false;
                                } else {
                                    OrderListPreloadController.LJIIIIZZ = System.currentTimeMillis() - jCurrentTimeMillis2;
                                    Uri schema = Uri.parse(strInvoke);
                                    Intrinsics.checkNotNull(schema);
                                    Intrinsics.checkNotNullParameter(schema, "schema");
                                    OrderListPreloadController.LJFF = schema;
                                    if (OrderListPreloadController.LIZIZ(schema, null)) {
                                        InterfaceC361720Dzz interfaceC361720Dzz2 = resultCallBack;
                                        OrderListPreloadResultCode orderListPreloadResultCode5 = OrderListPreloadResultCode.EXIST_VALID_PRELOAD_RESPONSE;
                                        interfaceC361720Dzz2.onResult(false, orderListPreloadResultCode5.getCode(), orderListPreloadResultCode5.getMsg());
                                        OrderListPreloadController.LJII = Integer.valueOf(orderListPreloadResultCode5.getCode());
                                        OrderListPreloadController.LJIIJ = System.currentTimeMillis() - jCurrentTimeMillis;
                                        OrderListPreloadController.LIZIZ = false;
                                    } else {
                                        OrderListPreloadController.LJI = map;
                                        OrderListParams orderListParamsLIZ = OrderListStarter.Companion.LIZ(schema);
                                        String string = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        OrderListPreloadController.LJ = string;
                                        OrderCommonYataRequest orderCommonYataRequest = new OrderCommonYataRequest(C361660Dzt.LIZ(orderListParamsLIZ, null, string, null, Boolean.TRUE, C337620D5h.LJI(Integer.valueOf(orderListParamsLIZ.getTabId()))), null, "");
                                        final long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        Observable observableSubscribeOn = OrderCommonRepository.LIZ(null, orderCommonYataRequest).subscribeOn(Schedulers.newThread());
                                        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                                        Observable observableObserveOn = OrderCommonRepository.LIZJ(observableSubscribeOn, null, null, null).observeOn(AndroidSchedulers.mainThread());
                                        final Map<String, String> map2 = map;
                                        final InterfaceC361720Dzz interfaceC361720Dzz3 = resultCallBack;
                                        final long j = jCurrentTimeMillis;
                                        observableObserveOn.subscribe(new AConsumerS95S0100000_7((Function1) new Function1<DownLinkDataResponse, Unit>() { // from class: com.bytedance.android.shopping.orderlist.common.service.OrderListService$doOrderListPreload$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(DownLinkDataResponse downLinkDataResponse) {
                                                DownLinkDataResponse downLinkDataResponse2 = downLinkDataResponse;
                                                OrderListPreloadController.LJIIIZ = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                Map<String, String> map3 = map2;
                                                if (map3 != null) {
                                                    map3.get("enter_from");
                                                }
                                                OrderListPreloadController.LIZLLL = new C361700Dzx(ECUserService.INSTANCE.getCurrentUserId(), strInvoke, System.currentTimeMillis(), downLinkDataResponse2);
                                                InterfaceC361720Dzz interfaceC361720Dzz4 = interfaceC361720Dzz3;
                                                OrderListPreloadResultCode orderListPreloadResultCode6 = OrderListPreloadResultCode.SUCCESS;
                                                interfaceC361720Dzz4.onResult(true, orderListPreloadResultCode6.getCode(), orderListPreloadResultCode6.getMsg());
                                                OrderListPreloadController.LJIIIZ = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                OrderListPreloadController.LJIIJ = System.currentTimeMillis() - j;
                                                return Unit.INSTANCE;
                                            }
                                        }, 86), new AConsumerS95S0100000_7((Function1) new ALambdaS6S0100200_7(resultCallBack, jCurrentTimeMillis3, jCurrentTimeMillis, 0), 86));
                                        OrderListPreloadController.LIZIZ = false;
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }, 86), new AConsumerS95S0100000_7((Function1) new ALambdaS36S0100100_7(resultCallBack, jCurrentTimeMillis, 12), 86));
                    }
                };
                Preconditions.checkNotNullFromProvides(iECOrderListService);
                return iECOrderListService;
            }

            {
                this.LIZ = c343420DRp;
            }
        });
        this.LJIIJ = C548560LWp.LIZ(new InterfaceC343630DSk<IECSkuYataService>(c343430DRq) { // from class: X.0DSj
            public final C343430DRq LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                IECSkuYataService iECSkuYataService = new IECSkuYataService() { // from class: X.0DgR
                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final C0D1J LIZJ(String url) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        return new C0D1J(url);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final String diffSkuByParams(SkuParams skuParams) {
                        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
                        return ECHybridGsonUtilKt.toJSONString(new SkuYataExParamsComposer(skuParams, "forDiff", null, null).LIZJ());
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final boolean LIZLLL(String bizIdentifier) {
                        Intrinsics.checkNotNullParameter(bizIdentifier, "bizIdentifier");
                        if (Intrinsics.areEqual("foodtakeout", bizIdentifier)) {
                            return true;
                        }
                        List<String> listLIZ = ECSettingKeys.getIES_EC_SKU_FORCE_SWITCH_YATA().LIZ();
                        if (listLIZ != null && listLIZ.contains(bizIdentifier)) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final String diffSkuByUri(Uri uri) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Pair<SkuParams, SkuSchemaParams> pairLIZ = new SkuSchemaRouterHandler(uri, null).LIZ(null);
                        if (pairLIZ != null) {
                            SkuParams first = pairLIZ.getFirst();
                            SkuSchemaParams second = pairLIZ.getSecond();
                            if (first != null) {
                                new C348350DeQ(SkuAbilityType.SKU, first, false).LIZ();
                                if (second != null) {
                                    return ECHybridGsonUtilKt.toJSONString(new SkuYataExParamsComposer(first, "forDiff", second, null).LIZJ());
                                }
                                return "";
                            }
                            return "";
                        }
                        return "";
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final boolean enableSkuYataPanel(int i) {
                        SkuUltimateBuyDebugConfig skuUltimateBuyDebugConfig;
                        IDebugShoppingService iDebugShoppingServiceDebugShopping;
                        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                        if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                            skuUltimateBuyDebugConfig = iDebugShoppingServiceDebugShopping.getSkuUltimateBuyDebugConfig();
                        } else {
                            skuUltimateBuyDebugConfig = null;
                        }
                        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                        if (eCAppInfoService.isDebugOrLocalTest() && skuUltimateBuyDebugConfig != null && skuUltimateBuyDebugConfig.forceYataSku()) {
                            return true;
                        }
                        if ((!eCAppInfoService.isDebugOrLocalTest() || skuUltimateBuyDebugConfig == null || !skuUltimateBuyDebugConfig.forceOnlineSku()) && ECSettingKeys.getIESEC_ENABLE_YATA_SKU() == 1) {
                            Setting setting = Setting.INSTANCE;
                            Object obj = ExperimentEntityUtiilKt.setting("iesec_yata_sku_blacklist", List.class, new ArrayList(), setting.isSticky());
                            if (obj == null) {
                                Intrinsics.throwNpe();
                            }
                            if (!((List) obj).isEmpty()) {
                                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_yata_sku_blacklist", List.class, new ArrayList(), setting.isSticky());
                                if (obj2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                Iterator it = ((List) obj2).iterator();
                                while (it.hasNext()) {
                                    if (((Number) it.next()).intValue() == i) {
                                    }
                                }
                                return true;
                            }
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final String LIZIZ(SkuParams skuParams, int i) {
                        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
                        try {
                            return C349630DgU.LIZIZ(skuParams, i);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.inn1.se.ecs75", "gulbuyrefomul", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return null;
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final boolean checkUltimateBuyValidate(int i, int i2, int i3) {
                        return C349680DgZ.LIZ(i, i2, i3);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final void generateForUltimateSingleSkuParams(IOrderSchema orderSchema, UltimateBuySingleSkuParams ultimateBuySingleSkuParams, Function0<Unit> function0) {
                        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
                        Intrinsics.checkNotNullParameter(ultimateBuySingleSkuParams, "ultimateBuySingleSkuParams");
                        String queryParam = orderSchema.getQueryParam("ultimate_buy_ab");
                        if (queryParam == null) {
                            queryParam = "0";
                        }
                        if (C337620D5h.LJIILJJIL(queryParam, 0) > 0) {
                            orderSchema.setUltimateBuySingleSkuParams(ultimateBuySingleSkuParams);
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final String generateForUltimateSingleSkuParams(String url, UltimateBuySingleSkuParams ultimateBuySingleSkuParams, Function0<Unit> function0) throws JSONException {
                        String str;
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(ultimateBuySingleSkuParams, "ultimateBuySingleSkuParams");
                        try {
                            Uri uri = Uri.parse(url);
                            String queryParameter = uri.getQueryParameter("ultimate_buy_ab");
                            if (queryParameter == null) {
                                queryParameter = "0";
                            }
                            if (C337620D5h.LJIILJJIL(queryParameter, 0) > 0) {
                                String[] defaultSpecIds = ultimateBuySingleSkuParams.getDefaultSpecIds();
                                Long defaultCount = ultimateBuySingleSkuParams.getDefaultCount();
                                String liveProductRawData = ultimateBuySingleSkuParams.getLiveProductRawData();
                                List<PromotionBenefitLabel> benefitLabels = ultimateBuySingleSkuParams.getBenefitLabels();
                                ArrayList arrayList = null;
                                if (benefitLabels != null) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj : benefitLabels) {
                                        Map<String, String> extra = ((PromotionBenefitLabel) obj).getExtra();
                                        if (extra != null) {
                                            str = extra.get("pass_through");
                                        } else {
                                            str = null;
                                        }
                                        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                            arrayList2.add(obj);
                                        }
                                    }
                                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                    Iterator it = arrayList2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((PromotionBenefitLabel) it.next()).createClone());
                                    }
                                }
                                JSONObject jSONObject = new JSONObject();
                                if (defaultSpecIds != null) {
                                    jSONObject.put("default_spec_id", GsonUtil.toJson(defaultSpecIds));
                                }
                                if (defaultCount != null) {
                                    jSONObject.put("default_count", String.valueOf(defaultCount.longValue()));
                                }
                                jSONObject.put("scene_type", ultimateBuySingleSkuParams.getSceneType());
                                jSONObject.put("action_type", ProfileManager.VERSION);
                                if (liveProductRawData != null) {
                                    jSONObject.put("live_product_raw_data", liveProductRawData);
                                }
                                if (arrayList != null) {
                                    jSONObject.put("coupon_tags", C337620D5h.LJIJJ(arrayList));
                                }
                                String detailUrl = ultimateBuySingleSkuParams.getDetailUrl();
                                if (detailUrl != null) {
                                    jSONObject.put("detail_url", detailUrl);
                                }
                                Boolean disableServerSpecsDefaultSelect = ultimateBuySingleSkuParams.getDisableServerSpecsDefaultSelect();
                                if (disableServerSpecsDefaultSelect != null) {
                                    jSONObject.put("disable_server_specs_default_select", String.valueOf(disableServerSpecsDefaultSelect.booleanValue()));
                                }
                                String enterFrom = ultimateBuySingleSkuParams.getEnterFrom();
                                if (enterFrom != null) {
                                    jSONObject.put("enter_from", enterFrom);
                                }
                                String eventSessionId = ultimateBuySingleSkuParams.getEventSessionId();
                                if (eventSessionId != null) {
                                    jSONObject.put("event_session_id", eventSessionId);
                                }
                                Float maskAlpha = ultimateBuySingleSkuParams.getMaskAlpha();
                                if (maskAlpha != null) {
                                    jSONObject.put("mask_alpha", String.valueOf(maskAlpha.floatValue()));
                                }
                                jSONObject.put("promotion_id", ultimateBuySingleSkuParams.getPromotionId());
                                ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                                Intrinsics.checkNotNull(uri);
                                Uri uriReplaceOrAppendParameter = eCUrlUtil.replaceOrAppendParameter(uri, "sku_params_ultimate", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                String string = uriReplaceOrAppendParameter.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                return string;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.ult.ult3", "gefoulsinskup", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                            Lazy lazy = SkuCommonLog.LIZ;
                            SkuCommonLog.LIZJ("UltimateBuySingleSkuParamsGenerator", O.C("url error:", e.getMessage()));
                        }
                        return url;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final void handleSkuSchemaRouter(Context context, Uri uri, boolean z, ISkuStandardCallBack iSkuStandardCallBack) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        new SkuSchemaRouterHandler(uri, iSkuStandardCallBack).LIZJ(context, z);
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final void LJ(Uri uri, ISkuStandardCallBack iSkuStandardCallBack, String str, boolean z) {
                        IECBuyNowService buyNowService;
                        IChainMonitor currentChainMonitor;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null && (currentChainMonitor = buyNowService.getCurrentChainMonitor()) != null) {
                            IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.PARSE_SCHEMA_START, null, 2, null);
                        }
                        new C349590DgQ(uri, iSkuStandardCallBack, str, z).LIZ();
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final boolean showUltimateBuyPanelSingleSku(FragmentManager fragmentManager, Uri uri, int i, int i2, String str) {
                        IChainMonitor currentChainMonitor;
                        IECBuyNowService buyNowService;
                        IECBuyNowService buyNowService2;
                        IECLocalService eCLocalService;
                        IDebugShoppingService iDebugShoppingServiceDebugShopping;
                        SkuUltimateBuyDebugConfig skuUltimateBuyDebugConfig;
                        int ultimateType = i;
                        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null && (skuUltimateBuyDebugConfig = iDebugShoppingServiceDebugShopping.getSkuUltimateBuyDebugConfig()) != null) {
                            ultimateType = skuUltimateBuyDebugConfig.getUltimateType(ultimateType);
                        }
                        ECSdk eCSdk = ECSdk.INSTANCE;
                        IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                        if (iEShoppingService != null && (buyNowService2 = iEShoppingService.getBuyNowService()) != null) {
                            currentChainMonitor = buyNowService2.getCurrentChainMonitor();
                        } else {
                            currentChainMonitor = null;
                        }
                        if (currentChainMonitor != null) {
                            IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.SKU_PARAM_START, null, 2, null);
                        }
                        UltimateBuyOrderExParams ultimateBuyOrderExParamsLIZ = UltimateBuyOrderSchemaParser.LIZ(uri);
                        C349500DgH c349500DgH = new C349500DgH(uri);
                        List<Integer> list = C349680DgZ.LIZ;
                        if (C349680DgZ.LIZ(ultimateType, c349500DgH.LIZJ, c349500DgH.LIZIZ)) {
                            C349630DgU.LIZJ(c349500DgH.LJIILJJIL, true, true);
                            Map<String, Object> mapLIZ = c349500DgH.LIZ();
                            if (currentChainMonitor != null) {
                                IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.SKU_PARAM_END, null, 2, null);
                            }
                            IEShoppingService iEShoppingService2 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                            if (iEShoppingService2 != null && (buyNowService = iEShoppingService2.getBuyNowService()) != null) {
                                if (IECBuyNowService.DefaultImpls.showUltimateBuyNowPanel$default(buyNowService, null, fragmentManager, new UltimateBuyParams(ultimateBuyOrderExParamsLIZ, mapLIZ, ultimateType, i2, c349500DgH.LJIILJJIL, 0), new UltimateBuyStyleParams(C349630DgU.LIZ(c349500DgH.LJIILJJIL), Float.valueOf(c349500DgH.LJIILJJIL.getMaskAlpha())), str, null, null, null, null, 1, null) != null) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        if (currentChainMonitor != null) {
                            IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.PARSE_SCHEMA_END, null, 2, null);
                            return false;
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final boolean showUltimateBuyPanelSingleSku(FragmentManager fragmentManager, IOrderSchema orderSchema, int i, int i2, String str) {
                        IChainMonitor currentChainMonitor;
                        IECBuyNowService buyNowService;
                        IECBuyNowService buyNowService2;
                        IECLocalService eCLocalService;
                        IDebugShoppingService iDebugShoppingServiceDebugShopping;
                        SkuUltimateBuyDebugConfig skuUltimateBuyDebugConfig;
                        int ultimateType = i;
                        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
                        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
                        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null && (skuUltimateBuyDebugConfig = iDebugShoppingServiceDebugShopping.getSkuUltimateBuyDebugConfig()) != null) {
                            ultimateType = skuUltimateBuyDebugConfig.getUltimateType(ultimateType);
                        }
                        ECSdk eCSdk = ECSdk.INSTANCE;
                        IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                        if (iEShoppingService != null && (buyNowService2 = iEShoppingService.getBuyNowService()) != null) {
                            currentChainMonitor = buyNowService2.getCurrentChainMonitor();
                        } else {
                            currentChainMonitor = null;
                        }
                        if (currentChainMonitor != null) {
                            IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.PARSE_SCHEMA_START, null, 2, null);
                        }
                        UltimateBuySingleSkuParams ultimateBuySingleSkuParams = orderSchema.getUltimateBuySingleSkuParams();
                        if (ultimateBuySingleSkuParams != null) {
                            UltimateBuyOrderExParams ultimateBuyOrderExParamsLIZIZ = UltimateBuyOrderSchemaParser.LIZIZ(orderSchema);
                            C349610DgS c349610DgS = new C349610DgS(orderSchema, ultimateBuySingleSkuParams);
                            List<Integer> list = C349680DgZ.LIZ;
                            if (C349680DgZ.LIZ(ultimateType, c349610DgS.LJFF, c349610DgS.LJ)) {
                                C349630DgU.LIZJ(c349610DgS.LJIIIZ, true, true);
                                Map<String, Object> mapLIZ = c349610DgS.LIZ();
                                if (currentChainMonitor != null) {
                                    IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.PARSE_SCHEMA_END, null, 2, null);
                                }
                                IEShoppingService iEShoppingService2 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                                if (iEShoppingService2 != null && (buyNowService = iEShoppingService2.getBuyNowService()) != null) {
                                    if (IECBuyNowService.DefaultImpls.showUltimateBuyNowPanel$default(buyNowService, null, fragmentManager, new UltimateBuyParams(ultimateBuyOrderExParamsLIZIZ, mapLIZ, ultimateType, i2, c349610DgS.LJIIIZ, 0), new UltimateBuyStyleParams(C349630DgU.LIZ(c349610DgS.LJIIIZ), Float.valueOf(c349610DgS.LJIIIZ.getMaskAlpha())), str, null, null, null, null, 1, null) != null) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            if (currentChainMonitor != null) {
                                IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.PARSE_SCHEMA_END, null, 2, null);
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object showUltimateBuyPanelMultiSku(androidx.fragment.app.FragmentManager r23, final com.bytedance.android.ec.model.sku.SkuParams r24, com.bytedance.android.btm.api.model.IBtmModel r25, java.lang.Object r26, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.sku.SkuShowAndDismissState, kotlin.Unit> r28, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.sku.SkuProductDetailInfo, kotlin.Unit> r29, int r30) {
                        /*
                            Method dump skipped, instructions count: 318
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C349600DgR.showUltimateBuyPanelMultiSku(androidx.fragment.app.FragmentManager, com.bytedance.android.ec.model.sku.SkuParams, com.bytedance.android.btm.api.model.IBtmModel, java.lang.Object, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, int):java.lang.Object");
                    }

                    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.android.shopping.sku.inner.container.SkuYataFragment] */
                    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Dgd] */
                    @Override // com.bytedance.android.shopping.data.api.IECSkuYataService
                    public final C349720Dgd LIZ(FragmentManager fragmentManager, SkuParams skuParams, IBtmModel iBtmModel, ISkuLiveService iSkuLiveService, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, SkuSchemaModel skuSchemaModel, Function0 function0) throws JSONException {
                        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
                        final C349620DgT c349620DgT = new C349620DgT(fragmentManager, skuParams, iBtmModel, iSkuLiveService, function2, function1, function12, function13, function14, function15, skuSchemaModel, function0);
                        if (c349620DgT.LIZ == null) {
                            return null;
                        }
                        SkuAbilityType skuAbilityType = SkuAbilityType.SKU;
                        C349900Dgv.LIZ(skuAbilityType, c349620DgT.LIZIZ, false);
                        C349920Dgx c349920DgxLIZIZ = C349900Dgv.LIZIZ(c349620DgT.LIZIZ.getMonitorId());
                        if (c349920DgxLIZIZ != null) {
                            if (c349920DgxLIZIZ.LJIIIIZZ != null) {
                                SkuYataOpenSkuChain.LIZIZ();
                            }
                            SkuYataPageShowChain skuYataPageShowChain = c349920DgxLIZIZ.LJII;
                            if (skuYataPageShowChain != null) {
                                skuYataPageShowChain.LIZ();
                            }
                        }
                        new C348350DeQ(skuAbilityType, c349620DgT.LIZIZ, false).LIZ();
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        if (Intrinsics.areEqual(c349620DgT.LIZIZ.getCreateNewActivity(), Boolean.TRUE)) {
                            Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                            C0D20 c0d20 = new C0D20() { // from class: X.0Dgc
                                /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.android.shopping.sku.inner.container.SkuYataFragment] */
                                @Override // X.C0D20
                                public final void LIZ(SkuEmptyContainerActivity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    Ref.ObjectRef<SkuYataFragment> objectRef2 = objectRef;
                                    C349620DgT c349620DgT2 = c349620DgT;
                                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                    objectRef2.element = c349620DgT2.LIZ(supportFragmentManager);
                                }
                            };
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            SkuEmptyContainerActivity.b.put(string, c0d20);
                            if (currentActivity != null) {
                                Intent intent = new Intent(currentActivity, (Class<?>) SkuEmptyContainerActivity.class);
                                Bundle bundle = new Bundle();
                                bundle.putString("key_activity_callback_id", string);
                                intent.putExtras(bundle);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
                            }
                        } else {
                            objectRef.element = c349620DgT.LIZ(c349620DgT.LIZ);
                        }
                        return new ISkuPanelService() { // from class: X.0Dgd
                            @Override // com.bytedance.android.ec.common.api.ISkuPanelService
                            public final String getProductId() {
                                String productId = c349620DgT.LIZIZ.getProductId();
                                if (productId == null) {
                                    return "";
                                }
                                return productId;
                            }

                            @Override // com.bytedance.android.ec.common.api.ISkuPanelService
                            public final void updateCampaign(UpdatedSkuPanelInfo updatedSkuPanelInfo) {
                                Intrinsics.checkNotNullParameter(updatedSkuPanelInfo, "updatedSkuPanelInfo");
                                SkuYataFragment skuYataFragment = objectRef.element;
                                if (skuYataFragment == null) {
                                    return;
                                }
                                skuYataFragment.getSkuCommonAbility().LJJ(SkuHandleEventOpportunity.RECEIVE_LIVE_ROOM_NOTICE, null);
                            }
                        };
                    }
                };
                Preconditions.checkNotNullFromProvides(iECSkuYataService);
                return iECSkuYataService;
            }

            {
                this.LIZ = c343430DRq;
            }
        });
        this.LJIIJJI = C548560LWp.LIZ(new InterfaceC343630DSk<IECYataService>(c343410DRo) { // from class: X.0DSh
            public final C343410DRo LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                IECYataService iECYataService = new IECYataService() { // from class: X.0DSn
                    @Override // com.bytedance.android.shopping.data.api.IECYataService
                    public final void initYata() {
                        YataLoader.LIZ();
                    }
                };
                Preconditions.checkNotNullFromProvides(iECYataService);
                return iECYataService;
            }

            {
                this.LIZ = c343410DRo;
            }
        });
        this.LJIIL = C548560LWp.LIZ(new InterfaceC343630DSk<IECMallService>(c343390DRm) { // from class: X.0DSf
            public final C343390DRm LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                C614120Nw7 c614120Nw7 = new IECMallService() { // from class: X.0Nw7
                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final IECMallComponent getTTChannelMallComponent() {
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final IECMallComponent getTTChannelMallComponent(ECMallHostType hostType) {
                        Intrinsics.checkNotNullParameter(hostType, "hostType");
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final IECMallComponent getTTNavbarMallComponent() {
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final IECMallComponent getTTNavbarMallComponent(ECMallHostType hostType) {
                        Intrinsics.checkNotNullParameter(hostType, "hostType");
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final View getInflowAddCartView() {
                        WeakReference<View> weakReference = C0DNT.LIZIZ;
                        if (weakReference != null) {
                            return weakReference.get();
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final View getInflowCartView() {
                        WeakReference<View> weakReference = C0DNT.LIZ;
                        if (weakReference != null) {
                            return weakReference.get();
                        }
                        return null;
                    }

                    static {
                        ECRouterManager eCRouterManager = ECRouterManager.INSTANCE;
                        eCRouterManager.addRouter(new ProductFeedRouter());
                        eCRouterManager.addRouter(new InFeedProductRouter());
                        eCRouterManager.addRouter(new C0DQJ());
                        eCRouterManager.addRouter(new C0DQN());
                        eCRouterManager.addRouter(new IECRouter() { // from class: X.0DNh
                            public boolean LIZ;

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final String schema() {
                                return "ec_mall_inflow_fullscreen_mixed_feed";
                            }

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final boolean supportDeepLink() {
                                return IECRouter.DefaultImpls.supportDeepLink(this);
                            }

                            {
                                QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "MixedProductFeedRouter_<init>_handler");
                            }

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final boolean open(Context context, Uri uri, boolean z) {
                                Context baseContext;
                                Object objFromJson;
                                PromotionProductStruct product;
                                PromotionProductBaseStruct baseInfo;
                                List<ECUrlModel> images;
                                String firstCardData;
                                Activity activity;
                                String transitionId;
                                View viewFindViewById;
                                ContextWrapper contextWrapper;
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                if (this.LIZ) {
                                    return false;
                                }
                                this.LIZ = true;
                                InFeedParams param = C0DPE.LIZ(4, uri);
                                MixedProductFeedRepository mixedProductFeedRepositoryLIZJ = C0DQM.LIZJ(param);
                                Intrinsics.checkNotNullParameter(param, "param");
                                ECUrlModel eCUrlModel = null;
                                if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                                    baseContext = contextWrapper.getBaseContext();
                                } else {
                                    baseContext = null;
                                }
                                if ((baseContext instanceof Activity) && (activity = (Activity) baseContext) != null && (transitionId = param.getTransitionId()) != null && (viewFindViewById = activity.findViewById(Integer.parseInt(transitionId))) != null) {
                                    MixedProductFeedActivity.a = new WeakReference<>(viewFindViewById);
                                }
                                Intent intent = new Intent(context, (Class<?>) MixedProductFeedActivity.class);
                                Bundle bundle = new Bundle();
                                bundle.putSerializable("inflow_feed_params", param);
                                intent.putExtras(bundle);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                                this.LIZ = false;
                                if (C337620D5h.LIZJ(param.getFirstCardData())) {
                                    try {
                                        firstCardData = param.getFirstCardData();
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ro.mix36", "prefirim", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    if (firstCardData != null) {
                                        objFromJson = JsonUtil.INSTANCE.fromJson(firstCardData, MixedFeedCard.class);
                                    } else {
                                        objFromJson = null;
                                    }
                                    MixedFeedCard mixedFeedCard = (MixedFeedCard) objFromJson;
                                    if (mixedFeedCard != null) {
                                        FeedCardProduct promotion = mixedFeedCard.getPromotion();
                                        if (promotion != null && (product = promotion.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null && (images = baseInfo.getImages()) != null) {
                                            eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(images, 0);
                                        }
                                        ECFrescoHelper.requestImage(eCUrlModel, new ECFrescoHelper.Callback() { // from class: X.0DNi
                                            @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                                            public final void onFailure(Exception exc) {
                                            }

                                            @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                                            public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                                if (dataSource != null) {
                                                    dataSource.close();
                                                }
                                            }
                                        });
                                    }
                                }
                                mixedProductFeedRepositoryLIZJ.LJJIFFI();
                                return true;
                            }
                        });
                        eCRouterManager.addRouter(new IECRouter() { // from class: X.15fN
                            public boolean LIZ;

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final String schema() {
                                return "ec_mall_deep_feed";
                            }

                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            public final boolean supportDeepLink() {
                                return IECRouter.DefaultImpls.supportDeepLink(this);
                            }

                            /* JADX WARN: Can't wrap try/catch for region: R(15:(1:55)(1:46)|47|(5:(18:(2:60|(0))(5:133|56|131|57|66)|67|(5:127|69|123|70|76)|125|79|(3:81|129|83)(1:82)|84|(2:86|88)(1:87)|89|(2:91|93)(1:92)|94|(1:96)(1:98)|97|99|135|100|101|102)(1:77)|135|100|101|102)|78|125|79|(0)(0)|84|(0)(0)|89|(0)(0)|94|(0)(0)|97|99) */
                            /* JADX WARN: Code restructure failed: missing block: B:105:0x0291, code lost:
                            
                                r0 = th;
                             */
                            /* JADX WARN: Removed duplicated region for block: B:127:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:32:0x00e1  */
                            /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
                            /* JADX WARN: Removed duplicated region for block: B:81:0x01d8  */
                            /* JADX WARN: Removed duplicated region for block: B:82:0x01d9  */
                            /* JADX WARN: Removed duplicated region for block: B:86:0x01e9  */
                            /* JADX WARN: Removed duplicated region for block: B:87:0x01ea  */
                            /* JADX WARN: Removed duplicated region for block: B:91:0x0205  */
                            /* JADX WARN: Removed duplicated region for block: B:92:0x0206  */
                            /* JADX WARN: Removed duplicated region for block: B:96:0x0218 A[Catch: all -> 0x0293, TryCatch #3 {all -> 0x0293, blocks: (B:83:0x01db, B:84:0x01e1, B:88:0x01ec, B:89:0x01f2, B:93:0x0208, B:94:0x020e, B:96:0x0218, B:97:0x021e, B:101:0x026f), top: B:129:0x01db }] */
                            /* JADX WARN: Removed duplicated region for block: B:98:0x0269  */
                            @Override // com.bytedance.android.ec.base.router.IECRouter
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final boolean open(android.content.Context r44, android.net.Uri r45, boolean r46) throws org.json.JSONException {
                                /*
                                    Method dump skipped, instructions count: 734
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C20618215fN.open(android.content.Context, android.net.Uri, boolean):boolean");
                            }
                        });
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final void runMallSubsidyNaRedirectPreTask(String str) {
                        new ECMallSubsidyBootExecutorV2(str, "3").LJFF();
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final JSONObject LIZ(String str) {
                        String strLIZ = C028J.LIZ(str);
                        if (strLIZ == null) {
                            return null;
                        }
                        return C028J.LIZ.remove(strLIZ);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:49:0x00e0  */
                    @Override // com.bytedance.android.shopping.api.IECMallService
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(java.lang.String r21) {
                        /*
                            Method dump skipped, instructions count: 619
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C614120Nw7.LIZIZ(java.lang.String):void");
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final void runMallSubsidyBootPreTask(String str, String str2, boolean z) {
                        if (z) {
                            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                                new ECMallSubsidyBootExecutorV2(str2, "2").LJFF();
                                return;
                            } else {
                                new ECMallSubsidyBootExecutorV2(str, ProfileManager.VERSION).LJFF();
                                return;
                            }
                        }
                        new ECMallSubsidyBootExecutor().LJ();
                    }

                    @Override // com.bytedance.android.shopping.api.IECMallService
                    public final boolean handleMallBootIntent(Intent intent, String url, String url2) {
                        boolean z;
                        Object objCreateFailure;
                        Object objCreateFailure2;
                        Uri uriLIZ;
                        if (intent == null) {
                            return false;
                        }
                        if (url != null && !StringsKt__StringsKt.isBlank(url)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        Object obj = null;
                        if (!z) {
                            ECMallSubsidyBootHelper.LIZ.getClass();
                            Intrinsics.checkNotNullParameter(url, "url");
                            try {
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "hint2", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            if (ECMallSubsidyBootHelper.LJII(url) > 0) {
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                Uri uri = Uri.parse(url);
                                if (ECMallSubsidyBootHelper.LIZIZ(url) && (uriLIZ = ECMallSubsidyBootHelper.LIZ(url, MapsKt__MapsKt.mapOf(TuplesKt.to("ec_request_id_placeholder", string), TuplesKt.to("prefetch_config_tags_placeholder", ProfileManager.VERSION)))) != null) {
                                    intent.setData(uriLIZ);
                                    uri = uriLIZ;
                                }
                                String string2 = uri.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                ECMallSubsidyBootExecutor.LJFF = string;
                                ECMallSubsidyBootExecutor.LJI = string2;
                                ECMallSubsidyBootExecutor.LJII = 0;
                                ECMallSubsidyBootHelper.LJIIIIZZ(null, string2, true);
                                objCreateFailure2 = Boolean.TRUE;
                                Result.m1866constructorimpl(objCreateFailure2);
                                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                                    obj = objCreateFailure2;
                                }
                                Boolean bool = (Boolean) obj;
                                if (bool == null) {
                                    return false;
                                }
                                return bool.booleanValue();
                            }
                            ECMallSubsidyBootHelper.LJIIIZ(null, url, null, String.valueOf(0));
                            return false;
                        }
                        if (url2 == null || StringsKt__StringsKt.isBlank(url2)) {
                            return false;
                        }
                        ECMallSubsidyBootHelper.LIZ.getClass();
                        Intrinsics.checkNotNullParameter(url2, "url");
                        try {
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.sh.ma.pre1.ecm1", "hint2sho2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (C603520Nf1.LIZJ() <= 0 && !((TabKitDeeplinkPrefetchConfig) ECMallSubsidyBootHelper.LIZIZ.getValue()).getEnableCFShortLinkTransform()) {
                            return false;
                        }
                        String string3 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        Uri uri2 = Uri.parse(url2);
                        if (C603520Nf1.LIZJ() > 0 || ((TabKitDeeplinkPrefetchConfig) ECMallSubsidyBootHelper.LIZIZ.getValue()).getEnableCFShortLinkPrefetch()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("ec_request_id_placeholder", string3);
                            jSONObject.put("prefetch_config_tags_placeholder", ProfileManager.VERSION);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            Uri uriBuild = uri2.buildUpon().appendQueryParameter("ec_delivery_extra_params", Uri.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)).build();
                            if (uriBuild != null) {
                                intent.setData(uriBuild);
                                uri2 = uriBuild;
                            }
                        }
                        String string4 = uri2.toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        ECMallSubsidyBootExecutor.LJFF = string3;
                        ECMallSubsidyBootExecutor.LJI = string4;
                        ECMallSubsidyBootExecutor.LJII = 1;
                        ECMallSubsidyBootHelper.LJIIIIZZ(string4, null, true);
                        objCreateFailure = Boolean.TRUE;
                        Result.m1866constructorimpl(objCreateFailure);
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj = objCreateFailure;
                        }
                        Boolean bool2 = (Boolean) obj;
                        if (bool2 == null) {
                            return false;
                        }
                        return bool2.booleanValue();
                    }
                };
                Preconditions.checkNotNullFromProvides(c614120Nw7);
                return c614120Nw7;
            }

            {
                this.LIZ = c343390DRm;
            }
        });
    }
}
