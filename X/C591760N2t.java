package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridLynxPreDecodeConfigDTO;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.lynx.service.api.ILynxKitService;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0N2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591760N2t implements IHybridHostService {
    public static final C591760N2t LIZIZ = new C591760N2t();
    public final /* synthetic */ IHybridHostService LIZ;

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final C0N31 IHybridHostRouterService() {
        return this.LIZ.IHybridHostRouterService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final Object addLiveFloatManagerListener(C0NFD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.addLiveFloatManagerListener(listener);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void attachDropFrameMonitorTo(String scene, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ.attachDropFrameMonitorTo(scene, recyclerView);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean enableJsbAsync() {
        return this.LIZ.enableJsbAsync();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void ensureNotReachHere(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.ensureNotReachHere(msg);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean forbidMallLoadInAbSchema() {
        return this.LIZ.forbidMallLoadInAbSchema();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final ILynxKitService geIlynxKitService() {
        return this.LIZ.geIlynxKitService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final Observable<Boolean> getAppBackgroundStateObservable() {
        return this.LIZ.getAppBackgroundStateObservable();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final IECNativeDataEngine getDataEngine(String engineName) {
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        return this.LIZ.getDataEngine(engineName);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC591780N2v getECPluginService() {
        this.LIZ.getECPluginService();
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final IHybridHostABService getHostAB() {
        return this.LIZ.getHostAB();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final IHybridECSdkService getHybridECSdkService() {
        return this.LIZ.getHybridECSdkService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final IHybridLynxHostService getHybridLynxHostService() {
        return this.LIZ.getHybridLynxHostService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC591770N2u getIECVideoPreloadManager() {
        return this.LIZ.getIECVideoPreloadManager();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final IHybridHostALogService getIHybridHostALogService() {
        return this.LIZ.getIHybridHostALogService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC589760Mxv getIHybridHostAppInfo() {
        return this.LIZ.getIHybridHostAppInfo();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC585640MrH getIHybridHostECSchemaMonitorService() {
        return this.LIZ.getIHybridHostECSchemaMonitorService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final C0N50 getIHybridHostEventService() {
        return this.LIZ.getIHybridHostEventService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC589740Mxt getIHybridHostFrescoService() {
        return this.LIZ.getIHybridHostFrescoService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final C0N4J getIHybridHostKVService() {
        return this.LIZ.getIHybridHostKVService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC591810N2y getIHybridHostNetService() {
        return this.LIZ.getIHybridHostNetService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC591450N1o getIHybridHostUIService() {
        return this.LIZ.getIHybridHostUIService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final IHybridHostUserService getIHybridHostUserService() {
        return this.LIZ.getIHybridHostUserService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC590720MzT getIHybridPluginService() {
        return this.LIZ.getIHybridPluginService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final Integer getLocationPermissionParam() {
        return this.LIZ.getLocationPermissionParam();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final View getLoginGuideView(Context context, Function0<Unit> clickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return this.LIZ.getLoginGuideView(context, clickListener);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final Map<Integer, ECHybridLynxPreDecodeConfigDTO> getLynxCardPreDecodeData() {
        return this.LIZ.getLynxCardPreDecodeData();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC587670MuY getMallOptService() {
        return this.LIZ.getMallOptService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC585290Mqi getMallScrollService() {
        return this.LIZ.getMallScrollService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean getMallShowFeedTabs() {
        return this.LIZ.getMallShowFeedTabs();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean getMallUseNewHeaderCard() {
        return this.LIZ.getMallUseNewHeaderCard();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final Boolean getRecommendStatus() {
        return this.LIZ.getRecommendStatus();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean getStorageTheme(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return this.LIZ.getStorageTheme(pageName);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final InterfaceC587300Mtx gylLoadMoreContainer(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZ.gylLoadMoreContainer(ctx);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void installDesktopApp(String sceneName, String enterFrom, String guideStyleType, String needLoading) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        Intrinsics.checkNotNullParameter(needLoading, "needLoading");
        this.LIZ.installDesktopApp(sceneName, enterFrom, guideStyleType, needLoading);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean isFoldDevice() {
        return this.LIZ.isFoldDevice();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean isInMallTab(Activity activity) {
        return this.LIZ.isInMallTab(activity);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean isInnerPushShowing() {
        return this.LIZ.isInnerPushShowing();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean isMallTopTabSupported() {
        return this.LIZ.isMallTopTabSupported();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean isPadDevice() {
        return this.LIZ.isPadDevice();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean isSearchNewAbSchema(String str) {
        return this.LIZ.isSearchNewAbSchema(str);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean isShowingFloatLive() {
        return this.LIZ.isShowingFloatLive();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean liveSdkInitFinished() {
        return this.LIZ.liveSdkInitFinished();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean needCheckLoginState() {
        return this.LIZ.needCheckLoginState();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void preloadFloatLive(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.preloadFloatLive(activity);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void recordPerformanceTimestamp(String str) {
        this.LIZ.recordPerformanceTimestamp(str);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void refreshTabTheme(String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ.refreshTabTheme(pageName, z);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void removeLiveFloatManagerListener(Object listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.removeLiveFloatManagerListener(listener);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void reportThreadPoolInfo(JSONObject jSONObject) {
        this.LIZ.reportThreadPoolInfo(jSONObject);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final boolean resumeMallAfterFinish() {
        return this.LIZ.resumeMallAfterFinish();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void showOrHideFloatLive(boolean z, Fragment fragment, FrameLayout rootView, String str, long j, boolean z2, HashMap<String, String> map, RelativeLayout.LayoutParams layoutParams, boolean z3) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ.showOrHideFloatLive(z, fragment, rootView, str, j, z2, map, layoutParams, z3);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void toggleLiveAudio(boolean z) {
        this.LIZ.toggleLiveAudio(z);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void ttWebWarmUpAsync(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.ttWebWarmUpAsync(context);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public final void updateThemeStorage(Context context, String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ.updateThemeStorage(context, pageName, z);
    }

    public C591760N2t() {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Intrinsics.checkNotNull(iHybridHostServiceObtainECHostService);
        this.LIZ = iHybridHostServiceObtainECHostService;
    }
}
