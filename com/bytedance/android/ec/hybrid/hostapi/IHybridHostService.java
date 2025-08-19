package com.bytedance.android.ec.hybrid.hostapi;

import X.C0N31;
import X.C0N4J;
import X.C0N50;
import X.C0NFD;
import X.InterfaceC585290Mqi;
import X.InterfaceC585640MrH;
import X.InterfaceC587300Mtx;
import X.InterfaceC587670MuY;
import X.InterfaceC589740Mxt;
import X.InterfaceC589760Mxv;
import X.InterfaceC590720MzT;
import X.InterfaceC591450N1o;
import X.InterfaceC591770N2u;
import X.InterfaceC591780N2v;
import X.InterfaceC591810N2y;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridLynxPreDecodeConfigDTO;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.lynx.service.api.ILynxKitService;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IHybridHostService {
    C0N31 IHybridHostRouterService();

    Object addLiveFloatManagerListener(C0NFD c0nfd);

    void attachDropFrameMonitorTo(String str, RecyclerView recyclerView);

    boolean enableJsbAsync();

    void ensureNotReachHere(String str);

    boolean forbidMallLoadInAbSchema();

    ILynxKitService geIlynxKitService();

    Observable<Boolean> getAppBackgroundStateObservable();

    IECNativeDataEngine getDataEngine(String str);

    InterfaceC591780N2v getECPluginService();

    IHybridHostABService getHostAB();

    IHybridECSdkService getHybridECSdkService();

    IHybridLynxHostService getHybridLynxHostService();

    InterfaceC591770N2u getIECVideoPreloadManager();

    IHybridHostALogService getIHybridHostALogService();

    InterfaceC589760Mxv getIHybridHostAppInfo();

    InterfaceC585640MrH getIHybridHostECSchemaMonitorService();

    C0N50 getIHybridHostEventService();

    InterfaceC589740Mxt getIHybridHostFrescoService();

    C0N4J getIHybridHostKVService();

    InterfaceC591810N2y getIHybridHostNetService();

    InterfaceC591450N1o getIHybridHostUIService();

    IHybridHostUserService getIHybridHostUserService();

    InterfaceC590720MzT getIHybridPluginService();

    Integer getLocationPermissionParam();

    View getLoginGuideView(Context context, Function0<Unit> function0);

    Map<Integer, ECHybridLynxPreDecodeConfigDTO> getLynxCardPreDecodeData();

    InterfaceC587670MuY getMallOptService();

    InterfaceC585290Mqi getMallScrollService();

    boolean getMallShowFeedTabs();

    boolean getMallUseNewHeaderCard();

    Boolean getRecommendStatus();

    boolean getStorageTheme(String str);

    InterfaceC587300Mtx gylLoadMoreContainer(Context context);

    void installDesktopApp(String str, String str2, String str3, String str4);

    boolean isFoldDevice();

    boolean isInMallTab(Activity activity);

    boolean isInnerPushShowing();

    boolean isMallTopTabSupported();

    boolean isPadDevice();

    boolean isSearchNewAbSchema(String str);

    boolean isShowingFloatLive();

    boolean liveSdkInitFinished();

    boolean needCheckLoginState();

    void preloadFloatLive(Activity activity);

    void recordPerformanceTimestamp(String str);

    void refreshTabTheme(String str, boolean z);

    void removeLiveFloatManagerListener(Object obj);

    void reportThreadPoolInfo(JSONObject jSONObject);

    boolean resumeMallAfterFinish();

    void showOrHideFloatLive(boolean z, Fragment fragment, FrameLayout frameLayout, String str, long j, boolean z2, HashMap<String, String> map, RelativeLayout.LayoutParams layoutParams, boolean z3);

    void toggleLiveAudio(boolean z);

    void ttWebWarmUpAsync(Context context);

    void updateThemeStorage(Context context, String str, boolean z);
}
