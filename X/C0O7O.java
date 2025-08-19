package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.ability.BlenderFetchScene;
import com.bytedance.android.blender.base.core.hybrid.prefetch.ECShopPrefetchStarter;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.impl.LiveAdapterService;
import com.bytedance.android.ec.base.plugin.IHookResources;
import com.bytedance.android.ec.base.router.ECRouterManager;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.IECPendantStateListener;
import com.bytedance.android.ec.common.api.IECPendantStateService;
import com.bytedance.android.ec.common.api.IEShoppingCommonService;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.IPageStateService;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilities;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilitiesAdapter;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.domainselect.IDomainSelect;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.common.api.order.IOrderSchemaService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.common.impl.entranceinfo.EntranceInfoService;
import com.bytedance.android.ec.common.impl.usertracker.ecmarketing.ECMUserActionTrackerManager;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.btm.BtmRouterHandler;
import com.bytedance.android.ec.core.hybrid.ECHybridInitHelper;
import com.bytedance.android.ec.core.hybrid.bridges.ECOpenQRCodeScanner;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECSchemaMonitor;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.core.api.IECRouterService;
import com.bytedance.android.ec.host.api.fresco.DownloadImageCallback;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.host.api.fresco.FrescoCallback;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.host.api.order.IOrderShowOffService;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ec.hybrid.xelement.ECBehaviorProvider;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ecgyroscopeimageview.ECGyroscopeImageViewForLynx;
import com.bytedance.android.ec.innerflow.di.IECInnerFlowDetailService;
import com.bytedance.android.ec.innerflow.di.IECInnerFlowService;
import com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard;
import com.bytedance.android.ec.live.api.commerce.IHostCommerceService;
import com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.clientai.SimpleFeatureQuery;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.response.anchorv3.AutoApplyCouponInfo;
import com.bytedance.android.ec.model.response.anchorv3.CommerceGoodCoupon;
import com.bytedance.android.ec.model.response.anchorv3.InnerFlowExtra;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.opt.asyncInflate.AsyncInflaterImpl;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.IECSdkInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.plugin.fallback.ECEmptyOrderShowOffService;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.ec.window.api.IECWindowService;
import com.bytedance.android.ec.window.base.preload.WindowDomainPreloadConfig;
import com.bytedance.android.ec.window.base.setting.ECWindowSettings;
import com.bytedance.android.ecom_service.collect.ServiceRegistry_eccore;
import com.bytedance.android.livesdk.livecommerce.live.channel.LiveChannelService;
import com.bytedance.android.shopping.abilities.ShoppingAbilitiesImpl;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams;
import com.bytedance.android.shopping.anchorv3.utils.OpenThirdPlatformUtil;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadDataManager;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadHandle;
import com.bytedance.android.shopping.api.AppLifecycleObserver;
import com.bytedance.android.shopping.api.ECFloatExtra;
import com.bytedance.android.shopping.api.IAnchorV3ShareBtn;
import com.bytedance.android.shopping.api.IECBoughtService;
import com.bytedance.android.shopping.api.IECMallService;
import com.bytedance.android.shopping.api.IECVisualSearchService;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.IFullScreenMallService;
import com.bytedance.android.shopping.api.IInflowFeedCouponUrgeView;
import com.bytedance.android.shopping.api.IMonitorService;
import com.bytedance.android.shopping.api.IPDPExpandedService;
import com.bytedance.android.shopping.api.IShoppingAnchorAnimationService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorInnerFlowService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3StoreService;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.data.api.IECCartService;
import com.bytedance.android.shopping.data.api.IECClientAIService;
import com.bytedance.android.shopping.data.api.IECOrderListService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import com.bytedance.android.shopping.data.api.IECYataService;
import com.bytedance.android.shopping.feed.fullproductinflow.view.cartview.InflowFullCartView;
import com.bytedance.android.shopping.feed.model.InflowFeedPageParams;
import com.bytedance.android.shopping.model.CouponServiceVO;
import com.bytedance.android.shopping.monitor.MonitorService;
import com.bytedance.android.shopping.store.service.ECStoreService;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowActivity;
import com.bytedance.android.window.shop.prefetch.ECWindowNetPreLoadManager;
import com.bytedance.android.window.shop.router.ECWindowRouter;
import com.bytedance.android.window.shop.search.router.ECWindowSearchRouter;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;
import wr.a;

