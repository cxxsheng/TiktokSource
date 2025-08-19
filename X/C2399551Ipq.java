package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.ec.model.video.ECBaseVideo;
import com.bytedance.android.shopping.api.AliTradeCallback;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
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
import com.bytedance.android.shopping.api.playback.IVideoPlaybackService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoPlayerPoolManager;
import com.bytedance.android.shopping.api.video.IECVideoViewHelper;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ipq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2399551Ipq implements IEShoppingHostService {
    public static final C2399551Ipq LIZIZ = new C2399551Ipq();
    public final /* synthetic */ IEShoppingHostService LIZ = C1DFS.LIZ;

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void deliverDismiss(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ.deliverDismiss(sessionId);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void deliverShow(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ.deliverShow(sessionId);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getBootType() {
        return this.LIZ.getBootType();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECCertService getCertService() {
        return this.LIZ.getCertService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECDowngradeService getECDowngradeService() {
        return this.LIZ.getECDowngradeService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECMarketingService getECMarketingService() {
        return this.LIZ.getECMarketingService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECWeakNetService getECWeakNetService() {
        return this.LIZ.getECWeakNetService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Fragment getFullProductFlowFragment(Fragment fragment, Object callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.LIZ.getFullProductFlowFragment(fragment, callback);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean getFullProductFlowFragmentIsResume(Fragment fragment) {
        return this.LIZ.getFullProductFlowFragmentIsResume(fragment);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final List<IECBridgeMethod> getHostJsb() {
        return this.LIZ.getHostJsb();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECStoreHostService getIECStoreHostService() {
        return this.LIZ.getIECStoreHostService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECWindowHostFeedService getIECWindowHostFeedService() {
        return this.LIZ.getIECWindowHostFeedService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final ECAdInfo getLatestRecommendFeedAdInfo(String str) {
        return this.LIZ.getLatestRecommendFeedAdInfo(str);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final long getLaunchTime() {
        return this.LIZ.getLaunchTime();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Observable<Boolean> getLiveInitObservable() {
        return this.LIZ.getLiveInitObservable();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Integer getLocationPermissionParam() {
        return this.LIZ.getLocationPermissionParam();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getNetErrorCode(Throwable th) {
        return this.LIZ.getNetErrorCode(th);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IPreConnectAbility getPreConnectAbility() {
        return this.LIZ.getPreConnectAbility();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getSearchId(String str) {
        return this.LIZ.getSearchId(str);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getSearchSimilarProductPermission() {
        return this.LIZ.getSearchSimilarProductPermission();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Map<String, Object> getSettings(List<String> list) {
        return this.LIZ.getSettings(list);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final JsonObject getTabKitDeeplinkPrefetchConfig() {
        return this.LIZ.getTabKitDeeplinkPrefetchConfig();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean hasRegisterExternalBrowserService() {
        return this.LIZ.hasRegisterExternalBrowserService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isPad() {
        return this.LIZ.isPad();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final InterfaceC528500KhJ mallDeliveryMonitor() {
        return this.LIZ.mallDeliveryMonitor();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean needBootFinish() {
        return this.LIZ.needBootFinish();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void notifyMallPageVisibilityChanged(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.notifyMallPageVisibilityChanged(activity, z);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onPageSuccess(String str, JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.onPageSuccess(str, data);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void openPayLaterLynxDialog(Context context, String str, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.openPayLaterLynxDialog(context, str, callback);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void openTaobao(Context context, String url, Map<String, ? extends Object> map, AliTradeCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.openTaobao(context, url, map, callback);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void postAdAlogEvent(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.postAdAlogEvent(tag, str);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String prefetchMallGul(String schema, String pageName) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return this.LIZ.prefetchMallGul(schema, pageName);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void registerExternalBrowserService() {
        this.LIZ.registerExternalBrowserService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void reportDeliveryTti(String sessionId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ.reportDeliveryTti(sessionId, map);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void scheduleOnBootFinish(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ.scheduleOnBootFinish(action);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void setSearchSimilarProductSettings(Context context, boolean z) {
        this.LIZ.setSearchSimilarProductSettings(context, z);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void setViewNoZoom(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.setViewNoZoom(view);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void showVerifyDialog(Activity activity, String riskInfo, IECBdTuringCallback iECBdTuringCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(riskInfo, "riskInfo");
        this.LIZ.showVerifyDialog(activity, riskInfo, iECBdTuringCallback);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void tryInitLiveSdk() {
        this.LIZ.tryInitLiveSdk();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void tryInitLynxEnv() {
        this.LIZ.tryInitLynxEnv();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void download3DMap() {
        C1DFS.LIZ.download3DMap();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getCurrentBcmChain() {
        return C1DFS.LIZ.getCurrentBcmChain();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Boolean getCurrentLivePlayerMute() {
        return C1DFS.LIZ.getCurrentLivePlayerMute();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final float getFontScale() {
        return C1DFS.LIZ.getFontScale();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getHomePageMallSource() {
        return C1DFS.LIZ.getHomePageMallSource();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECOrderListHostService getIECOrderListService() {
        return C1DFS.LIZ.getIECOrderListService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getOrderSchema() {
        return C1DFS.LIZ.getOrderSchema();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IVideoPlaybackService getPlaybackService() {
        return C1DFS.LIZ.getPlaybackService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Boolean hasLivePlayingMute() {
        return C1DFS.LIZ.hasLivePlayingMute();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void injectMallPrefetchJsb() {
        C1DFS.LIZ.injectMallPrefetchJsb();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isFirstLaunch() {
        return C1DFS.LIZ.isFirstLaunch();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isMultiMallSupported() {
        return C1DFS.LIZ.isMultiMallSupported();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isNightMode() {
        return C1DFS.LIZ.isNightMode();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isProfileTabLandingStrategyEnable() {
        return C1DFS.LIZ.isProfileTabLandingStrategyEnable();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isSearchScreenshotBubbleMobOpen() {
        return C1DFS.LIZ.isSearchScreenshotBubbleMobOpen();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isTabMallTabSupported() {
        return C1DFS.LIZ.isTabMallTabSupported();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECAnchorV3HostService getIECAnchorV3HostService() {
        IECAnchorV3HostService iECAnchorV3HostService = C1DFS.LIZ.getIECAnchorV3HostService();
        if (iECAnchorV3HostService == null) {
            return new IECAnchorV3HostService() { // from class: X.0D6k
                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final Boolean getAnchorV3FirstLiveGuide(boolean z) {
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final Boolean getExifPermissionEnabled() {
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final String getJump2ThirdPermissionDateMap(String defaultValue) {
                    Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final Boolean getLiveWindowGuideVisited(boolean z) {
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final Integer getMainColorByPalette(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final String getShoppingDescString() {
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final String getShouldShowLawHintMap(String defaultValue) {
                    Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final boolean isHuaWeiFoldale() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final void notifyCollectionChanged() {
                }

                @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
                public final void reportBack(String shareContent, String shareObject, boolean z, JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(shareContent, "shareContent");
                    Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                }
            };
        }
        return iECAnchorV3HostService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECFeedHostService getIECFeedHostService() {
        IECFeedHostService iECFeedHostService = C1DFS.LIZ.getIECFeedHostService();
        if (iECFeedHostService == null) {
            return new IECFeedHostService() { // from class: X.0Czn
                @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
                public final void bindOtherFeedHostActivity(FragmentActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
                public final void cancelAndClearCache(String productId) {
                    Intrinsics.checkNotNullParameter(productId, "productId");
                }

                @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
                public final void launchLivePlayActivityUseScaleAnim(Context context, String roomId, String str, String enterFrom, Bundle bundle, View view) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
                public final Fragment obtainKolHeadFeedFragment(String productId, String tracker, Float f, String str) {
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    Intrinsics.checkNotNullParameter(tracker, "tracker");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
                public final void preloadKolHeadFirstResponse(String productId, String str, Function1<? super ECBaseVideo, Unit> callback) {
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                }

                @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
                public final void registerCommerceFeedDetail(String schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                }
            };
        }
        return iECFeedHostService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECABHostService getIECHostABService() {
        IECABHostService iECHostABService = C1DFS.LIZ.getIECHostABService();
        if (iECHostABService == null) {
            return new IECABHostService() { // from class: X.0192
                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int disableDynamicApi() {
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int getAddShopCartAB() {
                    return 1;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int getDetailLiveDegradeAB() {
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int getDisclaimerOptAB() {
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final boolean getECPlayerMemLeakFixAB() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final Map<String, Object> getEnumerateValues(List<String> key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int getFeedProductCardAB() {
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int getPreloadClassOptAB() {
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final <T> T getRawValue(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int getShowRecInShopAB() {
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final boolean getShowSearchSameProductEntry() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int getStoreHotSearchNative() {
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final int getStoreListStyleAB() {
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final Object getValue(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final Map<String, Object> getValues(List<String> keys) {
                    Intrinsics.checkNotNullParameter(keys, "keys");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final JsonObject nativePrefetchSetting() {
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECABHostService
                public final boolean showChoosePanel() {
                    return false;
                }
            };
        }
        return iECHostABService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECGeckoHostService getIECHostGeckoService() {
        IECGeckoHostService iECHostGeckoService = C1DFS.LIZ.getIECHostGeckoService();
        if (iECHostGeckoService == null) {
            return new IECGeckoHostService() { // from class: X.1BeA
                @Override // com.bytedance.android.shopping.api.host.IECGeckoHostService
                public final void downDefaultStoreChannels() {
                }

                @Override // com.bytedance.android.shopping.api.host.IECGeckoHostService
                public final void downLoadResourceByChannel(List<String> channels) {
                    Intrinsics.checkNotNullParameter(channels, "channels");
                }
            };
        }
        return iECHostGeckoService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECPlayerHostService getIECHostPlayerService() {
        IECPlayerHostService iECHostPlayerService = C1DFS.LIZ.getIECHostPlayerService();
        if (iECHostPlayerService == null) {
            return new IECPlayerHostService() { // from class: X.1BZW
                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final void interceptVideoPlay(boolean z, String eventType, String owner, FragmentActivity fragmentActivity, boolean z2, boolean z3, String str) {
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    Intrinsics.checkNotNullParameter(owner, "owner");
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final void interruptResumePlayerOnResume(boolean z, Context context) {
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final boolean isPlaying() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final void pauseVideoPlaying() {
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final void pauseVideoPlaying(View view) {
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final boolean playerPlaying() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final boolean playerViewPlaying() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final boolean poolPlayerPlaying() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final void recoverAudio() {
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final void recoverVideo() {
                }

                @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
                public final void tryPlayCurrentAweme() {
                }
            };
        }
        return iECHostPlayerService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECShareHostService getIECHostShareService() {
        IECShareHostService iECHostShareService = C1DFS.LIZ.getIECHostShareService();
        if (iECHostShareService == null) {
            return new IECShareHostService() { // from class: X.0DTj
                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void beginMetric(String monitorName, String name) {
                    Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                    Intrinsics.checkNotNullParameter(name, "name");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void clearShareAnchorV3Good() {
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void createDurationMonitor(String monitorName, String scene) {
                    Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void endMetric(String monitorName, String name) {
                    Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                    Intrinsics.checkNotNullParameter(name, "name");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void endMetricWhenNetError(String monitorName, String name) {
                    Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                    Intrinsics.checkNotNullParameter(name, "name");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void getFirstFriendHeadImage(Function2<? super Boolean, ? super String, Unit> callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void getGoodQrScreenShotBitmap(Context context, Bundle requestBundle, Bitmap screenshotBitmap, Function3<? super Boolean, ? super String, ? super Bundle, Unit> callback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(requestBundle, "requestBundle");
                    Intrinsics.checkNotNullParameter(screenshotBitmap, "screenshotBitmap");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final boolean isShareEnable() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void openGoodsJSBPanel(JSONObject jsbParams, IECSendJsEventCallBack callback, View view) {
                    Intrinsics.checkNotNullParameter(jsbParams, "jsbParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void openJsbPanel(JSONObject jsbParams, IECSendJsEventCallBack callback) {
                    Intrinsics.checkNotNullParameter(jsbParams, "jsbParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void openShopSharePanel(boolean z, boolean z2, Activity activity, View view, String shopId, String secShopId, ECUrlModel eCUrlModel, String str, String str2, String str3, ECShopShareQrCodeInfo eCShopShareQrCodeInfo, C601320NbT c601320NbT) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(shopId, "shopId");
                    Intrinsics.checkNotNullParameter(secShopId, "secShopId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void reportAnchorV4ShareClick(Object obj, String str, String str2, Boolean bool) {
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void reportECShareClick(Object obj, String str, String str2) {
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void reportECShareSuccess(String str, String shareItemType, String shareType, String shareObject, String str2) {
                    Intrinsics.checkNotNullParameter(shareItemType, "shareItemType");
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                    Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void shareAnchorV3Good(Bundle bundle, Activity activity, View view, Function0<Unit> function0) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void shareGoodWindow(Activity activity, View view, String uid, String secUid, ECUrlModel eCUrlModel, String str) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    Intrinsics.checkNotNullParameter(secUid, "secUid");
                }

                @Override // com.bytedance.android.shopping.api.host.IECShareHostService
                public final void shareGoodWindowComplete() {
                }
            };
        }
        return iECHostShareService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECVideoHostService getIECHostVideoService() {
        IECVideoHostService iECHostVideoService = C1DFS.LIZ.getIECHostVideoService();
        if (iECHostVideoService == null) {
            return new IECVideoHostService() { // from class: X.0NwW
                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void cacheAweme(String str, String awemeId) {
                    Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void changeAwemeSource(String sessionId, String awemeId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void checkAndInsureVideoSurface(Context context, String awemeId, String sessionId) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void detachVideo(String sessionId, ViewGroup viewGroup) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void endVideo(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void enterDetail(Context context, String awemeId, String sessionId, String searchParams, String str, ViewGroup viewGroup, LifecycleOwner lifecycleOwner, Function0<Unit> exitCallback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(searchParams, "searchParams");
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                    Intrinsics.checkNotNullParameter(exitCallback, "exitCallback");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void enterDetailWithAwemeList(Context context, List<String> awemeIds, String sessionId, String searchParams, String str, ViewGroup viewGroup, LifecycleOwner lifecycleOwner, String str2, Function1<? super String, Unit> exitCallback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(awemeIds, "awemeIds");
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(searchParams, "searchParams");
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                    Intrinsics.checkNotNullParameter(exitCallback, "exitCallback");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final int getAwemeVideoScaleType(String awemeId) {
                    Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                    return 0;
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final Long getDuration(String videoId) {
                    Intrinsics.checkNotNullParameter(videoId, "videoId");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final IECVideoPlayer getECVideoPlayer(SimPlayerStrategyConfig config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final IECVideoPlayerPoolManager getECVideoPlayerPoolManager() {
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final IECVideoViewHelper getECVideoViewHelper(ViewGroup container) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final boolean hasVideoDataInCache(String id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void muteVideo(String sessionsId, boolean z) {
                    Intrinsics.checkNotNullParameter(sessionsId, "sessionsId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void pauseVideo(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final boolean playVideo(Context context, String videoId, String sessionId, ViewGroup viewGroup, boolean z, boolean z2, boolean z3, Function1<? super Long, Unit> function1, Function0<Unit> function0, AVScene aVScene) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(videoId, "videoId");
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void replayAwemeSource(String sessionId, String awemeId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void resumeVideo(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final void setAutoAudioFocusEnable(boolean z) {
                }

                @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
                public final Observable<Boolean> getVideoDataToCacheByIds(List<String> idList) {
                    Intrinsics.checkNotNullParameter(idList, "idList");
                    Observable<Boolean> observableJust = Observable.just(Boolean.FALSE);
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    return observableJust;
                }
            };
        }
        return iECHostVideoService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECLightMissionService getIECLightMissionService() {
        IECLightMissionService iECLightMissionService = C1DFS.LIZ.getIECLightMissionService();
        if (iECLightMissionService == null) {
            return new IECLightMissionService() { // from class: X.0jkT
                @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
                public final void checkLongLinkTask() {
                }

                @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
                public final void clearLongLinkTask() {
                }

                @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
                public final void dispatchShopPageTouchEvent(MotionEvent motionEvent, Object obj) {
                }

                @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
                public final Object getLifeCycleObserver(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
                public final void removeObserver(Activity activity, Object obj) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
                public final void setPageType(Integer num, String str) {
                }
            };
        }
        return iECLightMissionService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IEcTurnaroundService getIECTurnaroundService() {
        IEcTurnaroundService iECTurnaroundService = C1DFS.LIZ.getIECTurnaroundService();
        if (iECTurnaroundService == null) {
            return new IEcTurnaroundService() { // from class: X.1Fnw
                @Override // com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService
                public final void bindActivity(AppCompatActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService
                public final boolean onBackPressed() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService
                public final void tryAddBackThirdPartyAppBtn(Window window) {
                }

                @Override // com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService
                public final void tryAddTurnaroundView() {
                }
            };
        }
        return iECTurnaroundService;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getOHRHandResult(String str) {
        return C1DFS.LIZ.getOHRHandResult(str);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onConvertPagePause(int i) {
        C1DFS.LIZ.onConvertPagePause(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onConvertPageResume(int i) {
        C1DFS.LIZ.onConvertPageResume(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onEnterConvertPage(int i) {
        C1DFS.LIZ.onEnterConvertPage(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onLeaveConvertPage(int i) {
        C1DFS.LIZ.onLeaveConvertPage(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final JSONObject coverSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C1DFS.LIZ.coverSearchHistoryData(params);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final JSONObject getSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C1DFS.LIZ.getSearchHistoryData(params);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void setViewGroupNoZoom(ViewGroup view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1DFS.LIZ.setViewGroupNoZoom(view, i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getMallOpenSchema(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return C1DFS.LIZ.getMallOpenSchema(context, schema);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void tryInstallShoppingFakeIcon(String key, int i, Object obj, Function3<? super Integer, ? super String, ? super JSONObject, Unit> function3) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1DFS.LIZ.tryInstallShoppingFakeIcon(key, i, obj, function3);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void productDetailShotFilePathNotify(FragmentActivity fragmentActivity, String filePath, String extra, String screenShotWithQr) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(screenShotWithQr, "screenShotWithQr");
        C1DFS.LIZ.productDetailShotFilePathNotify(fragmentActivity, filePath, extra, screenShotWithQr);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void uploadOrderShowInfo(String itemId, String str, String str2, Function1<? super Integer, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C1DFS.LIZ.uploadOrderShowInfo(itemId, str, str2, function1, function0);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void postAdEvent(String tag, String label, String str, String creative_id, String str2, Map<String, ? extends Object> map, String str3, String str4) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creative_id, "creative_id");
        C1DFS.LIZ.postAdEvent(tag, label, str, creative_id, str2, map, str3, str4);
    }
}
