package com.bytedance.android.ecom_service.generated;

import X.C0NHY;
import X.C0O37;
import X.C0O70;
import X.C0O7J;
import X.C0O7K;
import X.C0O7N;
import X.C0O7Y;
import X.C0O81;
import X.C20550815Mx;
import X.C351330DjE;
import X.C595750NIc;
import X.C599250NVo;
import X.C618280O6t;
import X.C618300O6v;
import X.InterfaceC2326061Fub;
import X.InterfaceC335820CzJ;
import X.InterfaceC589740Mxt;
import X.InterfaceC594300NCn;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IECCommodityNoFilterUploadCallBack;
import com.bytedance.android.ec.adapter.api.IFloatLiveWindow;
import com.bytedance.android.ec.adapter.api.IFragmentDispatcher;
import com.bytedance.android.ec.adapter.api.ILIvePerformanceAdapter;
import com.bytedance.android.ec.adapter.api.IUxTracerAdapter;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.api.auth.IECNewAuthReport;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider;
import com.bytedance.android.ec.adapter.api.messagev2.IMessageManagerService;
import com.bytedance.android.ec.adapter.api.model.msg.AbsECLiveMessage;
import com.bytedance.android.ec.adapter.api.net.IECNetMonitorService;
import com.bytedance.android.ec.adapter.api.net.NetTimingData;
import com.bytedance.android.ec.adapter.api.performance.ECBasePerformanceStrategyTask;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.base.pdp.PDPPreloadStrategy;
import com.bytedance.android.ec.base.plugin.IHookResources;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.IECPendantStateListener;
import com.bytedance.android.ec.common.api.IECPendantStateService;
import com.bytedance.android.ec.common.api.IEShoppingCommonService;
import com.bytedance.android.ec.common.api.IExplainChangeListener;
import com.bytedance.android.ec.common.api.IGetExplainPromotion;
import com.bytedance.android.ec.common.api.IListenerHandle;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.IPageStateListener;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.api.IPageStateService;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.common.api.RoomInfo;
import com.bytedance.android.ec.common.api.abilities.AddCartOptional;
import com.bytedance.android.ec.common.api.abilities.AddCartRequired;
import com.bytedance.android.ec.common.api.abilities.AddCartResult;
import com.bytedance.android.ec.common.api.abilities.CollectCallback;
import com.bytedance.android.ec.common.api.abilities.CollectOptional;
import com.bytedance.android.ec.common.api.abilities.CollectRequired;
import com.bytedance.android.ec.common.api.abilities.ECShareResources;
import com.bytedance.android.ec.common.api.abilities.EnterCartCallback;
import com.bytedance.android.ec.common.api.abilities.EnterCartOptional;
import com.bytedance.android.ec.common.api.abilities.EnterCartRequired;
import com.bytedance.android.ec.common.api.abilities.IMCallback;
import com.bytedance.android.ec.common.api.abilities.IMOptional;
import com.bytedance.android.ec.common.api.abilities.IMRequired;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilities;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilitiesAdapter;
import com.bytedance.android.ec.common.api.abilities.OrderOptional;
import com.bytedance.android.ec.common.api.abilities.OrderRequired;
import com.bytedance.android.ec.common.api.abilities.PDPAction;
import com.bytedance.android.ec.common.api.abilities.PDPOptional;
import com.bytedance.android.ec.common.api.abilities.PDPRequired;
import com.bytedance.android.ec.common.api.abilities.PDPResult;
import com.bytedance.android.ec.common.api.abilities.SKUCallback;
import com.bytedance.android.ec.common.api.abilities.SKUOptional;
import com.bytedance.android.ec.common.api.abilities.SKURequired;
import com.bytedance.android.ec.common.api.abilities.ShareCallback;
import com.bytedance.android.ec.common.api.abilities.ShareOptional;
import com.bytedance.android.ec.common.api.abilities.ShareRequired;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.domainselect.IDomainSelect;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.order.IOpenOrderSchemaHelper;
import com.bytedance.android.ec.common.api.order.IOrderSchemaService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.host.api.account.IECAccountChangeListener;
import com.bytedance.android.ec.host.api.account.IHostAccountService;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.host.api.btm.IECBTMService;
import com.bytedance.android.ec.host.api.contact.IECContactService;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.host.api.core.api.IECLynxCardService;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.host.api.core.api.IECRouterService;
import com.bytedance.android.ec.host.api.core.api.ImagePreloadConfig;
import com.bytedance.android.ec.host.api.download.IDownloadListener;
import com.bytedance.android.ec.host.api.download.IECDownloadAppService;
import com.bytedance.android.ec.host.api.fresco.DownloadImageCallback;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.host.api.fresco.FrescoCallback;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.host.api.hunter.IECHunterPopupService;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieCardCallback;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider;
import com.bytedance.android.ec.host.api.hybrid.IECForestHostService;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.host.api.hybrid.IECLynxHostService;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.im.IECIMService;
import com.bytedance.android.ec.host.api.im.IECSharePanelToShareImageService;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.host.api.media.IChooseMediaAbility;
import com.bytedance.android.ec.host.api.media.IUploadFileAbility;
import com.bytedance.android.ec.host.api.media.IUploadMediaFileAbility;
import com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility;
import com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility;
import com.bytedance.android.ec.host.api.mini.IECHostMiniAppService;
import com.bytedance.android.ec.host.api.net.IECHostNetService;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.order.IOrderShowOffService;
import com.bytedance.android.ec.host.api.player.ECVideoPlayState;
import com.bytedance.android.ec.host.api.player.IHostAudioMuteService;
import com.bytedance.android.ec.host.api.player.IHostMuteStatusChangeListener;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateListener;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService;
import com.bytedance.android.ec.host.api.plugin.IECLivePluginService;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.host.api.search.IECHostSearchService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.share.IECSaveQrCodeService;
import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.android.ec.host.api.split.IECChangeOrientationListener;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService;
import com.bytedance.android.ec.host.api.ug.IECUGHostService;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import com.bytedance.android.ec.innerflow.di.IECInnerFlowDetailService;
import com.bytedance.android.ec.innerflow.di.IECInnerFlowService;
import com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard;
import com.bytedance.android.ec.live.api.commerce.IHostCommerceService;
import com.bytedance.android.ec.live.api.commerce.ISendCoupon;
import com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.ec.live.api.commerce.drawer.Router;
import com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayService;
import com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams;
import com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLogAbility;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowWidgetAbility;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECAddCartExtraParams;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuSchemaModel;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.sdk.IECSdkInfoService;
import com.bytedance.android.ec.sdk.plugin.IClassPreloadService;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.ec.store.api.IShopEventListener;
import com.bytedance.android.ec.store.api.ITabKitEventListener;
import com.bytedance.android.ec.window.api.IECWindowService;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams;
import com.bytedance.android.shopping.api.AliTradeCallback;
import com.bytedance.android.shopping.api.AppLifecycleObserver;
import com.bytedance.android.shopping.api.ECFloatExtra;
import com.bytedance.android.shopping.api.HookSchemaResult;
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
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.AddressUpdateDialogConfig;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorInnerFlowService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3StoreService;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IECBdTuringCallback;
import com.bytedance.android.shopping.api.host.IECCertService;
import com.bytedance.android.shopping.api.host.IECGeckoHostService;
import com.bytedance.android.shopping.api.host.IECLightMissionService;
import com.bytedance.android.shopping.api.host.IECMarketingService;
import com.bytedance.android.shopping.api.host.IECOrderListHostService;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IECWindowHostFeedService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService;
import com.bytedance.android.shopping.api.host.downgrade.IECDowngradeService;
import com.bytedance.android.shopping.api.host.feed.IECFeedHostService;
import com.bytedance.android.shopping.api.host.store.IECStoreHostService;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentRegistry;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoService;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService;
import com.bytedance.android.shopping.api.ligo.strategy.LigoEventProcessPluginInfo;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventProcessRuleDsl;
import com.bytedance.android.shopping.api.playback.IVideoPlaybackService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.data.api.IECCartService;
import com.bytedance.android.shopping.data.api.IECClientAIService;
import com.bytedance.android.shopping.data.api.IECOrderListService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import com.bytedance.android.shopping.data.api.IECYataService;
import com.bytedance.android.shopping.feed.model.InflowFeedPageParams;
import com.bytedance.android.shopping.model.CouponServiceVO;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class DefaultServiceCollector {
    public static void inject(Map<Class, Object> map) {
        map.put(InterfaceC589740Mxt.class, new InterfaceC589740Mxt() { // from class: X.0N4X
            @Override // X.InterfaceC589740Mxt
            public final Map<String, BufferedDiskCache> LIZIZ() {
                InterfaceC589740Mxt.LIZ.getClass();
                return C589730Mxs.LIZIZ;
            }

            @Override // X.InterfaceC589740Mxt
            public final void LIZJ(SimpleDraweeView draweeView, List imageRequests, Object obj) {
                Intrinsics.checkNotNullParameter(draweeView, "draweeView");
                Intrinsics.checkNotNullParameter(imageRequests, "imageRequests");
            }

            @Override // X.InterfaceC589740Mxt
            public final boolean LIZ(String url, String bizTag, String sceneTag, Function1 function1) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                return false;
            }

            @Override // X.InterfaceC589740Mxt
            public final Pair<List<ImageRequest>, Object> prepareImageRequest(String url, String bizTag, String sceneTag, Function0<? extends Map<String, ?>> function0) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                return null;
            }

            @Override // X.InterfaceC589740Mxt
            public final void LJ(List images, Priority priority, String bizTag, String sceneTag, HashMap monitor, String str) {
                Intrinsics.checkNotNullParameter(images, "images");
                Intrinsics.checkNotNullParameter(priority, "priority");
                Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
            }

            @Override // X.InterfaceC589740Mxt
            public final boolean LIZLLL(SimpleDraweeView draweeView, ControllerListener<? super ImageInfo> controllerListener, String url, String str, String str2, HashMap<String, Object> monitor, String str3, Function0<? extends Map<String, ?>> function0) {
                Intrinsics.checkNotNullParameter(draweeView, "draweeView");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                return false;
            }

            @Override // X.InterfaceC589740Mxt
            public final void LJFF(String imageUrl, Priority priority, String bizTag, String sceneTag, HashMap<String, Object> monitor, boolean z, String str, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                Intrinsics.checkNotNullParameter(priority, "priority");
                Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
            }
        });
        map.put(IECHostUserService.class, new C0O7Y());
        map.put(IECDownloadAppService.class, new IECDownloadAppService() { // from class: X.0NBv
            @Override // com.bytedance.android.ec.host.api.download.IECDownloadAppService
            public final void cancelDownloadApp(Context context, JSONObject jSONObject, IDownloadListener iDownloadListener) {
            }

            @Override // com.bytedance.android.ec.host.api.download.IECDownloadAppService
            public final void downloadApp(Context context, JSONObject jSONObject, IDownloadListener iDownloadListener) {
            }

            @Override // com.bytedance.android.ec.host.api.download.IECDownloadAppService
            public final void subscribeApp(Context context, JSONObject jSONObject, IDownloadListener iDownloadListener) {
            }

            @Override // com.bytedance.android.ec.host.api.download.IECDownloadAppService
            public final void unsubscribeApp(Context context, JSONObject jSONObject, IDownloadListener iDownloadListener) {
            }
        });
        map.put(IHookResources.class, new IHookResources() { // from class: X.0O7E
            @Override // com.bytedance.android.ec.base.plugin.IHookResources
            public final boolean hookResources(Context context) {
                return false;
            }
        });
        map.put(IShoppingAbilitiesAdapter.class, new IShoppingAbilitiesAdapter() { // from class: X.0O7A
            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilitiesAdapter
            public final void preloadPdpBySchema(Context context, String str, PDPPreloadStrategy pDPPreloadStrategy, boolean z) {
            }
        });
        map.put(IECRouterService.class, new IECRouterService() { // from class: X.0O3D
            @Override // com.bytedance.android.ec.host.api.core.api.IECRouterService
            public final boolean match(Uri uri, boolean z) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECRouterService
            public final boolean open(Context context, Uri uri, boolean z, boolean z2) {
                return false;
            }
        });
        map.put(IECHostNetService.class, new C595750NIc());
        map.put(IEShoppingService.class, new IEShoppingService() { // from class: X.0DRV
            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void addBackViewAnimListener(Function1<? super Boolean, Unit> function1) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void addBannerHideListener(Function1<? super String, Unit> function1) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void addBannerShowListener(Function3<? super JSONObject, ? super String, ? super Boolean, Unit> function3) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void agreeXiaoDianLaw() {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void checkLawHint(Context context, long j, Map<String, String> map2, Function2<? super Boolean, ? super Boolean, Unit> function2) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean checkNeedPrefetch(String str, boolean z) {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean checkQrcodePromotionSource(Context context, String str) {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void clearRoomLifecycleData() {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final View createCouponView(Context context, List<CouponServiceVO> list) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String createDurationMonitor(String str) {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void doOnAddCartClicked(PromotionProductStruct promotionProductStruct, AddCartListener addCartListener, Context context, Fragment fragment, String str, String str2, String str3, String str4, Boolean bool, String str5, BtmModel btmModel) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<Object> ecBehaviorAdd(Context context, String str) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<Object> ecBehaviorAdd(Context context, String str, boolean z) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void enterGalleryViewer(int i, View view, List<? extends GalleryMediaModel> list, Function0<Unit> function0) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECAnchorInnerFlowService getAnchorInnerService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECAnchorV3Service getAnchorV3Service() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IAnchorV3ShareBtn getAnchorV3ShareBtn(AnchorV3Param anchorV3Param, PromotionProductStruct promotionProductStruct, View view) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECAnchorV3StoreService getAnchorV3StoreService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final AppLifecycleObserver getAppLifecycleObserver() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<?> getBehaviorList() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final Map<String, Object> getBizComponentFetchers() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECBuyNowService getBuyNowService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECCartService getCartService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final InterfaceC357400Dt1 getCollectService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECBoughtService getECBoughtService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECClientAIService getECClientAIService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final RecyclerView.OnScrollListener getECFpsPerformanceMonitor(String str) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<?> getECGyroScopeImageBehavior() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECMallService getECMallService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECVisualSearchService getECVisualSearchService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IFullScreenMallService getFullScreenMallService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<?> getImageBehaviors(String str, String str2, String str3) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final List<?> getImageBehaviors(String str, String str2, Map<String, ?> map2, String str3, boolean z) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECMallService getMallService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IMonitorService getMonitorService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECOrderListService getOrderListService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String getSearchSimilarBlackInstructionSchema() {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String getSearchSimilarWhiteInstructionSchema() {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECSkuYataService getSkuYataService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final View getViewByAsyncInflater(Context context, int i, ViewGroup viewGroup, boolean z) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IECYataService getYataService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean hideTaskBanner(String str) {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final HookSchemaResult hookLiveSchema(String str) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void jumpToPlaceOrder(FragmentActivity fragmentActivity, ECOrderTrackerData eCOrderTrackerData, ProductPurchaseInfo productPurchaseInfo, ProductDetailPageParams productDetailPageParams, BtmItemBuilder btmItemBuilder, ILogClickBuyButtonCallback iLogClickBuyButtonCallback, Function1<? super SkuProductDetailInfo, Unit> function1) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String lynxPrefetch(String str, JSONObject jSONObject) {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final IInflowFeedCouponUrgeView newCouponUrgeView(Context context, int i) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void onClickAddShopCartBtn(Fragment fragment, AnchorV3Param anchorV3Param, ProductDetailPageParams productDetailPageParams, boolean z, boolean z2, PromotionProductStruct promotionProductStruct, String str, BtmModel btmModel, InflowFeedPageParams inflowFeedPageParams, MallFeedActionParams mallFeedActionParams, SkuRestoreState skuRestoreState, Function1<? super SkuRestoreState, Unit> function1, Function1<? super SkuProductDetailInfo, Unit> function12) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean onGetQrScanResult(String str, int i, int i2, String str2) {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void openTaobao(Context context, String str, String str2, String str3, String str4, String str5, String str6, Function2<? super Boolean, ? super Boolean, Unit> function2) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void openThirdPlatform(Activity activity, ThirdParam thirdParam) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void preloadLayout(Context context, List<Integer> list, boolean z) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void removeBackViewAnimListener() {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void reportAndRemoveDurationMonitor(String str) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void requestShowSimilarProductGuide() {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final boolean shouldShowSaasCouponUrge() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void showAwemeDetailLynxWidget(Context context, String str, Function1<? super JSONObject, Unit> function1, ViewGroup viewGroup) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void showSearchSimilarAuthorizationDialog(Context context, String str) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String showTaskBanner(Context context, Map<String, ?> map2, FrameLayout frameLayout) {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void startOrStopMetricDurationMonitor(boolean z, String str, String str2) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void startShowFloatInNextLifecycle(Activity activity, ECFloatExtra eCFloatExtra) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void stopShowFloatInNextLifecycle() {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final void switchBannerVisible(String str, boolean z) {
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final String toastIfAutoApplyCoupon(PromotionProductStruct promotionProductStruct, Context context) {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.IEShoppingService
            public final HashMap<String, String> webPrefetch(String str, JSONObject jSONObject) {
                return null;
            }
        });
        map.put(IVisitUnit.class, new IVisitUnit() { // from class: X.0Dw7
            @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
            public final void hookToDirectCall(String str, Function0<? extends JSONObject> function0) {
            }

            @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
            public final void hookToRequest(String str, Function0<? extends JSONObject> function0) {
            }

            @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
            public final void hookToSchema(String str, Function0<String> function0) {
            }

            @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
            public final void startDisplayRoutesDebug(FrameLayout frameLayout, Function0<? extends JSONObject> function0) {
            }

            @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
            public final void startDisplayRoutesRecords(Context context) {
            }
        });
        map.put(ILiveCommerceService.class, new ILiveCommerceService() { // from class: X.0OIk
            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void addCartMotionByPosition(Context context, float[] fArr, float[] fArr2, long j, String str, Function0<Unit> function0) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void addExplainChangeListener(IExplainChangeListener iExplainChangeListener, String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final boolean checkCampaign(ECPromotionCampaign eCPromotionCampaign, long j) {
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void clearScreenUpon(int i, String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final ECUIPromotion convertPromotion(ECPromotion eCPromotion, Context context, long j, Boolean bool, long j2) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final ECUIPromotionV2 convertPromotionV2(C0OPG c0opg, String str) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final ILivePromotionCard createPromotionCard(ViewGroup viewGroup, LivePromotionCardArgument livePromotionCardArgument, boolean z) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void destroyTickManager() {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void detachWindow(Activity activity, String str, Window window) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void doPromotionListCartEntryIconMotion() {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final <T> void executeLiveAtomicAbility(Context context, String str, String str2, T t2, Object obj, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final String generateAddToCartEntranceInfo(HashMap<String, String> map2) {
                return "";
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final IBottomRightCardManager getBottomRightCardManager(Context context, ILiveRoomInfo iLiveRoomInfo, LiveRoomParams liveRoomParams, int i, IGetExplainPromotion iGetExplainPromotion, IBottomRightCardBtmInfo iBottomRightCardBtmInfo) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final IECLiveSchemaBuilder getECLiveSchemaBuilder() {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final int getListCardImageHeight() {
                return 0;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final int getListCardTitleStyle() {
                return 0;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final int getListContentMargin() {
                return 0;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final LiveRoomParams getLiveRoomParams(String str) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final <T> T getLiveSettingValue(String str, T t2) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final JSONObject getLiveShoppingData(int i) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final View getPromotionListCartEntryIconView() {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final float[] getPromotionListCartLocalCartEntryLoc() {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final String getPromotionListEntranceInfo() {
                return "";
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final RoomInfo getRoomInfo() {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final boolean hideListExplainingAnimForLowDevice() {
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final boolean isCartShow() {
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final boolean isEnterLiveRoom() {
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void pauseReplayVideo() {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void registerLiveCommerceMessageListener(String str, InterfaceC624400OUh interfaceC624400OUh) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void registerTickListener(TickListener tickListener) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void removeExplainChangeListener(IExplainChangeListener iExplainChangeListener, String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void resumeReplayVideo() {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final boolean shouldUseClearScreenAbilityFromCard() {
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void showCurrentInteractionUIOrExitRoom(String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void showInteractionAndEnterRoom(String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void showInteractionMask(String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void showSystemToast(Context context, String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void showToast(Context context, String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void startShowFloatInNextLifecycle(Activity activity, String str) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void startTickManager() {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void toFullScreen(Activity activity, String str, Window window) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void toHalfScreen(Activity activity, String str, Window window) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final boolean tryPreloadGeckoChannels(List<String> list) {
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void unRegisterTickListener(TickListener tickListener) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void unregisterLiveCommerceMessageListener(String str, InterfaceC624400OUh interfaceC624400OUh) {
            }

            @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
            public final void updateProductDetailStatus(boolean z, int i) {
            }
        });
        map.put(C0O7N.class, new C618300O6v());
        map.put(IShoppingAbilities.class, new IShoppingAbilities() { // from class: X.0D0h
            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void addCartDirectly(View view, AddCartRequired addCartRequired, AddCartOptional addCartOptional, AddCartResult addCartResult) {
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void enterCart(Context context, EnterCartRequired enterCartRequired, EnterCartOptional enterCartOptional, EnterCartCallback enterCartCallback) {
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void openIM(Context context, IMRequired iMRequired, IMOptional iMOptional, IMCallback iMCallback) {
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void openPDP(Context context, PDPRequired pDPRequired, PDPOptional pDPOptional, PDPResult pDPResult) {
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final ISkuPanelService openSKU(FragmentManager fragmentManager, SKURequired sKURequired, SKUOptional sKUOptional, SKUCallback sKUCallback) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final Disposable pdpCollect(Context context, CollectRequired collectRequired, CollectOptional collectOptional, CollectCallback collectCallback) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void pdpShare(ECShareResources eCShareResources, ShareRequired shareRequired, ShareOptional shareOptional, ShareCallback shareCallback) {
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void preloadPDP(Context context, PDPRequired pDPRequired, PDPOptional pDPOptional, PDPResult pDPResult, PDPPreloadStrategy pDPPreloadStrategy) {
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void preloadPdpBySchema(Context context, PDPRequired pDPRequired, PDPOptional pDPOptional, PDPResult pDPResult, String str) {
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void submitOrderDirectly(OrderRequired orderRequired, OrderOptional orderOptional) {
            }

            @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
            public final void watchPDPAction(Function1<? super PDPAction, Unit> function1) {
            }
        });
        map.put(IECFontService.class, new IECFontService() { // from class: X.0O71
            @Override // com.bytedance.android.ec.hybrid.service.IECFontService
            public final Typeface getFontSync(String str, int i, boolean z) {
                return null;
            }
        });
        map.put(IECHostLogService.class, new C351330DjE());
        map.put(IHostAudioMuteService.class, new IHostAudioMuteService() { // from class: X.0NBy
            @Override // com.bytedance.android.ec.host.api.player.IHostAudioMuteService
            public final void addMuteStatusChangeListener(IHostMuteStatusChangeListener iHostMuteStatusChangeListener) {
            }

            @Override // com.bytedance.android.ec.host.api.player.IHostAudioMuteService
            public final boolean isGlobalMute() {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.player.IHostAudioMuteService
            public final void removeMuteStatusChangeListener(IHostMuteStatusChangeListener iHostMuteStatusChangeListener) {
            }

            @Override // com.bytedance.android.ec.host.api.player.IHostAudioMuteService
            public final void setGlobalMuteExternal(boolean z) {
            }
        });
        map.put(C0O7K.class, new C0O7K() { // from class: X.0O7C
        });
        map.put(IDomainSelect.class, new IDomainSelect() { // from class: X.0O73
            @Override // com.bytedance.android.ec.common.api.domainselect.IDomainSelect
            public final String selectedHost() {
                return "";
            }
        });
        map.put(IShoppingAnchorAnimationService.class, new IShoppingAnchorAnimationService() { // from class: X.0O6z
            @Override // com.bytedance.android.shopping.api.IShoppingAnchorAnimationService
            public final void setGylActivityBitmap(Bitmap bitmap) {
            }

            @Override // com.bytedance.android.shopping.api.IShoppingAnchorAnimationService
            public final void setGylItemViewBitmap(Bitmap bitmap) {
            }
        });
        map.put(IAddressService.class, new IAddressService() { // from class: X.0OVq
            @Override // com.bytedance.android.shopping.api.address.IAddressService
            public final AddressResult getAddress(Object obj, String str, int i) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.address.IAddressService
            public final AddressUpdateDialogConfig getAddressUpdateDialogConfig() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.address.IAddressService
            public final String getBtmCodeInSaas(String str) {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.address.IAddressService
            public final void setAddress(JSONObject jSONObject, int i, boolean z, IResultCallback iResultCallback, C1175440gaJ c1175440gaJ) {
            }

            @Override // com.bytedance.android.shopping.api.address.IAddressService
            public final void showAddressUpdateDialog(String str) {
            }
        });
        map.put(IHostCommerceService.class, new IHostCommerceService() { // from class: X.0OWE
            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void LIZ(String str) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void callInjection() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void chooseCategory(String str, String str2) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final boolean enableFullLiveCommerce() {
                return false;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final com.bytedance.android.ec.live.api.commerce.buynow.IECBuyNowService getBuyNowService() {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final IECLiveReplayService getECLiveReplayService() {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final IExplainPlaybackFragment getExplainPlaybackFragment(Bundle bundle) {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final AbsLiveBizWindowLayoutAbility getLiveBizWindowLayoutAbility() {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final AbsLiveBizWindowLogAbility getLiveBizWindowLogAbility() {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final AbsLiveBizWindowWidgetAbility getLiveBizWindowWidgetAbility() {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService, com.bytedance.android.ec.common.api.ILiveCommerceService
            public final JSONObject getLiveShoppingData(int i) {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void handleWebcastInRoomSchema(Map<String, Object> map2) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void hookECOMLiveParams(String str, Bundle bundle) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final boolean initPlayFragmentEnv(Object obj) {
                return false;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void injectMessage() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final boolean isProductDetailPageExpanded() {
                return false;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void notifyPromotionNum(int i) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final boolean onBackPressed() {
                return false;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void roomEnter(String str, String str2, String str3, Map<String, String> map2) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final ILiveDrawerCommonFragment routeToFragment(Router router) {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void sendMessage(JSONObject jSONObject, Function1<JSONObject, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void setAddress(String str, int i, String str2) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void setEnterRoomInfo(Context context, String str, Bundle bundle) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final boolean showEnterRoomTicketExpandDialog(boolean z) {
                return false;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final boolean showExitRoomTicketExpandDialog(boolean z, Runnable runnable) {
                return false;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final DialogFragment showLiveFlashFragment(Context context, Bundle bundle) {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final Fragment showLivePromotionListFragment(Context context, IOpenPromotionListParams iOpenPromotionListParams) {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void showSendCouponDialog(Context context, String str, Map<String, String> map2, ISendCoupon iSendCoupon) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void switchFlashConfig(boolean z) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void tryShowLiveFlashFragment(Context context, Bundle bundle, Function1<DialogFragment, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void tryShowSaasCouponDialog(Context context, Bundle bundle, Function1<JSONObject, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final void updatePromotionList() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
            public final int videoReplayABValue() {
                return 0;
            }
        });
        map.put(C0O81.class, new C0O81() { // from class: X.0O77
            @Override // X.C0O81
            public final InterfaceC1182010gku LIZIZ() {
                return null;
            }
        });
        map.put(C0O7J.class, new C0O7J() { // from class: X.0O7B
        });
        map.put(IHostLocationService.class, new C20550815Mx());
        map.put(IPageStateService.class, new IPageStateService() { // from class: X.0O76
            @Override // com.bytedance.android.ec.common.api.IPageStateService
            public final IPageStateListener getPageStateListener(String str) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateService
            public final IListenerHandle setPageStateListener(IPageStateListener iPageStateListener) {
                return null;
            }
        });
        map.put(ILigoStrategyService.class, new ILigoStrategyService() { // from class: X.0OVa
            @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
            public final List<LigoEventProcessPluginInfo> getEventProcessRuleInfo() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
            public final void registerEventProcessDecisionHandler(String str, ILigoDecisionHandler iLigoDecisionHandler) {
            }

            @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
            public final boolean registerEventProcessRule(EventProcessRuleDsl eventProcessRuleDsl) {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
            public final boolean setEventProcessRuleEnable(String str, boolean z) {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
            public final ILigoEventSource withCustomEventSource(String str) {
                return null;
            }
        });
        map.put(IECImageXService.class, new IECImageXService() { // from class: X.0N6D
            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final boolean bindByImageX(GenericDraweeView genericDraweeView, ControllerListener<? super ImageInfo> controllerListener, String str, String str2, String str3, HashMap<String, Object> map2, String str4) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final boolean bindByImageX(GenericDraweeView genericDraweeView, ControllerListener<? super ImageInfo> controllerListener, String str, String str2, String str3, HashMap<String, Object> map2, String str4, Function0<? extends Map<String, ?>> function0) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final void bindImageByRequest(GenericDraweeView genericDraweeView, List<? extends ImageRequest> list, ImageRequest imageRequest, Object obj) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final boolean bindImageXWithSize(GenericDraweeView genericDraweeView, ControllerListener<? super ImageInfo> controllerListener, String str, String str2, String str3, Integer num, Integer num2, HashMap<String, Object> map2, String str4, Function0<? extends Map<String, ?>> function0) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final boolean downloadByImageX(String str, String str2, String str3, Integer num, Integer num2, Postprocessor postprocessor, Function1<? super Bitmap, Unit> function1) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final void initFirstScreenImageRecord() {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final void preloadImage(String str, Priority priority, String str2, String str3, HashMap<String, Object> map2, boolean z, String str4, BaseRequestListener baseRequestListener, Integer num, Integer num2) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final void preloadImages(JSONObject jSONObject, JSONObject jSONObject2, ImagePreloadConfig imagePreloadConfig) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final Pair<List<ImageRequest>, Object> prepareImageRequest(String str, String str2, String str3, Function0<? extends Map<String, ?>> function0) {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final Object provideImageCallerContext(String str, String str2) {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final ISlcImageLoaderHook provideSlcImageHook() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final void recordFirstScreenEnd(boolean z) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final void saveFirstScreenImageSet(Context context) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final void savePreloadConfig(ImagePreloadConfig imagePreloadConfig) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final String transformImageUrl(String str, String str2, String str3) {
                return "";
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
            public final void urlPreConnect(String str) {
            }
        });
        map.put(IECUserTrackerMarketingService.class, new C0O70());
        map.put(IECHostRouterManager.class, new C618280O6t());
        map.put(IShoppingPerfOptService.class, new IShoppingPerfOptService() { // from class: X.0D39
            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void closeAnimDelay() {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void forcePreloadTypeAdapter(Class<?> cls) {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void forcePreloadTypeAdapter(Class<?> cls, Gson gson) {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final InterfaceC1884030z1C getEcHostDynamicOptConfig() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final <T> T getValue(String str, T t2, boolean z) {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final boolean isECFontPreloadDelay() {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void openAnimDelay() {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void requestBlockGc(Context context, long j) {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void requestBlockJitCompile(boolean z) {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void requestBlockJitGc(boolean z) {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void startBlockGc(String str) {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void stopBlockGc(String str) {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final boolean preloadClassListScatter(List<? extends ClassList> classLists) {
                Intrinsics.checkNotNullParameter(classLists, "classLists");
                return false;
            }
        });
        map.put(IPDPExpandedService.class, new IPDPExpandedService() { // from class: X.0O75
            @Override // com.bytedance.android.shopping.api.IPDPExpandedService
            public final boolean getPDPExpanded() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.IPDPExpandedService
            public final void setExpanded(boolean z) {
            }
        });
        map.put(ILigoService.class, new ILigoService() { // from class: X.0ONw
            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoService
            public final ILigoViewManager LIZ(LifecycleOwner lifecycleOwner, Map map2, ILigoContext iLigoContext, Function0 function0, Function0 function02) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoService
            public final ILigoContext<?> createLigoContext(ILigoContainerAbility iLigoContainerAbility) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoService
            public final ILigoComponentRegistry getLigoComponentRegistry() {
                return null;
            }
        });
        map.put(IECBTMService.class, new IECBTMService() { // from class: X.0NC3
            @Override // com.bytedance.android.ec.host.api.btm.IECBTMService
            public final void manualPageShow(Object obj) {
            }

            @Override // com.bytedance.android.ec.host.api.btm.IECBTMService
            public final void setBtmPageId(Object obj, String str) {
            }
        });
        map.put(InterfaceC594300NCn.class, new InterfaceC594300NCn() { // from class: X.0NC2
        });
        map.put(IECLynxCardService.class, new IECLynxCardService() { // from class: X.0NBz
            @Override // com.bytedance.android.ec.host.api.core.api.IECLynxCardService
            public final void openLynxCardPage(Context context, String str, Bundle bundle) {
            }
        });
        map.put(IECHostService.class, new IECHostService() { // from class: X.0O6s
            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final boolean enableBoe() {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final ILynxKitService geIlynxKitService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IHostAccountService getAccountService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final Application getApplication() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IHostAudioMuteService getAudioMuteService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final InterfaceC605650NiS getCalendarService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IChooseMediaAbility getChooseMediaAbility() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final InterfaceC605880Nip getClientAiService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECAnnieXHostService getECAnnieXHostService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECBTMService getECBTMService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECForestHostService getECForestHostService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostDeviceInfoService getECHostDeviceInfoService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostSearchService getECHostSearchService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECLynxHostService getECLynxHostService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECUGHostService getECUGHostService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHunterPopupService getHunterPopupService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECContactService getIECContactService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECDownloadAppService getIECDownloadAppService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final C0O7I getIECHostCustomControllerService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostFrescoService getIECHostFrescoService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostMiniAppService getIECHostMiniAppService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECIMService getIECIMService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECLivePluginService getIECLivePluginService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final InterfaceC594200NCd getIECPluginService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECSaveQrCodeService getIECSaveQrCodeService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECSharePanelToShareImageService getIECShareImageService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IOrderShowOffService getIOrderShowOffService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final ITTWebWarmUpService getITTWebWarmUpService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECPadSplitService getPadSplitService() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final boolean getRecommendStatus() {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final void initBullet() {
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final void openSystemSettingPage(Context context) {
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final void postCommentEvent(String str) {
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final void registerServices() {
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostALogService getIECHostALogService() {
                return new C0O37();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostAppInfo getIECHostAppInfo() {
                return new C599250NVo();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostLogService getIECHostLogService() {
                return new C351330DjE();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostNetService getIECHostNetService() {
                return new C595750NIc();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostRouterManager getIECHostRouterManager() {
                return new C618280O6t();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final C0O7N getIECHostUIService() {
                return new C618300O6v();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECHostUserService getIECHostUserService() {
                return new C0O7Y();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IECSPService getIECSPService() {
                return new C0NHY();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IHostLocationService getLocationService() {
                return new C20550815Mx();
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final boolean getHandleBackToOtherAppIfNeed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IUploadMediaFileAbility getIECUploadMediaFileAbility(IECSendJsEventCallBack callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IUploadMultiFileAbility getIECUploadMultiFileAbility(IECSendJsEventCallBack callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IUploadMultiFileWithProgressAbility getIECUploadMultiFileWithProgressAbility(IECSendJsEventCallBack callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final IUploadFileAbility getUploadFileAbility(IECSendJsEventCallBack callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.service.IECHostService
            public final Typeface getDouyinTextFont(Context context, String fontName) {
                Intrinsics.checkNotNullParameter(fontName, "fontName");
                return null;
            }
        });
        map.put(ILiveChannelService.class, new ILiveChannelService() { // from class: X.0O7G
            @Override // com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService
            public final void onEnterLiveChannel() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService
            public final void registerLiveChannelPrefetchHandler() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService
            public final void unregisterLiveChannelPrefetchHandler() {
            }
        });
        map.put(IECNetMonitorService.class, new IECNetMonitorService() { // from class: X.0Dc9
            @Override // com.bytedance.android.ec.adapter.api.net.IECNetMonitorService
            public final boolean canRecord() {
                return false;
            }

            @Override // com.bytedance.android.ec.adapter.api.net.IECNetMonitorService
            public final List<Object> interceptors() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.net.IECNetMonitorService
            public final JSONObject netReportParams(String str, Long l) {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.net.IECNetMonitorService
            public final void reportECCommonNetRequestEvent(boolean z, int i, String str, int i2, String str2, long j, NetTimingData netTimingData, String str3) {
            }
        });
        map.put(ITTWebWarmUpService.class, new ITTWebWarmUpService() { // from class: X.0NC4
            @Override // com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService
            public final void warmUpRenderAndBrowserOnUI() {
            }

            @Override // com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService
            public final void warmUpRenderAsync() {
            }
        });
        map.put(IECHostMiniAppService.class, new IECHostMiniAppService() { // from class: X.0NBx
            @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
            public final boolean openMiniApp(Context context, String str) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
            public final void preloadMiniApp(String str) {
            }

            @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
            public final void tryMoveMiniAppActivityToFront(Activity activity, String str) {
            }
        });
        map.put(IECUserTrackerService.class, new IECUserTrackerService() { // from class: X.0O6u
            @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
            public final void enterPage(UserTrackerContext userTrackerContext) {
            }

            @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
            public final void leavePage(UserTrackerContext userTrackerContext) {
            }

            @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
            public final IECUserTrackerMarketingService getMarketingService() {
                return new C0O70();
            }
        });
        map.put(IHostAccountService.class, new IHostAccountService() { // from class: X.0O7F
            @Override // com.bytedance.android.ec.host.api.account.IHostAccountService
            public final void addAccountChangeListener(IECAccountChangeListener iECAccountChangeListener) {
            }
        });
        map.put(IECSPService.class, new C0NHY());
        map.put(IECPendantStateService.class, new IECPendantStateService() { // from class: X.0Nq2
            @Override // com.bytedance.android.ec.common.api.IECPendantStateService
            public final void addPendantStateListener(String str, IECPendantStateListener iECPendantStateListener) {
            }

            @Override // com.bytedance.android.ec.common.api.IECPendantStateService
            public final IECPendantStateListener getPendantStateListener(String str) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IECPendantStateService
            public final IECPendantStateListener removePendantStateListener(String str) {
                return null;
            }
        });
        map.put(IEntranceInfoService.class, new IEntranceInfoService() { // from class: X.0O6x
            @Override // com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService
            public final List<String> fetchFilteredEntranceInfo(List<String> list) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService
            public final String filterEntranceInfoInLocalTest(String str) {
                return "";
            }

            @Override // com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService
            public final IEntranceInfo initEntranceInfo(EntranceInfoScene entranceInfoScene, String str) {
                return null;
            }
        });
        map.put(IECStoreService.class, new IECStoreService() { // from class: X.0JYH
            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void addBrandMallFractionListener(Function2<? super String, ? super WindowManager, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final Fragment createStoreShellFragment(String str, int i, String str2, Object obj, Map<String, String> map2, Map<String, String> map3) {
                return null;
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final Map<String, Object> getBizComponentFetchers() {
                return null;
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final String getFollowXTabSettings() {
                return "";
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final List<Class<? extends Activity>> getLivePlayActivityClass() {
                return null;
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final ITabKitEventListener getTabKitEventListener(String str) {
                return null;
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final Fragment getXTabFollowStoreFragment() {
                return null;
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void notifyFollowStoreVideoMiss(String str, String str2) {
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void onStoreEntranceShow() {
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void preFetchShopAPI(String str, ShopAPIPreloadConfig shopAPIPreloadConfig) {
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void preloadResource(String str) {
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void registerShopFragmentListener(String str, IShopEventListener iShopEventListener) {
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void registerTabKitEventListener(String str, ITabKitEventListener iTabKitEventListener) {
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final boolean shouldRefreshShopCache(String str) {
                return false;
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void unregisterShopFragmentListener(String str) {
            }

            @Override // com.bytedance.android.ec.store.api.IECStoreService
            public final void unregisterTabKitEventListener(String str) {
            }
        });
        map.put(InterfaceC335820CzJ.class, new InterfaceC335820CzJ() { // from class: X.0O6y
            @Override // X.InterfaceC335820CzJ
            public final void LIZ(Uri uri) {
            }
        });
        map.put(IAdapterService.class, new IAdapterService() { // from class: X.0OWN
            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void cancelMuteLiveRoom() {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void doDouyinAuth(Activity activity, String str, Function1<? super Boolean, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void ecAnnieLifeCallback(String str, InterfaceC2339661GbR interfaceC2339661GbR) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void excActionBySetting(String str) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void forceResumePlayer(String str) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final MutableLiveData<Boolean> getAppEnterBackgroundOb() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final IECNewAuthReport getAuthReport() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void getCurrentAccountPhoneNumber(Function1<? super String, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final IFragmentDispatcher getFragmentDispatcher() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final IExternalHybridServiceAdapter getIExternaHybridService() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final String getIfClearModeValueWithClick() {
                return "";
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final String getIfClearModeValueWithIntroCardShow() {
                return "";
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final ILIvePerformanceAdapter getLivePerformanceManager() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final <T> T getLiveSettingsValue(String str, T t2) {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final IVideoFloatWindowAdapter getLiveWindowService() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final IMessageManagerService getMessageManagerService() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final IECPlayerViewService getPlayerViewService() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final IStrategyService getStrategyService() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final IUxTracerAdapter getUxTracerService() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final String getWebcastAppId() {
                return "";
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final boolean handleSchemaWithLive(Context context, Uri uri, boolean z, Bundle bundle) {
                return false;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final Boolean hasLivePlayingMute() {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void injectMessage() {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void injectRoomControllerProvider(IECLiveRoomControllerProvider iECLiveRoomControllerProvider) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final <T> void injectRoomControllerProviderV2(T t2) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final boolean isLiveServiceReady() {
                return false;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final boolean isLiving() {
                return false;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void isPhoneNumberUsedInDouyin(Function1<? super Boolean, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void loginUserAgreeAuth(Activity activity, String str, String str2, String str3, boolean z, Function0<Unit> function0, Function0<Unit> function02) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void muteLiveRoom() {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void notifyCommodityNoFilterStatus(boolean z, boolean z2, IECCommodityNoFilterUploadCallBack iECCommodityNoFilterUploadCallBack) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void notifyMiniApp(int i) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void notifyPanelEventByLiveCard(boolean z, int i, long j, long j2, boolean z2) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void notifyPanelEventByLiveList(boolean z, int i, long j, long j2, boolean z2) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void notifyPushStream(int i) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void notifyShowBubble() {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void onOffsetChanged(float f, int i, long j) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void preOperateNoFilterStatus(boolean z, Bundle bundle) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void registerPerformanceStrategyTask(ECBasePerformanceStrategyTask eCBasePerformanceStrategyTask) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void requestForShoppingAccess(Context context, String str) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void sendLiveLogger(String str, HashMap<String, String> map2) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void sendMessage(AbsECLiveMessage absECLiveMessage) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void setAutoUnmute(boolean z) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final Fragment showFloatLiveWindow(FrameLayout frameLayout, FragmentManager fragmentManager, FloatExtra floatExtra, IFloatLiveWindow iFloatLiveWindow) {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void showInteractionAndEnterRoom(String str) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void showInteractionMask(String str) {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final Dialog showProtocolConfirmDialog(Context context, String str, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void unregisterPerformanceStrategyTask() {
            }

            @Override // com.bytedance.android.ec.adapter.api.IAdapterService
            public final void injectMessageOnSaas(Object obj) {
                IAdapterService.DefaultImpls.injectMessageOnSaas(this, obj);
            }
        });
        map.put(IECSdkInfoService.class, new IECSdkInfoService() { // from class: X.0O79
            @Override // com.bytedance.android.ec.sdk.IECSdkInfoService
            public final int getVersionCode() {
                return 0;
            }
        });
        map.put(InterfaceC2326061Fub.class, new InterfaceC2326061Fub() { // from class: X.0O74
            @Override // X.InterfaceC2326061Fub
            public final void LIZ(Object obj, String str, String str2) {
            }

            @Override // X.InterfaceC2326061Fub
            public final void LIZIZ(long j, String str, String str2) {
            }

            @Override // X.InterfaceC2326061Fub
            public final void LIZJ(String str, String str2) {
            }

            @Override // X.InterfaceC2326061Fub
            public final String create(String str) {
                return "";
            }

            @Override // X.InterfaceC2326061Fub
            public final void report(String str) {
            }
        });
        map.put(IEShoppingHostService.class, new IEShoppingHostService() { // from class: X.1Fo3
            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final JSONObject coverSearchHistoryData(JSONObject jSONObject) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void download3DMap() {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final String getCurrentBcmChain() {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final Boolean getCurrentLivePlayerMute() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final float getFontScale() {
                return 0.0f;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final int getHomePageMallSource() {
                return 0;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECAnchorV3HostService getIECAnchorV3HostService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECFeedHostService getIECFeedHostService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECABHostService getIECHostABService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECGeckoHostService getIECHostGeckoService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECPlayerHostService getIECHostPlayerService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECShareHostService getIECHostShareService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECVideoHostService getIECHostVideoService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECLightMissionService getIECLightMissionService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECStoreHostService getIECStoreHostService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECWindowHostFeedService getIECWindowHostFeedService() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final ECAdInfo getLatestRecommendFeedAdInfo(String str) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final String getOrderSchema() {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final JSONObject getSearchHistoryData(JSONObject jSONObject) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final String getSearchId(String str) {
                return "";
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final int getSearchSimilarProductPermission() {
                return 0;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final Map<String, Object> getSettings(List<String> list) {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final Boolean hasLivePlayingMute() {
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean isMultiMallSupported() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean isNightMode() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean isProfileTabLandingStrategyEnable() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean isSearchScreenshotBubbleMobOpen() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean isTabMallTabSupported() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void onConvertPagePause(int i) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void onConvertPageResume(int i) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void onEnterConvertPage(int i) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void onLeaveConvertPage(int i) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void openPayLaterLynxDialog(Context context, String str, Function1<? super Integer, Unit> function1) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void openTaobao(Context context, String str, Map<String, ?> map2, AliTradeCallback aliTradeCallback) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void postAdAlogEvent(String str, String str2) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void postAdEvent(String str, String str2, String str3, String str4, String str5, Map<String, ?> map2, String str6, String str7) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void productDetailShotFilePathNotify(FragmentActivity fragmentActivity, String str, String str2, String str3) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void registerExternalBrowserService() {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void setSearchSimilarProductSettings(Context context, boolean z) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void setViewGroupNoZoom(ViewGroup viewGroup, int i) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void setViewNoZoom(View view) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void showVerifyDialog(Activity activity, String str, IECBdTuringCallback iECBdTuringCallback) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void tryInstallShoppingFakeIcon(String str, int i, Object obj, Function3<? super Integer, ? super String, ? super JSONObject, Unit> function3) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void uploadOrderShowInfo(String str, String str2, String str3, Function1<? super Integer, Unit> function1, Function0<Unit> function0) {
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void injectMallPrefetchJsb() {
                IEShoppingHostService.DefaultImpls.injectMallPrefetchJsb(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void tryInitLiveSdk() {
                IEShoppingHostService.DefaultImpls.tryInitLiveSdk(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void tryInitLynxEnv() {
                IEShoppingHostService.DefaultImpls.tryInitLynxEnv(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final int getBootType() {
                return IEShoppingHostService.DefaultImpls.getBootType(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECCertService getCertService() {
                return IEShoppingHostService.DefaultImpls.getCertService(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECDowngradeService getECDowngradeService() {
                return IEShoppingHostService.DefaultImpls.getECDowngradeService(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECMarketingService getECMarketingService() {
                return IEShoppingHostService.DefaultImpls.getECMarketingService(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECWeakNetService getECWeakNetService() {
                return IEShoppingHostService.DefaultImpls.getECWeakNetService(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final List<IECBridgeMethod> getHostJsb() {
                return IEShoppingHostService.DefaultImpls.getHostJsb(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IECOrderListHostService getIECOrderListService() {
                return IEShoppingHostService.DefaultImpls.getIECOrderListService(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IEcTurnaroundService getIECTurnaroundService() {
                return IEShoppingHostService.DefaultImpls.getIECTurnaroundService(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final long getLaunchTime() {
                return IEShoppingHostService.DefaultImpls.getLaunchTime(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final Observable<Boolean> getLiveInitObservable() {
                return IEShoppingHostService.DefaultImpls.getLiveInitObservable(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final Integer getLocationPermissionParam() {
                return IEShoppingHostService.DefaultImpls.getLocationPermissionParam(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IVideoPlaybackService getPlaybackService() {
                return IEShoppingHostService.DefaultImpls.getPlaybackService(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final IPreConnectAbility getPreConnectAbility() {
                return IEShoppingHostService.DefaultImpls.getPreConnectAbility(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final JsonObject getTabKitDeeplinkPrefetchConfig() {
                return IEShoppingHostService.DefaultImpls.getTabKitDeeplinkPrefetchConfig(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean hasRegisterExternalBrowserService() {
                return IEShoppingHostService.DefaultImpls.hasRegisterExternalBrowserService(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean isFirstLaunch() {
                return IEShoppingHostService.DefaultImpls.isFirstLaunch(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean isPad() {
                return IEShoppingHostService.DefaultImpls.isPad(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final InterfaceC528500KhJ mallDeliveryMonitor() {
                return IEShoppingHostService.DefaultImpls.mallDeliveryMonitor(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean needBootFinish() {
                return IEShoppingHostService.DefaultImpls.needBootFinish(this);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void deliverDismiss(String str) {
                IEShoppingHostService.DefaultImpls.deliverDismiss(this, str);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void deliverShow(String str) {
                IEShoppingHostService.DefaultImpls.deliverShow(this, str);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void scheduleOnBootFinish(Runnable runnable) {
                IEShoppingHostService.DefaultImpls.scheduleOnBootFinish(this, runnable);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final boolean getFullProductFlowFragmentIsResume(Fragment fragment) {
                return IEShoppingHostService.DefaultImpls.getFullProductFlowFragmentIsResume(this, fragment);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final int getNetErrorCode(Throwable th) {
                return IEShoppingHostService.DefaultImpls.getNetErrorCode(this, th);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final String getOHRHandResult(String str) {
                return IEShoppingHostService.DefaultImpls.getOHRHandResult(this, str);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void notifyMallPageVisibilityChanged(FragmentActivity fragmentActivity, boolean z) {
                IEShoppingHostService.DefaultImpls.notifyMallPageVisibilityChanged(this, fragmentActivity, z);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void onPageSuccess(String str, JSONObject jSONObject) {
                IEShoppingHostService.DefaultImpls.onPageSuccess(this, str, jSONObject);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final void reportDeliveryTti(String str, Map<String, ?> map2) {
                IEShoppingHostService.DefaultImpls.reportDeliveryTti(this, str, map2);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final Fragment getFullProductFlowFragment(Fragment fragment, Object obj) {
                return IEShoppingHostService.DefaultImpls.getFullProductFlowFragment(this, fragment, obj);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final String getMallOpenSchema(Context context, String str) {
                return IEShoppingHostService.DefaultImpls.getMallOpenSchema(this, context, str);
            }

            @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
            public final String prefetchMallGul(String str, String str2) {
                return IEShoppingHostService.DefaultImpls.prefetchMallGul(this, str, str2);
            }
        });
        map.put(IEShoppingCommonService.class, new IEShoppingCommonService() { // from class: X.0DR8
            @Override // com.bytedance.android.ec.common.api.IEShoppingCommonService
            public final void asyncInflate(Context context, Map<Integer, Integer> map2) {
            }

            @Override // com.bytedance.android.ec.common.api.IEShoppingCommonService
            public final boolean asyncInflateViewRes(Context context, int i) {
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.IEShoppingCommonService
            public final View asyncInflateViewResult(Context context, int i, ViewGroup viewGroup, boolean z) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IEShoppingCommonService
            public final Class<? extends IOrderSchemaService> getOrderSchemaService(long j) {
                return null;
            }
        });
        map.put(IChooseMediaAbility.class, new IChooseMediaAbility() { // from class: X.0Kkb
            @Override // com.bytedance.android.ec.host.api.media.IChooseMediaAbility
            public final List<String> getBase64(JSONObject jSONObject) {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.media.IChooseMediaAbility
            public final void startMediaChooseActivity(Fragment fragment, Context context, int i, int i2, String str, ECBaseBridgeMethod.IReturn iReturn) {
            }

            @Override // com.bytedance.android.ec.host.api.media.IChooseMediaAbility
            public final void startRecordActivity(Fragment fragment, Context context, int i, boolean z, ECBaseBridgeMethod.IReturn iReturn) {
            }
        });
        map.put(IECInnerFlowService.class, new IECInnerFlowService() { // from class: X.0DMI
            @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowService
            public final InterfaceC8312036l LIZ(Fragment fragment, FragmentManager fragmentManager) {
                return null;
            }

            @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowService
            public final View getECInflowCartView(Context context) {
                return null;
            }

            @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowService
            public final IECInflowFullProductCard getECInflowFullProductCard(Context context) {
                return null;
            }

            @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowService
            public final IECInnerFlowDetailService getIECInnerFlowDetailService() {
                return null;
            }
        });
        map.put(IECBulletService.class, new IECBulletService() { // from class: X.0Nya
            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final void closeBulletPanel(String str) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final IECAnnieComponent createLiveAnnieComponent(Context context, String str, IECAnnieLifecycle iECAnnieLifecycle) {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final IECLiveHybridComponent createLiveHybridComponent(Context context, String str, Map<String, ?> map2, ViewGroup viewGroup, IECLiveHybridCallback iECLiveHybridCallback, boolean z) {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final String getBid() {
                return "";
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final IECBridgeProvider getBridgeProvider() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final Object getCoreProvider() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final void injectExternalBridges(Object obj) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final void openSchema(Context context, String str, Bundle bundle) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final void openWithRifle(Context context, String str, Bundle bundle) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final void showBulletPanel(Context context, String str, JSONObject jSONObject, int i, int i2, boolean z, int i3, String str2, boolean z2, boolean z3, JSONObject jSONObject2, JSONObject jSONObject3, boolean z4, boolean z5, String str3, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
            public final IECAnnieCardComponent createAnnieCardComponentAndRegisterCrashMonitor(Context context, ViewGroup viewGroup, String url, boolean z, Map<String, ?> map2, IECAnnieCardCallback callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(callback, "callback");
                return null;
            }
        });
        map.put(IECCommonService.class, new IECCommonService() { // from class: X.0DU8
            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final void addCartDirectly(Context context, int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, String str11, boolean z2, String str12, String str13, boolean z3, String str14, IBtmModel iBtmModel, boolean z4, String str15, String str16, Integer num, String str17, Integer num2, String str18, ECAddCartExtraParams eCAddCartExtraParams, com.bytedance.android.ec.common.api.AddCartListener addCartListener, Map<String, ?> map2, String str19, String str20, Function1<? super Integer, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final void addCartMotion(Context context, float[] fArr, float[] fArr2, long j, View view, Float f, Float f2, Integer num, AnimatorSet animatorSet, Boolean bool, Function0<Unit> function0) {
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final void addCartMotion(View view, View view2, long j, Integer num, Boolean bool, View view3, Float f, Float f2, AnimatorSet animatorSet, Function0<Unit> function0) {
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final void buyNowDirectly(Context context, SkuParams skuParams, String str, long j, String str2) {
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final ECUICampaign convertCampaign(ECPromotionCampaign eCPromotionCampaign, long j) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final IOrderSchema convertToOrderSchema(Uri uri, EntranceInfoScene entranceInfoScene) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final IOrderSchema convertToOrderSchema(String str, EntranceInfoScene entranceInfoScene) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final IPageStateListenerHelper createPageStateListenerHelper(String str, String str2) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final Map<String, String> getExplainReplayCommonParams() {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final IOpenOrderSchemaHelper getOpenOrderSchemaHelper(Class<? extends IOrderSchemaService> cls, Function0<? extends IOrderSchemaService> function0) {
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final void openBuyNowSchemaWidthRouterHelper(String str, Activity activity, String str2, String str3) {
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final void showResultDialog(Context context, ECResultDialogContentVO eCResultDialogContentVO, int i, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
            }

            @Override // com.bytedance.android.ec.common.api.IECCommonService
            public final ISkuPanelService showSkuPanel(FragmentManager fragmentManager, SkuParams skuParams, ISkuLiveService iSkuLiveService, IBtmModel iBtmModel, Function0<String> function0, Function2<? super SkuParams, ? super Long, Unit> function2, Function1<? super String, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12, Function1<? super SkuProductDetailInfo, Unit> function13, Function1<? super SkuCartResult, Unit> function14, Function1<? super SkuCheckResult, Unit> function15, int i, SkuSchemaModel skuSchemaModel, Function0<Unit> function02) {
                return null;
            }
        });
        map.put(IECHostALogService.class, new C0O37());
        map.put(IUploadFileAbility.class, new IUploadFileAbility() { // from class: X.0O6w
            @Override // com.bytedance.android.ec.host.api.media.IUploadFileAbility
            public final void updateSendJsEventEmitter(IECSendJsEventCallBack iECSendJsEventCallBack) {
            }

            @Override // com.bytedance.android.ec.host.api.media.IUploadFileAbility
            public final void uploadImage(String str, String str2, String str3, String str4, String str5, List<String> list, int i) {
            }

            @Override // com.bytedance.android.ec.host.api.media.IUploadFileAbility
            public final void uploadVideo(String str, String str2, String str3, String str4, String str5, List<String> list, int i) {
            }
        });
        map.put(IVideoPlayStateUpdateService.class, new IVideoPlayStateUpdateService() { // from class: X.0D0i
            @Override // com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService
            public final void addListener(IVideoPlayStateUpdateListener iVideoPlayStateUpdateListener) {
            }

            @Override // com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService
            public final void removeListener(IVideoPlayStateUpdateListener iVideoPlayStateUpdateListener) {
            }

            @Override // com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService
            public final void updateVideoPlayState(ECVideoPlayState eCVideoPlayState) {
            }
        });
        map.put(IECPadSplitService.class, new IECPadSplitService() { // from class: X.0O6r
            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final int LIZ() {
                return 0;
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final void LIZIZ(FragmentActivity fragmentActivity, Function0 function0) {
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final boolean LIZJ(FragmentActivity fragmentActivity) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final void LIZLLL(Activity activity, DialogFragment dialogFragment, String str) {
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final boolean LJ(FragmentActivity fragmentActivity) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final boolean LJFF(Activity activity) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final boolean LJI() {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final void addChangeOrientationListener(IECChangeOrientationListener iECChangeOrientationListener) {
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final int getScreenHeight() {
                return 0;
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final boolean isInPadLandscapeMode() {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
            public final void removeChangeOrientationListener(IECChangeOrientationListener iECChangeOrientationListener) {
            }
        });
        map.put(IECWindowService.class, new IECWindowService() { // from class: X.0O7D
            @Override // com.bytedance.android.ec.window.api.IECWindowService
            public final void onStoreEntranceShow() {
            }
        });
        map.put(IClassPreloadService.class, new IClassPreloadService() { // from class: X.0O78
            @Override // com.bytedance.android.ec.sdk.plugin.IClassPreloadService
            public final void tryPreloadClassOnScene() {
            }

            @Override // com.bytedance.android.ec.sdk.plugin.IClassPreloadService
            public final void tryPreloadOnClodLaunch() {
            }
        });
        map.put(IECHostDeviceInfoService.class, new IECHostDeviceInfoService() { // from class: X.0O72
            @Override // com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService
            public final Integer getFoldStatus() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService
            public final Integer getFoldType() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService
            public final Boolean isFoldDevice() {
                return null;
            }
        });
        map.put(IECMonitorService.class, new IECMonitorService() { // from class: X.0JYS
            @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
            public final void apiResponseMonitor(String str, String str2, String str3, String str4, String str5, HashMap<String, String> map2) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
            public final void customErrorMonitor(String str, HashMap<String, String> map2) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
            public final void lynxErrorMonitor(String str, String str2, String str3, String str4) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
            public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
            public final void paramsMonitor(String str, String str2, String str3, String str4, String str5, String str6) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
            public final void schemaMonitor(String str, String str2, String str3, Map<String, String> map2) {
            }

            @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
            public final void schemaMonitorExtra(String str, String str2, String str3, Map<String, String> map2, HashMap<String, String> map3) {
            }
        });
        map.put(IECHostAppInfo.class, new C599250NVo());
        map.put(IOrderShowOffService.class, new IOrderShowOffService() { // from class: X.0JXQ
            @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
            public final Object downloadResource(String str, Continuation<? super String> continuation) {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
            public final Function0<Unit> getSynthesizedOrderShowOffVideo(Context context, List<String> list, String str, Function2<? super String, ? super String, Unit> function2) {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
            public final void getVideoPublishModelBySilent(Context context, Bundle bundle, Function1<Object, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
            public final void publishVideo(Context context, Bundle bundle, Object obj, Function2<? super Boolean, ? super String, Unit> function2) {
            }

            @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
            public final void startComposerEditor(Context context, Bundle bundle, boolean z) {
            }

            @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
            public final void startComposerEditorV2(Context context, Bundle bundle) {
            }

            @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
            public final void startUGEditActivity(Context context, Bundle bundle, int i) {
            }

            @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
            public final void startVideoEditActivity(Context context, Bundle bundle, int i, Function2<? super Integer, Object, Unit> function2) {
            }
        });
        map.put(IECHostFrescoService.class, new IECHostFrescoService() { // from class: X.0zHv
            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, int i, int i2, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener) {
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config, ControllerListener<ImageInfo> controllerListener) {
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void createImageRequests(ECUrlModel eCUrlModel, FrescoCallback frescoCallback) {
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void downloadImage(Activity activity, String str, DownloadImageCallback downloadImageCallback) {
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void downloadImageToCache(Activity activity, String str, DownloadImageToCacheCallback downloadImageToCacheCallback) {
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final String getImageFilePath(String str) {
                return "";
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final boolean isDownloaded(Uri uri) {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void loadBitmapSynchronized(ECUrlModel eCUrlModel, int i, int i2, Function1<? super Bitmap, Unit> function1) {
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void requestImage(ECUrlModel eCUrlModel, FrescoCallback frescoCallback) {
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
            public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel) {
                IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, eCUrlModel);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, String str) {
                IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, str);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void setCallerContext(GenericDraweeView genericDraweeView, String str, String str2) {
                IECHostFrescoService.DefaultImpls.setCallerContext(this, genericDraweeView, str, str2);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, Postprocessor postprocessor) {
                IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, eCUrlModel, postprocessor);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
                IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, str, i, i2);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, int i, int i2) {
                IECHostFrescoService.DefaultImpls.bindImage((IECHostFrescoService) this, simpleDraweeView, eCUrlModel, i, i2);
            }

            @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
            public final void bindImage(GenericDraweeView genericDraweeView, ECUrlModel eCUrlModel, int i, int i2) {
                IECHostFrescoService.DefaultImpls.bindImage(this, genericDraweeView, eCUrlModel, i, i2);
            }
        });
    }
}