/* renamed from: X.0O7O, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O7O {
    public static final Map<Class, Object> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put(IHookResources.class, new IHookResources() { // from class: X.0O7Q
            @Override // com.bytedance.android.ec.base.plugin.IHookResources
            public final boolean hookResources(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    context.getString(R.string.__res_0x7f1128c0);
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorPrimary});
                    Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                    boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                    typedArrayObtainStyledAttributes.recycle();
                    return zHasValue;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.sd.plu.hoo8", "hores8", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }
        });
        map.put(IECRouterService.class, new IECRouterService() { // from class: X.0O3C
            {
                ECHybridInitHelper.INSTANCE.init();
                ECRouterManager.INSTANCE.addExtraLogicHandler(new BtmRouterHandler());
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECRouterService
            public final boolean match(Uri uri, boolean z) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return ECRouterManager.INSTANCE.match(uri, z);
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECRouterService
            public final boolean open(Context activity, Uri uri, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (uri == null || !match(uri, z)) {
                    return false;
                }
                if (ECRouterManager.INSTANCE.open(activity, uri, z, z2)) {
                    ECSchemaMonitor eCSchemaMonitor = ECSchemaMonitor.INSTANCE;
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    eCSchemaMonitor.logSchema(string);
                }
                return true;
            }
        });
        map.put(IECSdkInfoService.class, new IECSdkInfoService() { // from class: X.0O7V
            @Override // com.bytedance.android.ec.sdk.IECSdkInfoService
            public final int getVersionCode() {
                return 39600;
            }
        });
        map.put(IECHostFrescoService.class, new IECHostFrescoService() { // from class: X.0zHu
            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void downloadImage(Activity context, String url, DownloadImageCallback callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void downloadImageToCache(Activity context, String url, DownloadImageToCacheCallback callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final Postprocessor getHostSRProcess() {
                return IECHostFrescoService.DefaultImpls.getHostSRProcess(this);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final Boolean hostSupport64Cpu() {
                return IECHostFrescoService.DefaultImpls.hostSupport64Cpu(this);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final boolean isDownloaded(Uri uri) {
                return ECFrescoHelper.isDownloaded(uri);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final String getImageFilePath(String imageUrl) {
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                String imageFilePath = ECFrescoHelper.getImageFilePath(imageUrl);
                Intrinsics.checkNotNullExpressionValue(imageFilePath, "getImageFilePath(...)");
                return imageFilePath;
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, String str) {
                IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, str);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel) {
                IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, eCUrlModel);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void createImageRequests(ECUrlModel eCUrlModel, final FrescoCallback callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                ECFrescoHelper.requestImage(eCUrlModel, new ECFrescoHelper.Callback() { // from class: X.0zHw
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onFailure(Exception exc) {
                        callback.onFailure(exc);
                    }

                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        callback.onSuccess(dataSource);
                    }
                });
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void requestImage(ECUrlModel eCUrlModel, final FrescoCallback callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                ECFrescoHelper.requestImage(eCUrlModel, new ECFrescoHelper.Callback() { // from class: X.0zHx
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onFailure(Exception exc) {
                        callback.onFailure(exc);
                    }

                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        callback.onSuccess(dataSource);
                    }
                });
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void setCallerContext(GenericDraweeView draweeView, String bizTag, String sceneTag) {
                Intrinsics.checkNotNullParameter(draweeView, "draweeView");
                Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                ImageExtensionsKt.LJJIIZ(draweeView, new C1886380z4z(bizTag, sceneTag));
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, Postprocessor postprocessor) {
                IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, eCUrlModel, postprocessor);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, int i, int i2) {
                IECHostFrescoService.DefaultImpls.bindImage((IECHostFrescoService) this, simpleDraweeView, eCUrlModel, i, i2);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void loadBitmapSynchronized(ECUrlModel eCUrlModel, int i, int i2, final Function1<? super Bitmap, Unit> postRunnable) {
                Intrinsics.checkNotNullParameter(postRunnable, "postRunnable");
                ECFrescoHelper.loadBitmapSynchronized(eCUrlModel, i, i2, new ECFrescoHelper.ConsumerC(postRunnable) { // from class: X.0zI0
                    public final /* synthetic */ Function1 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(postRunnable, "function");
                        this.LIZ = postRunnable;
                    }

                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                    public final /* synthetic */ void accept(Object obj) {
                        this.LIZ.invoke(obj);
                    }
                });
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
                IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, str, i, i2);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(GenericDraweeView draweeView, ECUrlModel eCUrlModel, int i, int i2) {
                Intrinsics.checkNotNullParameter(draweeView, "draweeView");
                ECFrescoHelper.bindImage(draweeView, eCUrlModel, i, i2);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView draweeView, ECUrlModel eCUrlModel, int i, int i2, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener) {
                Intrinsics.checkNotNullParameter(draweeView, "draweeView");
                ECFrescoHelper.bindImage(draweeView, eCUrlModel, i, i2, postprocessor, controllerListener);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView draweeView, String str, int i, int i2, Bitmap.Config config, ControllerListener<ImageInfo> controllerListener) {
                Intrinsics.checkNotNullParameter(draweeView, "draweeView");
                ECFrescoHelper.bindImage(draweeView, str, i, i2, config, controllerListener);
            }
        });
        map.put(IOrderShowOffService.class, new ECEmptyOrderShowOffService());
        map.put(IECCommonService.class, new a());
        map.put(IECAPTService.class, new IECAPTService() { // from class: X.0D45
            @Override // com.bytedance.android.ec.core.apt.IECAPTService
            public final void record(AbstractC322250CdQ node) {
                Intrinsics.checkNotNullParameter(node, "node");
                C0D44.LIZ(node);
            }

            @Override // com.bytedance.android.ec.core.apt.IECAPTService
            public final void registerPlugin(C0CSJ plugin) {
                Intrinsics.checkNotNullParameter(plugin, "plugin");
                C0D44.LIZIZ.add(plugin);
            }

            @Override // com.bytedance.android.ec.core.apt.IECAPTService
            public final void diff(String tag, String str, String str2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append("_old");
                C0D44.LIZ(new C323040Ceh(StringBuilderCache.release(sb), C337620D5h.LJIJI(str)));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(tag);
                sb2.append("_new");
                C0D44.LIZ(new C323040Ceh(StringBuilderCache.release(sb2), C337620D5h.LJIJI(str2)));
            }
        });
        map.put(IPageStateService.class, new C0O7P());
        map.put(IVisitUnit.class, new C286530B4u());
        map.put(IDomainSelect.class, new IDomainSelect() { // from class: X.0O7X
            @Override // com.bytedance.android.ec.common.api.domainselect.IDomainSelect
            public final String selectedHost() {
                Object shopSetting = Boolean.TRUE;
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj = ExperimentEntityUtiilKt.setting("iesec_use_domain_ecombdapi", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                        if (obj == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = OptSettingManager.getShopSetting("iesec_use_domain_ecombdapi", obj, shopSetting);
                    } else {
                        Object obj2 = ExperimentEntityUtiilKt.setting("iesec_use_domain_ecombdapi", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                        if (obj2 == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = obj2;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.dom2.dom3", "get40use1eco1api1hos1", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (((Boolean) shopSetting).booleanValue()) {
                    return "https://ecom.ecombdapi.com";
                }
                return "https://aweme.snssdk.com";
            }
        });
        map.put(IEntranceInfoService.class, new EntranceInfoService());
        map.put(IECPendantStateService.class, new IECPendantStateService() { // from class: X.07w7
            @Override // com.bytedance.android.ec.common.api.IECPendantStateService
            public final IECPendantStateListener getPendantStateListener(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return (IECPendantStateListener) ((LinkedHashMap) C2033007r3.LIZ).get(key);
            }

            @Override // com.bytedance.android.ec.common.api.IECPendantStateService
            public final IECPendantStateListener removePendantStateListener(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return C2033007r3.LIZ.remove(key);
            }

            @Override // com.bytedance.android.ec.common.api.IECPendantStateService
            public final void addPendantStateListener(String key, IECPendantStateListener listener) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(listener, "listener");
                C2033007r3.LIZ.put(key, listener);
            }
        });
        map.put(IECUserTrackerService.class, new IECUserTrackerService() { // from class: X.0O7S
            @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
            public final IECUserTrackerMarketingService getMarketingService() {
                return ECMUserActionTrackerManager.LIZ;
            }

            @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
            public final void enterPage(UserTrackerContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
            public final void leavePage(UserTrackerContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ECMUserActionTrackerManager.LIZ.leavePage(context);
            }
        });
        map.put(IECInnerFlowService.class, new IECInnerFlowService() { // from class: X.0DMF
            @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowService
            public final IECInnerFlowDetailService getIECInnerFlowDetailService() {
                IECInnerFlowDetailService iECInnerFlowDetailService = C0DMJ.LIZ;
                return C0DMJ.LIZ;
            }

            @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowService
            public final View getECInflowCartView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new InflowFullCartView(context, null, 0);
            }

            @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowService
            public final IECInflowFullProductCard getECInflowFullProductCard(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C0DG5(context);
            }

            @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowService
            public final InterfaceC8312036l LIZ(Fragment fragment, FragmentManager fragmentManager) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
                return new C0DMG(fragment, fragmentManager);
            }
        });
        map.put(InterfaceC622080OLj.class, new C19962112wq());
        map.put(ILiveChannelService.class, LiveChannelService.getInstance());
        C0OWC c0owc = C0OWC.LIZLLL;
        map.put(IHostCommerceService.class, c0owc);
        map.put(ILiveCommerceService.class, c0owc);
        map.put(C0O7J.class, new Object() { // from class: X.0O7T
            {
                ECRouterManager.INSTANCE.addRouter(new IECRouter() { // from class: X.0O82
                    public final String LIZ = ProfileManager.VERSION;
                    public final String LIZIZ = "{\"dsl\": {\"type\":\"BlenderView\",\"style\":{\"overflow\":\"visible\",\"width\":\"100%\",\"height\":\"100%\"},\"attr\":{\"slice_key\":\"instant_channel_root\"},\"elements\":[{\"type\":\"BlenderLynxView\",\"attr\":{\"slice_key\":\"instant_channel_lynx\",\"apply_main_url_view\":\"1\"},\"style\":{\"position\":\"absolute\",\"width\":\"100%\",\"height\":\"100%\"}}]},\"name\": \"instant_channel_default_dsl\",\"version\": \"1907990\"}";

                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    public final String schema() {
                        return "ec_instant/channel";
                    }

                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    public final boolean supportDeepLink() {
                        return IECRouter.DefaultImpls.supportDeepLink(this);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    public final boolean open(Context context, Uri uri, boolean z) {
                        String str;
                        Pair pair;
                        JSONObject jSONObject;
                        String strTakeIfNotEmpty;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        HashMap<String, String> queryMap = UriUtilKt.getQueryMap(uri);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Set<String> setKeySet = queryMap.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        Iterator<T> it = setKeySet.iterator();
                        while (true) {
                            str = "";
                            if (!it.hasNext()) {
                                break;
                            }
                            String str2 = (String) it.next();
                            if (str2.hashCode() == 116079 && str2.equals("url")) {
                                String str3 = queryMap.get(str2);
                                if (str3 != null) {
                                    str = str3;
                                }
                                Uri uri2 = Uri.parse(str);
                                Set<String> queryParameterNames = uri2.getQueryParameterNames();
                                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                                for (String str4 : queryParameterNames) {
                                    String queryParameter = uri2.getQueryParameter(str4);
                                    if (queryParameter != null) {
                                        Intrinsics.checkNotNull(str4);
                                        linkedHashMap2.put(str4, queryParameter);
                                    }
                                }
                            }
                            String str5 = queryMap.get(str2);
                            if (str5 != null && !linkedHashMap.containsKey(str2)) {
                                Intrinsics.checkNotNull(str2);
                                linkedHashMap.put(str2, str5);
                            }
                        }
                        linkedHashMap.putAll(linkedHashMap2);
                        linkedHashMap.put("btm", "a1.b313581.c0.d0");
                        String strLIZIZ = C1031910cqo.LIZIZ("a1.b313581.c0.d0");
                        if (strLIZIZ != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strLIZIZ)) != null) {
                            linkedHashMap.put("ec_address_data", strTakeIfNotEmpty);
                            pair = new Pair(linkedHashMap, C5804027z.LIZJ(uri, "ec_address_data", strTakeIfNotEmpty));
                        } else {
                            pair = new Pair(linkedHashMap, uri);
                        }
                        final Map map2 = (Map) pair.getFirst();
                        Uri uri3 = (Uri) pair.getSecond();
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        linkedHashMap3.put("btm", "a1.b313581.c0.d0");
                        String queryParameter2 = uri3.getQueryParameter("source_btm_token");
                        if (queryParameter2 == null) {
                            queryParameter2 = "";
                        }
                        linkedHashMap3.put("source_btm_token", queryParameter2);
                        Object obj = map2.get("enter_from");
                        if (obj != 0) {
                            str = obj;
                        }
                        linkedHashMap3.put("enter_from", str);
                        linkedHashMap3.put("static_render_dsl", this.LIZIZ);
                        linkedHashMap3.put("use_static_dsl_only", this.LIZ);
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("open_time", String.valueOf(System.currentTimeMillis())));
                        JsonObject jsonObject = C3052010d.LIZ;
                        if (jsonObject == null) {
                            jSONObject = new JSONObject();
                        } else {
                            jSONObject = new JSONObject(jsonObject.toString());
                        }
                        C0O88.LIZ(context, uri3, "instant_channel", new C0CZV(mapMutableMapOf, jSONObject, (String) map2.get("local_cache_key"), 1), new C1EGS(map2) { // from class: X.1EGQ
                            public final Map<String, String> LIZ;
                            public WeakReference<C1EGP> LIZIZ;

                            @Override // X.C1EGS
                            public final InterfaceC192192100t LIZJ() {
                                return new InterfaceC192192100t() { // from class: X.100u
                                    @Override // X.InterfaceC192192100t
                                    public final List<Pair<String, InterfaceC542101xA>> LIZ() {
                                        return CollectionsKt__CollectionsKt.emptyList();
                                    }
                                };
                            }

                            @Override // X.C1EGS
                            public final InterfaceC2282701EGj LIZLLL() {
                                return new InterfaceC2282701EGj() { // from class: X.1EGc
                                    @Override // X.InterfaceC2282701EGj
                                    public final String LIZ() {
                                        return "{\"api_config\": {\n    \"version\": 1,\n    \"rules\": {\n      \"prefetch_apis\": [\"homepage\", \"homepage_cache\"],\n      \"update_global_props_sequence\": [\"homepage_cache\", \"homepage\"]\n    },\n    \"prefetch_apis\": {\n      \"homepage\": {\n        \"url\": \"https://ecom.snssdk.com/instant/api/homepage\",\n        \"method\": \"GET\",\n        \"data\": {},\n        \"headers\": {},\n        \"timeout\": 5000,\n        \"params\": {\n          \"first_call_pass_through\": {\n            \"type\": \"query\",\n            \"value\": \"first_call_pass_through\"\n          },\n          \"count\": {\n            \"type\": \"static\",\n            \"value\": \"10\"\n          },\n          \"page_num\": {\n            \"type\": \"static\",\n            \"value\": \"1\"\n          },\n          \"with_tabs\": {\n            \"type\": \"static\",\n            \"value\": \"1\"\n          },\n          \"page_name\": {\n            \"type\": \"static\",\n            \"value\": \"supermarket_pop_mall\"\n          },\n          \"ecom_scene_id\": {\n            \"type\": \"query-json\",\n            \"value\": \"entrance_info.ecom_scene_id\"\n          },\n          \"history_path\": {\n            \"type\": \"query\",\n            \"value\": \"history_path\"\n          },\n          \"fe_version\": {\n            \"type\": \"static\",\n            \"value\": \"20026\"\n          },\n          \"wysiwyg_biz_type\": {\n            \"type\": \"query\",\n            \"value\": \"wysiwyg_biz_type\"\n          },\n          \"wysiwyg_items\": {\n            \"type\": \"query\",\n            \"value\": \"wysiwyg_items\"\n          },\n          \"wysiwyg_block_name\": {\n            \"type\": \"query\",\n            \"value\": \"wysiwyg_block_name\"\n          },\n          \"wysiwyg_order_id\": {\n            \"type\": \"query\",\n            \"value\": \"wysiwyg_order_id\"\n          },\n          \"tab_id\": {\n            \"type\": \"query\",\n            \"value\": \"tab_id\"\n          },\n          \"enter_from\": {\n            \"type\": \"query\",\n            \"value\": \"enter_from\"\n          },\n          \"search_params\": {\n            \"type\": \"query\",\n            \"value\": \"search_params\"\n          },\n          \"receive_address_id\": {\n            \"type\": \"query\",\n            \"value\": \"receive_address_id\"\n          },\n          \"address_type\": {\n            \"type\": \"query\",\n            \"value\": \"address_type\"\n          },\n          \"cart_pass_through\": {\n            \"type\": \"query\",\n            \"value\": \"cart_pass_through\"\n          },\n          \"activity_info\": {\n            \"type\": \"query\",\n            \"value\": \"activity_info\"\n          },\n          \"ec_address_data\": {\n            \"type\": \"query\",\n            \"value\": \"ec_address_data\"\n          },\n          \"is_override_address\": {\n            \"type\": \"query\",\n            \"value\": \"is_override_address\"\n          },\n          \"homepage_custom_code\": {\n            \"type\": \"query\",\n            \"value\": \"homepage_custom_code\"\n          },\n          \"type\": {\n            \"type\": \"query\",\n            \"value\": \"type\"\n          },\n          \"request_type\": {\n            \"type\": \"static\",\n            \"value\": \"0\"\n          },\n          \"is_ecom_category_tab\": {\n            \"type\": \"query\",\n            \"value\": \"is_ecom_category_tab\"\n          }\n        }\n      },\n      \"homepage_cache\": {\n      \"url\": \"https://ecom.snssdk.com/instant/api/homepage/cache\",\n      \"method\": \"GET\",\n      \"data\": {},\n      \"headers\": {},\n      \"timeout\": 4000,\n      \"params\": {\n        \"first_call_pass_through\": {\n          \"type\": \"query\",\n          \"value\": \"first_call_pass_through\"\n        },\n        \"count\": {\n          \"type\": \"static\",\n          \"value\": \"10\"\n        },\n        \"page_num\": {\n          \"type\": \"static\",\n          \"value\": \"1\"\n        },\n        \"with_tabs\": {\n          \"type\": \"static\",\n          \"value\": \"1\"\n        },\n        \"page_name\": {\n          \"type\": \"static\",\n          \"value\": \"supermarket_pop_mall\"\n        },\n        \"ecom_scene_id\": {\n          \"type\": \"query-json\",\n          \"value\": \"entrance_info.ecom_scene_id\"\n        },\n        \"history_path\": {\n          \"type\": \"query\",\n          \"value\": \"history_path\"\n        },\n        \"fe_version\": {\n          \"type\": \"static\",\n          \"value\": \"20026\"\n        },\n        \"wysiwyg_biz_type\": {\n          \"type\": \"query\",\n          \"value\": \"wysiwyg_biz_type\"\n        },\n        \"wysiwyg_items\": {\n          \"type\": \"query\",\n          \"value\": \"wysiwyg_items\"\n        },\n        \"wysiwyg_block_name\": {\n          \"type\": \"query\",\n          \"value\": \"wysiwyg_block_name\"\n        },\n        \"tab_id\": {\n          \"type\": \"query\",\n          \"value\": \"tab_id\"\n        },\n        \"enter_from\": {\n          \"type\": \"query\",\n          \"value\": \"enter_from\"\n        },\n        \"search_params\": {\n          \"type\": \"query\",\n          \"value\": \"search_params\"\n        },\n        \"receive_address_id\": {\n          \"type\": \"query\",\n          \"value\": \"receive_address_id\"\n        },\n        \"address_type\": {\n          \"type\": \"query\",\n          \"value\": \"address_type\"\n        },\n        \"cart_pass_through\": {\n          \"type\": \"query\",\n          \"value\": \"cart_pass_through\"\n        },\n        \"activity_info\": {\n          \"type\": \"query\",\n          \"value\": \"activity_info\"\n        },\n        \"ec_address_data\": {\n          \"type\": \"query\",\n          \"value\": \"ec_address_data\"\n        },\n        \"is_override_address\": {\n          \"type\": \"query\",\n          \"value\": \"is_override_address\"\n        },\n        \"homepage_custom_code\": {\n          \"type\": \"query\",\n          \"value\": \"homepage_custom_code\"\n        },\n        \"type\": {\n          \"type\": \"query\",\n          \"value\": \"type\"\n        },\n        \"request_type\": {\n          \"type\": \"static\",\n          \"value\": \"0\"\n        }\n      }\n     }\n    }\n  }}";
                                    }
                                };
                            }

                            @Override // X.C1EGS
                            public final InterfaceC1899460zQ5 LJFF() {
                                return new InterfaceC1899460zQ5() { // from class: X.1EGZ
                                    @Override // X.InterfaceC1899450zQ4
                                    public final void LIZ() {
                                    }

                                    @Override // X.InterfaceC1899470zQ6
                                    public final void LIZIZ(BlenderResponse prefetchResponse) {
                                        Intrinsics.checkNotNullParameter(prefetchResponse, "prefetchResponse");
                                    }

                                    @Override // X.InterfaceC1899450zQ4
                                    public final void LLJ() {
                                    }

                                    @Override // X.InterfaceC1899450zQ4
                                    public final void LLJI() {
                                    }

                                    @Override // X.InterfaceC1899450zQ4
                                    public final void onPageCreate() {
                                    }

                                    @Override // X.InterfaceC1899450zQ4
                                    public final void onPageDestroy() {
                                    }

                                    @Override // X.InterfaceC1899450zQ4
                                    public final void onPageResume() {
                                    }
                                };
                            }

                            @Override // X.C1EGS
                            public final InterfaceC2181341AIn LIZIZ() {
                                WeakReference<C1EGP> weakReference = this.LIZIZ;
                                if (weakReference == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("blenderContext");
                                    weakReference = null;
                                }
                                return new InterfaceC2181341AIn(weakReference, this.LIZ) { // from class: X.1AID
                                    public final WeakReference<C1EGP> LIZ;
                                    public final Map<String, String> LIZIZ;

                                    @Override // X.InterfaceC2181341AIn
                                    public final boolean LIZ(String prefetchKey) {
                                        Object obj2;
                                        Map<String, Object> globalProps;
                                        Intrinsics.checkNotNullParameter(prefetchKey, "prefetchKey");
                                        C1EGP c1egp = this.LIZ.get();
                                        if (c1egp == null || !Intrinsics.areEqual(prefetchKey, "homepage_cache")) {
                                            return true;
                                        }
                                        AnonymousClass0292 anonymousClass0292 = (AnonymousClass0292) c1egp.getService(AnonymousClass0292.class);
                                        if (anonymousClass0292 != null && (globalProps = anonymousClass0292.getGlobalProps()) != null) {
                                            obj2 = globalProps.get("storage_data");
                                        } else {
                                            obj2 = null;
                                        }
                                        String str6 = c1egp.LIZJ().LJI;
                                        if ((obj2 instanceof Map) && str6.length() > 0) {
                                            if (((Map) obj2).get(str6) == null) {
                                                return true;
                                            }
                                            return false;
                                        }
                                        if (obj2 == null) {
                                            return true;
                                        }
                                        return false;
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(weakReference, "weakBlenderContext");
                                        Intrinsics.checkNotNullParameter(uriParams, "uriParams");
                                        this.LIZ = weakReference;
                                        this.LIZIZ = uriParams;
                                    }

                                    @Override // X.InterfaceC2181341AIn
                                    public final Map LIZIZ(BlenderFetchScene scene, String apiName) {
                                        Intrinsics.checkNotNullParameter(scene, "scene");
                                        Intrinsics.checkNotNullParameter(apiName, "apiName");
                                        int i = C2178871A9a.LIZ[scene.ordinal()];
                                        if (i != 1) {
                                            if (i != 2) {
                                                return MapsKt__MapsKt.emptyMap();
                                            }
                                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                            String strLIZIZ2 = C1031910cqo.LIZIZ("a1.b1726.c0.d0");
                                            if (strLIZIZ2 == null) {
                                                strLIZIZ2 = "";
                                            }
                                            linkedHashMap4.put("ec_address_data", strLIZIZ2);
                                            return linkedHashMap4;
                                        }
                                        return this.LIZIZ;
                                    }
                                };
                            }

                            @Override // X.C1EGS
                            public final InterfaceC2282691EGi LJ() {
                                WeakReference<C1EGP> weakReference = this.LIZIZ;
                                if (weakReference == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("blenderContext");
                                    weakReference = null;
                                }
                                return new InterfaceC2282691EGi(weakReference, this.LIZ) { // from class: X.1EGA
                                    public final WeakReference<C1EGP> LIZ;
                                    public final Map<String, String> LIZIZ;
                                    public final String LIZJ;

                                    @Override // X.InterfaceC2282691EGi
                                    public final boolean LIZ() {
                                        return Intrinsics.areEqual(this.LIZIZ.get(this.LIZJ), ProfileManager.VERSION);
                                    }

                                    @Override // X.InterfaceC2282691EGi
                                    public final boolean LIZIZ() {
                                        C2282551EFu c2282551EFuLIZIZ;
                                        C1EGP c1egp = this.LIZ.get();
                                        if (c1egp != null && (c2282551EFuLIZIZ = c1egp.LIZIZ()) != null) {
                                            return c2282551EFuLIZIZ.LIZ;
                                        }
                                        return true;
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(weakReference, "blenderContext");
                                        Intrinsics.checkNotNullParameter(uriParams, "uriParams");
                                        this.LIZ = weakReference;
                                        this.LIZIZ = uriParams;
                                        this.LIZJ = "intercept_blender_request_layout";
                                    }
                                };
                            }

                            @Override // X.C1EGS
                            public final void LIZ(WeakReference<C1EGP> blenderContext) {
                                Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
                                this.LIZIZ = blenderContext;
                            }

                            {
                                Intrinsics.checkNotNullParameter(map2, "uriParams");
                                this.LIZ = map2;
                            }
                        }).LIZ(context, linkedHashMap3);
                        return true;
                    }
                });
            }
        });
        map.put(C0O7K.class, new Object() { // from class: X.0O7U
            {
                ECRouterManager.INSTANCE.addRouter(new IECRouter() { // from class: X.0O83
                    public Map<String, Integer> LIZJ;
                    public final int LIZ = 308;
                    public final int LIZIZ = 107;
                    public final String LIZLLL = "{\n     \"dsl\": {\n        \"attr\": {\n            \"a11y_id\": 401843283,\n            \"slice_key\": \"takeout-shop-root\"\n        },\n        \"type\": \"BlenderView\",\n        \"style\": {\n            \"width\": \"100%\",\n            \"height\": \"100%\",\n            \"overflow\": \"visible\"\n        },\n        \"elements\": [\n            {\n                \"attr\": {\n                    \"a11y_id\": 1063499894,\n                    \"slice_key\": \"takeout_shop_skeleton\"\n                },\n                \"type\": \"ECTakeoutShopSkeleton\",\n                \"style\": {\n                    \"width\": \"100%\",\n                    \"height\": \"100%\",\n                    \"position\": \"absolute\"\n                }\n            },\n            {\n                \"attr\": {\n                    \"a11y_id\": 1063499801,\n                    \"slice_key\": \"takeout_shop_lynx\",\n                    \"apply_main_url_view\": \"1\"\n                },\n                \"type\": \"BlenderLynxView\",\n                \"style\": {\n                    \"width\": \"100%\",\n                    \"height\": \"100%\",\n                    \"position\": \"absolute\"\n                }\n            }\n        ]\n    },\n      \"name\": \"takeout_shop_without_live_for_phase_1\",\n      \"version\": \"1907990\"\n  }";

                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    public final String schema() {
                        return "ec_takeout/shop";
                    }

                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    public final boolean supportDeepLink() {
                        return IECRouter.DefaultImpls.supportDeepLink(this);
                    }

                    public static Map LIZ(int i, int i2, int i3) {
                        float fLIZIZ = C2296041EnH.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
                        if (fLIZIZ > 0.0f && i2 > 0) {
                            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_size", Integer.valueOf(RangesKt___RangesKt.coerceIn(((int) ((fLIZIZ - i) / i2)) + i3, 4, 10))), TuplesKt.to("screen_height", Integer.valueOf((int) fLIZIZ)), TuplesKt.to("redundant_product", Integer.valueOf(i3)));
                        }
                        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_size", 4), TuplesKt.to("screen_height", Integer.valueOf((int) fLIZIZ)), TuplesKt.to("redundant_product", Integer.valueOf(i3)));
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:61:0x018c  */
                    /* JADX WARN: Removed duplicated region for block: B:64:0x0198  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x01be  */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x01d3  */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x01ea  */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x0219  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x0245  */
                    /* JADX WARN: Removed duplicated region for block: B:81:0x0247  */
                    /* JADX WARN: Removed duplicated region for block: B:82:0x0249  */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x026c  */
                    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.HashMap] */
                    /* JADX WARN: Type inference failed for: r10v3 */
                    /* JADX WARN: Type inference failed for: r10v4, types: [X.0O83] */
                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean open(android.content.Context r18, android.net.Uri r19, boolean r20) {
                        /*
                            Method dump skipped, instructions count: 625
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0O83.open(android.content.Context, android.net.Uri, boolean):boolean");
                    }
                });
            }
        });
        map.put(IShoppingAbilities.class, new ShoppingAbilitiesImpl());
        map.put(IShoppingAbilitiesAdapter.class, new IShoppingAbilitiesAdapter() { // from class: X.0D0g
            /* JADX WARN: Removed duplicated region for block: B:37:0x0093 A[PHI: r0
              0x0093: PHI (r0v20 java.lang.Object) = (r0v13 java.lang.Object), (r0v22 java.lang.Object) binds: [B:49:0x00c3, B:36:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilitiesAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void preloadPdpBySchema(android.content.Context r12, java.lang.String r13, com.bytedance.android.ec.base.pdp.PDPPreloadStrategy r14, boolean r15) {
                /*
                    r11 = this;
                    java.lang.String r0 = "context"
                    r6 = r12
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "schema"
                    r10 = r13
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    r3 = 0
                    if (r15 != 0) goto Lc7
                    com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB r0 = com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB.INSTANCE
                    boolean r0 = r0.enablePdpPreload()
                    if (r0 != 0) goto Lc7
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
                    boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                    r5 = 1
                    java.lang.String r2 = "iesec_client_ai_preload_ab"
                    if (r0 == 0) goto L7b
                    com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
                    java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
                    java.lang.Object r0 = r1.getService(r0)
                    com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
                    if (r0 == 0) goto L49
                    com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
                    if (r0 == 0) goto L49
                    java.lang.Object r0 = r0.getRawValue(r2)
                    if (r0 == 0) goto L49
                L3c:
                    java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
                L40:
                    java.lang.Number r4 = (java.lang.Number) r4
                    int r0 = r4.intValue()
                    if (r0 != 0) goto Lc7
                    return
                L49:
                    boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                    if (r0 == 0) goto L67
                    com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                    java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                    java.lang.Object r0 = r1.getService(r0)
                    com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                    if (r0 == 0) goto L61
                    java.lang.Object r0 = r0.getValue(r2, r4, r5)
                    if (r0 != 0) goto L62
                L61:
                    r0 = r4
                L62:
                    java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
                    goto L3c
                L67:
                    com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                    java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                    java.lang.Object r0 = r1.getService(r0)
                    com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                    if (r0 == 0) goto L79
                    java.lang.Object r0 = r0.getValue(r2, r4, r5)
                    if (r0 != 0) goto L3c
                L79:
                    r0 = r4
                    goto L3c
                L7b:
                    com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
                    java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
                    java.lang.Object r0 = r1.getService(r0)
                    com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
                    if (r0 == 0) goto L95
                    com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
                    if (r0 == 0) goto L95
                    java.lang.Object r0 = r0.getRawValue(r2)
                    if (r0 == 0) goto L95
                L93:
                    r4 = r0
                    goto L40
                L95:
                    boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                    if (r0 == 0) goto Lb3
                    com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                    java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                    java.lang.Object r0 = r1.getService(r0)
                    com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                    if (r0 == 0) goto Lad
                    java.lang.Object r0 = r0.getValue(r2, r4, r5)
                    if (r0 != 0) goto Lae
                Lad:
                    r0 = r4
                Lae:
                    java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
                    goto L40
                Lb3:
                    com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                    java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                    java.lang.Object r0 = r1.getService(r0)
                    com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                    if (r0 == 0) goto L40
                    java.lang.Object r0 = r0.getValue(r2, r4, r5)
                    if (r0 != 0) goto L93
                    goto L40
                Lc7:
                    android.net.Uri r2 = android.net.Uri.parse(r10)
                    com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                    java.lang.Class<com.bytedance.android.ec.common.api.abilities.IShoppingAbilities> r0 = com.bytedance.android.ec.common.api.abilities.IShoppingAbilities.class
                    java.lang.Object r5 = r1.getService(r0)
                    com.bytedance.android.ec.common.api.abilities.IShoppingAbilities r5 = (com.bytedance.android.ec.common.api.abilities.IShoppingAbilities) r5
                    if (r5 == 0) goto Le6
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    com.bytedance.android.ec.common.api.abilities.PDPRequired r7 = X.C336290D0e.LIZIZ(r2)
                    com.bytedance.android.ec.common.api.abilities.PDPOptional r8 = X.C336290D0e.LIZ(r2, r3, r3)
                    r9 = 0
                    r5.preloadPdpBySchema(r6, r7, r8, r9, r10)
                Le6:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C336310D0g.preloadPdpBySchema(android.content.Context, java.lang.String, com.bytedance.android.ec.base.pdp.PDPPreloadStrategy, boolean):void");
            }
        });
        map.put(IShoppingAnchorAnimationService.class, new IShoppingAnchorAnimationService() { // from class: X.0Cwd
            @Override // com.bytedance.android.shopping.api.IShoppingAnchorAnimationService
            public final void setGylActivityBitmap(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                C303640BoV.LIZIZ = bitmap;
            }

            @Override // com.bytedance.android.shopping.api.IShoppingAnchorAnimationService
            public final void setGylItemViewBitmap(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                C303640BoV.LIZ = bitmap;
            }
        });
        map.put(C0O81.class, new C0O81() { // from class: X.0O80
            @Override // X.C0O81
            public final InterfaceC1182010gku LIZIZ() {
                PdpPreloadDataManager pdpPreloadDataManager;
                C335380Cyb c335380Cyb = C335380Cyb.LJII;
                if (c335380Cyb != null && c335380Cyb.LJFF() && (pdpPreloadDataManager = PdpPreloadDataManager.LIZJ) != null) {
                    return new PdpPreloadHandle(pdpPreloadDataManager);
                }
                return null;
            }
        });
        map.put(IEShoppingCommonService.class, new IEShoppingCommonService() { // from class: X.0DR7
            @Override // com.bytedance.android.ec.common.api.IEShoppingCommonService
            public final Class<? extends IOrderSchemaService> getOrderSchemaService(long j) {
                if (j == 0) {
                    return C0D9U.class;
                }
                if (j == 5) {
                    return C0D9Y.class;
                }
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IEShoppingCommonService
            public final boolean asyncInflateViewRes(Context context, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                return ShoppingAsyncInflater.Companion.get(context).hasView(i);
            }

            @Override // com.bytedance.android.ec.common.api.IEShoppingCommonService
            public final void asyncInflate(Context context, Map<Integer, Integer> resources) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(resources, "resources");
                InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(context).asyncInflate();
                Iterator<T> it = resources.keySet().iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Integer num = resources.get(Integer.valueOf(iIntValue));
                    if (num != null) {
                        inflateTransactionAsyncInflate.addTarget(iIntValue, num.intValue());
                    }
                }
                inflateTransactionAsyncInflate.commit();
            }

            @Override // com.bytedance.android.ec.common.api.IEShoppingCommonService
            public final View asyncInflateViewResult(Context context, int i, ViewGroup viewGroup, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                return ShoppingAsyncInflater.Companion.get(context).getView(i, viewGroup, z);
            }
        });
        map.put(IEShoppingService.class, new IEShoppingService() { // from class: X.0DRW
            public static final C0DSU LJIILIIL;
            public InterfaceC343440DRr LIZ;
            public IECVisualSearchService LIZIZ;
            public IECBoughtService LIZJ;
            public IFullScreenMallService LIZLLL;
            public IECAnchorV3Service LJ;
            public IECAnchorV3StoreService LJFF;
            public IECBuyNowService LJI;
            public IECCartService LJII;
            public InterfaceC357400Dt1 LJIIIIZZ;
            public IECOrderListService LJIIIZ;
            public IECSkuYataService LJIIJ;
            public IECYataService LJIIJJI;
            public IECMallService LJIIL;

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECAnchorInnerFlowService getAnchorInnerService() {
                return C338390D8g.LIZ;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final AppLifecycleObserver getAppLifecycleObserver() {
                return ShoppingOpenAppBackLogWatcher.LIZ;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECBuyNowService getBuyNowService() {
                return this.LJI;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECCartService getCartService() {
                return this.LJII;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final InterfaceC357400Dt1 getCollectService() {
                return this.LJIIIIZZ;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECBoughtService getECBoughtService() {
                return this.LIZJ;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECMallService getECMallService() {
                return this.LJIIL;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECVisualSearchService getECVisualSearchService() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IFullScreenMallService getFullScreenMallService() {
                return this.LIZLLL;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECMallService getMallService() {
                return this.LJIIL;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECOrderListService getOrderListService() {
                return this.LJIIIZ;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECSkuYataService getSkuYataService() {
                return this.LJIIJ;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECYataService getYataService() {
                return this.LJIIJJI;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean shouldShowSaasCouponUrge() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void clearRoomLifecycleData() {
                LIZ().clearRoomLifecycleData();
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECAnchorV3Service getAnchorV3Service() {
                return LIZ();
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECClientAIService getECClientAIService() {
                return new IECClientAIService() { // from class: X.1H0W
                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final JSONObject batchGetFeatureSync(List<SimpleFeatureQuery> simpleFeatureQueries) {
                        Intrinsics.checkNotNullParameter(simpleFeatureQueries, "simpleFeatureQueries");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.batchGetFeatureSync(simpleFeatureQueries);
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final void batchGetFeatureAsync(List<SimpleFeatureQuery> simpleFeatureQueries, Function1<? super JSONObject, Unit> callback) {
                        Intrinsics.checkNotNullParameter(simpleFeatureQueries, "simpleFeatureQueries");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            c1h0x.batchGetFeatureAsync(simpleFeatureQueries, callback);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final void mockAppLogEvent(String eventName, JSONObject params) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            c1h0x.mockAppLogEvent(eventName, params);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean queryClientAIReady(String str, Function1<? super Boolean, Unit> function1) {
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.queryClientAIReady(str, function1);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean queryEcomClientAIReady(String str, Function1<? super Boolean, Unit> function1) {
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.queryEcomClientAIReady(str, function1);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final JSONObject getSingleDictFeatureSync(String featureName, String businessName, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.getSingleDictFeatureSync(featureName, businessName, jSONObject);
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final Number getSingleNumericFeatureSync(String featureName, String businessName, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.getSingleNumericFeatureSync(featureName, businessName, jSONObject);
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final JSONArray getSingleSeqFeatureSync(String featureName, String businessName, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.getSingleSeqFeatureSync(featureName, businessName, jSONObject);
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final String getSingleStringFeatureSync(String featureName, String businessName, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.getSingleStringFeatureSync(featureName, businessName, jSONObject);
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final void registerFeatureUpdateCallback(String featureName, String businessName, Function1<Object, Unit> callback) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            c1h0x.registerFeatureUpdateCallback(featureName, businessName, callback);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final void unregisterFeatureUpdateCallback(String featureName, String businessName, Function1<Object, Unit> callback) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            c1h0x.unregisterFeatureUpdateCallback(featureName, businessName, callback);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean updateCustomUserFeature(String featureName, String groupName, float f) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(groupName, "groupName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.updateCustomUserFeature(featureName, groupName, f);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean updateCustomUserFeature(String featureName, String groupName, JSONObject value) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(groupName, "groupName");
                        Intrinsics.checkNotNullParameter(value, "value");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.updateCustomUserFeature(featureName, groupName, value);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean updateCustomUserFeature(String featureName, String groupName, String value) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(groupName, "groupName");
                        Intrinsics.checkNotNullParameter(value, "value");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.updateCustomUserFeature(featureName, groupName, value);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final void getSingleDictFeatureAsync(String featureName, String businessName, Function1<? super JSONObject, Unit> callback, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            c1h0x.getSingleDictFeatureAsync(featureName, businessName, callback, jSONObject);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final void getSingleNumericFeatureAsync(String featureName, String businessName, Function1<? super Number, Unit> callback, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            c1h0x.getSingleNumericFeatureAsync(featureName, businessName, callback, jSONObject);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final void getSingleSeqFeatureAsync(String featureName, String businessName, Function1<? super JSONArray, Unit> callback, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            c1h0x.getSingleSeqFeatureAsync(featureName, businessName, callback, jSONObject);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final void getSingleStringFeatureAsync(String featureName, String businessName, Function1<? super String, Unit> callback, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            c1h0x.getSingleStringFeatureAsync(featureName, businessName, callback, jSONObject);
                        }
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean updateCustomSimpleFeature(String featureName, float f, String businessName, boolean z) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.updateCustomSimpleFeature(featureName, f, businessName, z);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean updateCustomSimpleFeature(String featureName, String value, String businessName, boolean z) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(value, "value");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.updateCustomSimpleFeature(featureName, value, businessName, z);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean updateCustomSimpleFeature(String featureName, JSONObject value, String businessName, boolean z) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(value, "value");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.updateCustomSimpleFeature(featureName, value, businessName, z);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.shopping.data.api.IECClientAIService
                    public final boolean updateCustomSimpleFeature(String featureName, JSONArray value, String businessName, boolean z) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(value, "value");
                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                        C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
                        if (c1h0x != null) {
                            return c1h0x.updateCustomSimpleFeature(featureName, value, businessName, z);
                        }
                        return false;
                    }
                };
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void requestShowSimilarProductGuide() {
                LIZ().requestShowSimilarProductGuide();
            }

            public final IECAnchorV3Service LIZ() {
                IECAnchorV3Service iECAnchorV3Service = this.LJ;
                if (iECAnchorV3Service != null) {
                    return iECAnchorV3Service;
                }
                Intrinsics.throwUninitializedPropertyAccessException("_anchorV3Service");
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECAnchorV3StoreService getAnchorV3StoreService() {
                IECAnchorV3StoreService iECAnchorV3StoreService = this.LJFF;
                if (iECAnchorV3StoreService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_anchorV3StoreService");
                    return null;
                }
                return iECAnchorV3StoreService;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<?> getBehaviorList() {
                ECBehaviorProvider.LIZ.getClass();
                return (List) ECBehaviorProvider.LIZJ.getValue();
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IMonitorService getMonitorService() {
                Lazy<MonitorService> lazy = MonitorService.LIZIZ;
                return MonitorService.LIZIZ.getValue();
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String getSearchSimilarBlackInstructionSchema() {
                return LIZ().getSearchSimilarBlackInstructionSchema();
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String getSearchSimilarWhiteInstructionSchema() {
                return LIZ().getSearchSimilarWhiteInstructionSchema();
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void removeBackViewAnimListener() {
                C0D7B.a.getClass();
                C0D7B.b = null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void agreeXiaoDianLaw() {
                AuthUtils authUtils = AuthUtils.LIZ;
                authUtils.getClass();
                AuthUtils.LIZIZ(authUtils, SourceType.XIAO_DIAN.getType(), null, 6);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final Map<String, Object> getBizComponentFetchers() {
                IECStoreService iECStoreService = (IECStoreService) ECServiceManager.INSTANCE.getService(IECStoreService.class);
                if (iECStoreService != null) {
                    return iECStoreService.getBizComponentFetchers();
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<?> getECGyroScopeImageBehavior() {
                ECBehaviorProvider.LIZ.getClass();
                return CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0wdD
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI createUI(LynxContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new ECGyroscopeImageViewForLynx(context);
                    }
                });
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void stopShowFloatInNextLifecycle() {
                IVideoFloatWindowAdapter liveWindowService;
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                    liveWindowService.stopShowFloatInNextLifecycle();
                }
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [X.0DSm] */
            /* JADX WARN: Type inference failed for: r0v12, types: [X.0DRo] */
            /* JADX WARN: Type inference failed for: r0v13, types: [X.0DRn] */
            /* JADX WARN: Type inference failed for: r0v14, types: [X.0DRq] */
            /* JADX WARN: Type inference failed for: r0v15, types: [X.0DRp] */
            /* JADX WARN: Type inference failed for: r0v16, types: [X.0DRi] */
            /* JADX WARN: Type inference failed for: r0v17, types: [X.0DRm] */
            /* JADX WARN: Type inference failed for: r0v18, types: [X.0DRk] */
            /* JADX WARN: Type inference failed for: r0v19, types: [X.0DRh] */
            /* JADX WARN: Type inference failed for: r0v20, types: [X.0DRj] */
            /* JADX WARN: Type inference failed for: r0v21, types: [X.0DRl] */
            static {
                C0DRX c0drx = new C0DRX();
                if (c0drx.LIZ == null) {
                    c0drx.LIZ = new Object() { // from class: X.0DRl
                    };
                }
                if (c0drx.LIZIZ == null) {
                    c0drx.LIZIZ = new Object() { // from class: X.0DRj
                    };
                }
                if (c0drx.LIZJ == null) {
                    c0drx.LIZJ = new Object() { // from class: X.0DRh
                    };
                }
                if (c0drx.LIZLLL == null) {
                    c0drx.LIZLLL = new Object() { // from class: X.0DRk
                    };
                }
                if (c0drx.LJ == null) {
                    c0drx.LJ = new Object() { // from class: X.0DRm
                    };
                }
                if (c0drx.LJFF == null) {
                    c0drx.LJFF = new Object() { // from class: X.0DRi
                    };
                }
                if (c0drx.LJI == null) {
                    c0drx.LJI = new Object() { // from class: X.0DRp
                    };
                }
                if (c0drx.LJII == null) {
                    c0drx.LJII = new Object() { // from class: X.0DRq
                    };
                }
                if (c0drx.LJIIIIZZ == null) {
                    c0drx.LJIIIIZZ = new Object() { // from class: X.0DRn
                    };
                }
                if (c0drx.LJIIIZ == null) {
                    c0drx.LJIIIZ = new Object() { // from class: X.0DRo
                    };
                }
                if (c0drx.LJIIJ == null) {
                    c0drx.LJIIJ = new C343670DSo() { // from class: X.0DSm
                    };
                }
                LJIILIIL = new C0DSU(c0drx.LIZ, c0drx.LIZIZ, c0drx.LIZJ, c0drx.LIZLLL, c0drx.LJ, c0drx.LJFF, c0drx.LJI, c0drx.LJII, c0drx.LJIIIIZZ, c0drx.LJIIIZ, c0drx.LJIIJ);
            }

            {
                C0DSU c0dsu = LJIILIIL;
                this.LIZ = c0dsu.LIZ.get();
                this.LJ = c0dsu.LIZIZ.get();
                this.LJFF = c0dsu.LIZJ.get();
                this.LIZIZ = c0dsu.LIZLLL.get();
                this.LIZJ = c0dsu.LJ.get();
                this.LIZLLL = c0dsu.LJFF.get();
                this.LJI = c0dsu.LJI.get();
                this.LJII = c0dsu.LJII.get();
                this.LJIIIIZZ = c0dsu.LJIIIIZZ.get();
                this.LJIIIZ = c0dsu.LJIIIZ.get();
                this.LJIIJ = c0dsu.LJIIJ.get();
                this.LJIIJJI = c0dsu.LJIIJJI.get();
                this.LJIIL = c0dsu.LJIIL.get();
                InterfaceC343440DRr interfaceC343440DRr = this.LIZ;
                if (interfaceC343440DRr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_bridgeProvider");
                    interfaceC343440DRr = null;
                }
                interfaceC343440DRr.LIZ();
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void reportAndRemoveDurationMonitor(String str) {
                CommerceMonitorManager.INSTANCE.reportAndRemoveDurationMonitor(str);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void addBannerHideListener(Function1<? super String, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                C0D7C.LIZIZ = new WeakReference<>(listener);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void addBannerShowListener(Function3<? super JSONObject, ? super String, ? super Boolean, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                C0D7C.LIZ = new WeakReference<>(listener);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String createDurationMonitor(String monitorSceneName) {
                Intrinsics.checkNotNullParameter(monitorSceneName, "monitorSceneName");
                return CommerceMonitorManager.INSTANCE.createDurationMonitor(monitorSceneName);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final RecyclerView.OnScrollListener getECFpsPerformanceMonitor(String sceneName) {
                Intrinsics.checkNotNullParameter(sceneName, "sceneName");
                return new RecyclerViewPerformanceMonitor(sceneName);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void addBackViewAnimListener(Function1<? super Boolean, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                C317330CPg c317330CPg = C0D7B.a;
                WeakReference<Function1<Boolean, Unit>> weakReference = new WeakReference<>(listener);
                c317330CPg.getClass();
                C0D7B.b = weakReference;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean hideTaskBanner(String str) {
                boolean z = false;
                if (str != null) {
                    Map<String, C337640D5j> map2 = C337640D5j.i;
                    C337640D5j c337640D5j = (C337640D5j) ((LinkedHashMap) map2).get(str);
                    if (c337640D5j != null) {
                        c337640D5j.release();
                        z = true;
                    }
                    map2.remove(str);
                }
                return z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
            @Override // com.bytedance.android.shopping.api.IEShoppingService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.android.shopping.api.HookSchemaResult hookLiveSchema(java.lang.String r13) {
                /*
                    Method dump skipped, instructions count: 372
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0DRW.hookLiveSchema(java.lang.String):com.bytedance.android.shopping.api.HookSchemaResult");
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IInflowFeedCouponUrgeView newCouponUrgeView(Context context, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void showSearchSimilarAuthorizationDialog(Context context, String str) {
                LIZ().showSearchSimilarAuthorizationDialog(context, str);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean checkNeedPrefetch(String schema, boolean z) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                NativePrefetchUtil.INSTANCE.getClass();
                return NativePrefetchUtil.LIZ(schema, z, true);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean checkQrcodePromotionSource(Context context, String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return LIZ().checkQrcodePromotionSource(context, result);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<Object> ecBehaviorAdd(Context context, String str) {
                ECBehaviorProvider.LIZ.getClass();
                return ECBehaviorProvider.LIZ(str, false);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String lynxPrefetch(String schema, JSONObject commonProps) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(commonProps, "commonProps");
                NativePrefetchUtil.INSTANCE.getClass();
                return NativePrefetchUtil.LJIIL(schema, commonProps, null, false, false, false, null);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void openThirdPlatform(Activity activity, ThirdParam thirdParam) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(thirdParam, "thirdParam");
                OpenThirdPlatformUtil.LIZ.getClass();
                OpenThirdPlatformUtil.LIZIZ(activity, thirdParam, null, null);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void switchBannerVisible(String str, boolean z) {
                View view;
                int i;
                if (str != null && (view = (View) ((LinkedHashMap) C337640D5j.i).get(str)) != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    view.setVisibility(i);
                }
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final HashMap<String, String> webPrefetch(String schema, JSONObject commonProps) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(commonProps, "commonProps");
                NativePrefetchUtil.INSTANCE.getClass();
                return NativePrefetchUtil.LJIILL(schema, null, commonProps);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void startShowFloatInNextLifecycle(Activity activity, ECFloatExtra extra) {
                IAdapterService iAdapterService;
                IVideoFloatWindowAdapter liveWindowService;
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (activity != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                    FloatExtra floatExtra = new FloatExtra();
                    floatExtra.setRequestPage(extra.getRequestPage());
                    floatExtra.setEnterRoomId(extra.getEnterRoomId());
                    floatExtra.setMobParams(extra.getMobParams());
                    floatExtra.setParams(extra.getParams());
                    liveWindowService.startShowFloatInNextLifecycle(activity, floatExtra);
                }
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final View createCouponView(Context context, List<CouponServiceVO> coupons) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(coupons, "coupons");
                C2162808Sp c2162808Sp = new C2162808Sp(context);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(coupons, 10));
                for (CouponServiceVO couponServiceVO : coupons) {
                    arrayList.add(new C2163008Sr(couponServiceVO.getType(), couponServiceVO.getTag(), couponServiceVO.getTagHeader(), couponServiceVO.getId(), 16));
                }
                c2162808Sp.LIZ(arrayList);
                return c2162808Sp;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String toastIfAutoApplyCoupon(PromotionProductStruct promotionProductStruct, Context context) {
                InnerFlowExtra innerFlowExtra;
                AutoApplyCouponInfo autoApplyCouponInfo;
                String desc;
                boolean z;
                String autoApplyCouponInfo2;
                PromotionProductPrivilegesStruct privilegeInfo;
                PromotionProductCouponsStruct coupons;
                List<CommerceGoodCoupon> autoApplyCoupons;
                CommerceGoodCoupon commerceGoodCoupon;
                String extra;
                if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (coupons = privilegeInfo.getCoupons()) != null && (autoApplyCoupons = coupons.getAutoApplyCoupons()) != null && (commerceGoodCoupon = (CommerceGoodCoupon) CollectionsKt___CollectionsKt.firstOrNull((List) autoApplyCoupons)) != null && (extra = commerceGoodCoupon.getExtra()) != null) {
                    try {
                        innerFlowExtra = (InnerFlowExtra) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<InnerFlowExtra>() { // from class: X.0DRc
                        }.getType());
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro101", "toaifautapp1cou1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                } else {
                    innerFlowExtra = null;
                }
                if (innerFlowExtra != null && (autoApplyCouponInfo2 = innerFlowExtra.getAutoApplyCouponInfo()) != null) {
                    try {
                        autoApplyCouponInfo = (AutoApplyCouponInfo) GsonProtectorUtils.fromJson(new Gson(), autoApplyCouponInfo2, new TypeToken<AutoApplyCouponInfo>() { // from class: X.0DRb
                        }.getType());
                    } catch (JsonSyntaxException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.pro101", "toaifautapp1cou1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e2);
                    }
                } else {
                    autoApplyCouponInfo = null;
                }
                boolean z2 = false;
                if (autoApplyCouponInfo != null && (desc = autoApplyCouponInfo.getDesc()) != null) {
                    if (desc.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                    }
                }
                String str = "";
                if (!z2) {
                    return "";
                }
                Intrinsics.checkNotNullParameter(autoApplyCouponInfo, "autoApplyCouponInfo");
                C0DRY c0dry = new C0DRY();
                String couponId = autoApplyCouponInfo.getCouponId();
                if (couponId == null) {
                    couponId = "";
                }
                c0dry.b = couponId;
                String couponType = autoApplyCouponInfo.getCouponType();
                if (couponType == null) {
                    couponType = "";
                }
                c0dry.c = couponType;
                String desc2 = autoApplyCouponInfo.getDesc();
                if (desc2 == null) {
                    desc2 = "";
                }
                c0dry.a = desc2;
                C0D93.LIZJ(c0dry, context, null);
                new StringBuilder();
                String textPrefix = autoApplyCouponInfo.getTextPrefix();
                if (textPrefix == null) {
                    textPrefix = "";
                }
                String desc3 = autoApplyCouponInfo.getDesc();
                if (desc3 == null) {
                    desc3 = "";
                }
                String textSuffix = autoApplyCouponInfo.getTextSuffix();
                if (textSuffix != null) {
                    str = textSuffix;
                }
                return O.C(textPrefix, desc3, str);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String showTaskBanner(Context context, Map<String, ? extends Object> map2, FrameLayout frameLayout) {
                return C337650D5k.LIZ(context, map2, frameLayout);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<Object> ecBehaviorAdd(Context context, String str, boolean z) {
                ECBehaviorProvider.LIZ.getClass();
                return ECBehaviorProvider.LIZ(str, z);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IAnchorV3ShareBtn getAnchorV3ShareBtn(AnchorV3Param mParam, PromotionProductStruct mPromotion, View mShareBtn) {
                Intrinsics.checkNotNullParameter(mParam, "mParam");
                Intrinsics.checkNotNullParameter(mPromotion, "mPromotion");
                Intrinsics.checkNotNullParameter(mShareBtn, "mShareBtn");
                return new C0D9A(mParam, mPromotion, mShareBtn);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void startOrStopMetricDurationMonitor(boolean z, String str, String metricName) {
                Intrinsics.checkNotNullParameter(metricName, "metricName");
                if (z) {
                    CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(str, metricName);
                } else {
                    CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(str, metricName);
                }
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<?> getImageBehaviors(String bizTag, String sceneTag, String url) {
                Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                Intrinsics.checkNotNullParameter(url, "url");
                ECBehaviorProvider eCBehaviorProvider = ECBehaviorProvider.LIZ;
                String[] strArr = {bizTag, sceneTag};
                Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                eCBehaviorProvider.getClass();
                return ECBehaviorProvider.LIZIZ(strArr, mapEmptyMap, url, false, false);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void preloadLayout(Context context, List<Integer> layoutResId, boolean z) {
                InflateTransaction inflateTransactionAsyncInflate;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(layoutResId, "layoutResId");
                if (z) {
                    AsyncInflaterImpl asyncInflaterImpl = ShoppingAsyncInflater.Companion.get(context).a;
                    if (asyncInflaterImpl != null) {
                        inflateTransactionAsyncInflate = new C344040DTz(asyncInflaterImpl, true, true);
                    } else {
                        inflateTransactionAsyncInflate = new InflateTransaction() { // from class: X.0DRe
                            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
                            public final InflateTransaction addTarget(int i) {
                                return this;
                            }

                            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
                            public final InflateTransaction addTarget(int i, int i2) {
                                return this;
                            }

                            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
                            public final InflateTransaction addTarget(int i, int i2, String name) {
                                Intrinsics.checkNotNullParameter(name, "name");
                                return this;
                            }

                            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
                            public final InflateTransaction addTarget(int i, String name) {
                                Intrinsics.checkNotNullParameter(name, "name");
                                return this;
                            }

                            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
                            public final void commit() {
                            }
                        };
                    }
                } else {
                    inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(context).asyncInflate();
                }
                Iterator<T> it = layoutResId.iterator();
                while (it.hasNext()) {
                    inflateTransactionAsyncInflate.addTarget(((Number) it.next()).intValue());
                }
                inflateTransactionAsyncInflate.commit();
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final View getViewByAsyncInflater(Context context, int i, ViewGroup viewGroup, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                return ShoppingAsyncInflater.Companion.get(context).getView(i, viewGroup, z);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean onGetQrScanResult(String result, int i, int i2, String str) {
                Intrinsics.checkNotNullParameter(result, "result");
                return ECOpenQRCodeScanner.Companion.onGetQrResult(result, i, i2, str);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void showAwemeDetailLynxWidget(Context context, String taskRequestParams, Function1<? super JSONObject, Unit> function1, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(taskRequestParams, "taskRequestParams");
                IECAnchorV3Service iECAnchorV3ServiceLIZ = LIZ();
                if (iECAnchorV3ServiceLIZ != null) {
                    iECAnchorV3ServiceLIZ.showAwemeDetailLynxWidget(context, taskRequestParams, function1, viewGroup);
                }
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void enterGalleryViewer(int i, View view, List<? extends GalleryMediaModel> model, Function0<Unit> dismissListener) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
                LIZ().enterGalleryViewer(i, view, model, dismissListener);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void checkLawHint(Context context, long j, Map<String, String> map2, Function2<? super Boolean, ? super Boolean, Unit> callback) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(callback, "callback");
                String str3 = "";
                if (map2 == null || (str = map2.get("carrier_source")) == null) {
                    str = "";
                }
                C0DRL.e = str;
                if (map2 != null && (str2 = map2.get("ecom_entrance_form")) != null) {
                    str3 = str2;
                }
                C0DRL.d = str3;
                if (j == SourceType.LIVEROOM.getType()) {
                    AuthUtils.LIZ.getClass();
                    AuthUtils.LIZ(context, j, null, callback);
                } else if (C336090Czk.LIZ()) {
                    callback.invoke(Boolean.TRUE, Boolean.FALSE);
                } else {
                    AuthUtils.LIZ.getClass();
                    AuthUtils.LIZ(context, j, null, callback);
                }
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<?> getImageBehaviors(String bizTag, String sceneTag, Map<String, ? extends Object> monitorParams, String url, boolean z) {
                Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                Intrinsics.checkNotNullParameter(monitorParams, "monitorParams");
                Intrinsics.checkNotNullParameter(url, "url");
                String[] strArr = {bizTag, sceneTag};
                ECBehaviorProvider.LIZ.getClass();
                return ECBehaviorProvider.LIZIZ(strArr, monitorParams, url, false, z);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void jumpToPlaceOrder(FragmentActivity activity, ECOrderTrackerData trackerData, ProductPurchaseInfo purchaseInfo, ProductDetailPageParams productDetailPageParams, BtmItemBuilder btmItemBuilder, ILogClickBuyButtonCallback iLogClickBuyButtonCallback, Function1<? super SkuProductDetailInfo, Unit> function1) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(trackerData, "trackerData");
                Intrinsics.checkNotNullParameter(purchaseInfo, "purchaseInfo");
                LIZ().jumpToPlaceOrder(activity, trackerData, purchaseInfo, productDetailPageParams, btmItemBuilder, null, iLogClickBuyButtonCallback, function1);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void openTaobao(Context fromAct, String str, String str2, String str3, String str4, String str5, String str6, Function2<? super Boolean, ? super Boolean, Unit> function2) {
                Intrinsics.checkNotNullParameter(fromAct, "fromAct");
                Intrinsics.checkNotNull(str);
                C1333980ki1.LIZJ(fromAct, str, str2, str3, str4, str5, str6, function2);
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void doOnAddCartClicked(PromotionProductStruct promotion, AddCartListener addCartListener, Context context, Fragment fragment, String str, String str2, String str3, String str4, Boolean bool, String str5, BtmModel btmModel) {
                String promotionId;
                String productId;
                String str6;
                boolean z;
                String str7 = str2;
                String str8 = str5;
                String str9 = str4;
                String str10 = str;
                Intrinsics.checkNotNullParameter(promotion, "promotion");
                Intrinsics.checkNotNullParameter(context, "context");
                ActivityVO activityVOLIZJ = C339470DCk.LIZJ(promotion);
                C0D9M c0d9m = C0D9M.LIZ;
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                PromotionProductBaseStruct baseInfo = promotion.getBaseInfo();
                String str11 = "";
                if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
                    promotionId = "";
                }
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(promotionId);
                ECUserService eCUserService = ECUserService.INSTANCE;
                String currentUserId = eCUserService.getCurrentUserId();
                String currentSecUserId = eCUserService.getCurrentSecUserId();
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[1];
                if (str10 == null) {
                    str10 = "";
                }
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("live_room_id", str10);
                String promotionId2 = null;
                AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = new AnchorV3PromotionRequestParam(listListOf, null, null, "", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr)), "source_page", null, currentUserId, currentSecUserId, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Boolean.FALSE, null, 0, null, false, null, "", false, false, null, 0, 0, null, null, null, null);
                PromotionProductBaseStruct baseInfo2 = promotion.getBaseInfo();
                if (baseInfo2 != null) {
                    productId = baseInfo2.getProductId();
                } else {
                    productId = null;
                }
                PromotionProductBaseStruct baseInfo3 = promotion.getBaseInfo();
                if (baseInfo3 != null) {
                    promotionId2 = baseInfo3.getPromotionId();
                }
                if (str3 == null) {
                    str6 = "";
                } else {
                    str6 = str3;
                }
                if (str9 == null) {
                    str9 = "";
                }
                JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[3];
                if (str8 == null) {
                    str8 = "";
                }
                jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", str8);
                if (str7 == null) {
                    str7 = "";
                }
                jSONObjectEnvPairArr2[1] = JsonDslUtilKt.objto("group_id", str7);
                if (str3 != null) {
                    str11 = str3;
                }
                jSONObjectEnvPairArr2[2] = JsonDslUtilKt.objto("authorId", str11);
                AnchorV3Param anchorV3Param = new AnchorV3Param(anchorV3PromotionRequestParam, promotion, productId, null, promotionId2, str6, str9, null, null, null, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2)), null, null, null, null, false, null, null, 0, null, null, null, "", "", "", "", false, null, null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, "", false, null, null, false);
                if (activityVOLIZJ.getActivityType() == 1 && activityVOLIZJ.isOnActivity()) {
                    z = true;
                } else {
                    z = false;
                }
                C0D9M.LIZ(c0d9m, context, fragment, supportFragmentManager, anchorV3Param, z, promotion, btmModel, new C0D9R(addCartListener));
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void onClickAddShopCartBtn(Fragment fragment, AnchorV3Param anchorV3Param, ProductDetailPageParams productDetailPageParams, boolean z, boolean z2, PromotionProductStruct promotionProductStruct, String str, BtmModel btmModel, InflowFeedPageParams inflowFeedPageParams, MallFeedActionParams mallFeedActionParams, SkuRestoreState skuRestoreState, Function1<? super SkuRestoreState, Unit> function1, Function1<? super SkuProductDetailInfo, Unit> function12) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                C0D9M.LIZIZ(C0D9M.LIZ, fragment, anchorV3Param, productDetailPageParams, z, z2, promotionProductStruct, str, btmModel, inflowFeedPageParams, mallFeedActionParams, skuRestoreState, function1, function12, null, 8192);
            }
        });
        map.put(IPDPExpandedService.class, C328100Cmr.LIZIZ);
        map.put(IECStoreService.class, new ECStoreService());
        map.put(IECWindowService.class, new IECWindowService() { // from class: X.0NX4
            {
                ECRouterManager eCRouterManager = ECRouterManager.INSTANCE;
                eCRouterManager.addRouter(new ECWindowRouter());
                eCRouterManager.addRouter(new ECWindowSearchRouter());
                eCRouterManager.addRouter(new IECRouter() { // from class: X.0NmX
                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    public final String schema() {
                        return "goods/window/innerflow";
                    }

                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    public final boolean supportDeepLink() {
                        return IECRouter.DefaultImpls.supportDeepLink(this);
                    }

                    @Override // com.bytedance.android.ec.base.router.IECRouter
                    public final boolean open(Context context, Uri uri, boolean z) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        int i = ECWindowInnerFlowActivity.f;
                        CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreated(context, z, null, new ALambdaS487S0200000_14(uri, context, 85), AFLambdaS311S0000000_14.get$arr$(485));
                        return true;
                    }
                });
            }

            @Override // com.bytedance.android.ec.window.api.IECWindowService
            public final void onStoreEntranceShow() {
                Object shopSetting;
                ECWindowNetPreLoadManager value = ECWindowNetPreLoadManager.LIZIZ.getValue();
                value.getClass();
                if (System.currentTimeMillis() - value.LIZ > 90000) {
                    value.LIZ = System.currentTimeMillis();
                    Lazy lazy = ECWindowSettings.LIZ;
                    Unit unit = null;
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            shopSetting = OptSettingManager.getShopSetting("ec_shop_domain_preload_config", ExperimentEntityUtiilKt.setting("ec_shop_domain_preload_config", JsonElement.class, null, Setting.INSTANCE.isSticky()));
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_domain_preload_config", JsonElement.class, null, Setting.INSTANCE.isSticky());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.set.ECWindowSettings", "getsho3dom2pre5con7", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = null;
                    }
                    JsonElement jsonElement = (JsonElement) shopSetting;
                    if (jsonElement != null) {
                        try {
                            List<String> shopCoreHost = ((WindowDomainPreloadConfig) GsonHelper.get().fromJson(jsonElement, WindowDomainPreloadConfig.class)).getShopCoreHost();
                            if (shopCoreHost != null) {
                                Iterator<T> it = shopCoreHost.iterator();
                                while (it.hasNext()) {
                                    C680502eO.LIZ((String) it.next());
                                }
                                unit = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.wi.sho1.pre3.ecw8", "predom", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                }
            }
        });
        map.put(IAdapterService.class, new LiveAdapterService());
        map.put(InterfaceC335820CzJ.class, new ECShopPrefetchStarter());
        ServiceRegistry_eccore.inject(map);
    }
}
