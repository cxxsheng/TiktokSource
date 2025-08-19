package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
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
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ipp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2399541Ipp implements IEShoppingHostService {
    public static final C2399541Ipp LIZIZ = new C2399541Ipp();
    public final /* synthetic */ IEShoppingHostService LIZ = C1DFR.LIZ;

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final JSONObject coverSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.coverSearchHistoryData(params);
    }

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
    public final void download3DMap() {
        this.LIZ.download3DMap();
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
    public final String getCurrentBcmChain() {
        return this.LIZ.getCurrentBcmChain();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Boolean getCurrentLivePlayerMute() {
        return this.LIZ.getCurrentLivePlayerMute();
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
    public final float getFontScale() {
        return this.LIZ.getFontScale();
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
    public final int getHomePageMallSource() {
        return this.LIZ.getHomePageMallSource();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final List<IECBridgeMethod> getHostJsb() {
        return this.LIZ.getHostJsb();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECAnchorV3HostService getIECAnchorV3HostService() {
        return this.LIZ.getIECAnchorV3HostService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECFeedHostService getIECFeedHostService() {
        return this.LIZ.getIECFeedHostService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECABHostService getIECHostABService() {
        return this.LIZ.getIECHostABService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECGeckoHostService getIECHostGeckoService() {
        return this.LIZ.getIECHostGeckoService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECPlayerHostService getIECHostPlayerService() {
        return this.LIZ.getIECHostPlayerService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECShareHostService getIECHostShareService() {
        return this.LIZ.getIECHostShareService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECVideoHostService getIECHostVideoService() {
        return this.LIZ.getIECHostVideoService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECLightMissionService getIECLightMissionService() {
        return this.LIZ.getIECLightMissionService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECOrderListHostService getIECOrderListService() {
        return this.LIZ.getIECOrderListService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECStoreHostService getIECStoreHostService() {
        return this.LIZ.getIECStoreHostService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IEcTurnaroundService getIECTurnaroundService() {
        return this.LIZ.getIECTurnaroundService();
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
    public final String getMallOpenSchema(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return this.LIZ.getMallOpenSchema(context, schema);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getNetErrorCode(Throwable th) {
        return this.LIZ.getNetErrorCode(th);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getOHRHandResult(String str) {
        return this.LIZ.getOHRHandResult(str);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getOrderSchema() {
        return this.LIZ.getOrderSchema();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IVideoPlaybackService getPlaybackService() {
        return this.LIZ.getPlaybackService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IPreConnectAbility getPreConnectAbility() {
        return this.LIZ.getPreConnectAbility();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final JSONObject getSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.getSearchHistoryData(params);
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
    public final Boolean hasLivePlayingMute() {
        return this.LIZ.hasLivePlayingMute();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean hasRegisterExternalBrowserService() {
        return this.LIZ.hasRegisterExternalBrowserService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void injectMallPrefetchJsb() {
        this.LIZ.injectMallPrefetchJsb();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isFirstLaunch() {
        return this.LIZ.isFirstLaunch();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isMultiMallSupported() {
        return this.LIZ.isMultiMallSupported();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isNightMode() {
        return this.LIZ.isNightMode();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isPad() {
        return this.LIZ.isPad();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isProfileTabLandingStrategyEnable() {
        return this.LIZ.isProfileTabLandingStrategyEnable();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isSearchScreenshotBubbleMobOpen() {
        return this.LIZ.isSearchScreenshotBubbleMobOpen();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isTabMallTabSupported() {
        return this.LIZ.isTabMallTabSupported();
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
    public final void onConvertPagePause(int i) {
        this.LIZ.onConvertPagePause(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onConvertPageResume(int i) {
        this.LIZ.onConvertPageResume(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onEnterConvertPage(int i) {
        this.LIZ.onEnterConvertPage(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onLeaveConvertPage(int i) {
        this.LIZ.onLeaveConvertPage(i);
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
    public final void postAdEvent(String tag, String label, String str, String creative_id, String str2, Map<String, ? extends Object> map, String str3, String str4) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creative_id, "creative_id");
        this.LIZ.postAdEvent(tag, label, str, creative_id, str2, map, str3, str4);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String prefetchMallGul(String schema, String pageName) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return this.LIZ.prefetchMallGul(schema, pageName);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void productDetailShotFilePathNotify(FragmentActivity fragmentActivity, String filePath, String extra, String screenShotWithQr) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(screenShotWithQr, "screenShotWithQr");
        this.LIZ.productDetailShotFilePathNotify(fragmentActivity, filePath, extra, screenShotWithQr);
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
    public final void setViewGroupNoZoom(ViewGroup view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.setViewGroupNoZoom(view, i);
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
    public final void tryInstallShoppingFakeIcon(String key, int i, Object obj, Function3<? super Integer, ? super String, ? super JSONObject, Unit> function3) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.tryInstallShoppingFakeIcon(key, i, obj, function3);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void uploadOrderShowInfo(String itemId, String str, String str2, Function1<? super Integer, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ.uploadOrderShowInfo(itemId, str, str2, function1, function0);
    }
}
