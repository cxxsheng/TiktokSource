package com.bytedance.android.btm.api.inner;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmLaunchApi;
import com.bytedance.android.btm.api.BtmPageClass;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.btm.api.IOnHybridContainerLoadSchemaCallback;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.EventChecker;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.PageHideParams;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class EmptyServiceImpl implements IBtmService {
    public static final EmptyServiceImpl INSTANCE = new EmptyServiceImpl();
    public static final EmptyServiceImpl$emptyAppLog$1 emptyAppLog = new IAppLog() { // from class: com.bytedance.android.btm.api.inner.EmptyServiceImpl$emptyAppLog$1
        @Override // com.bytedance.android.btm.api.inner.IAppLog
        public void onEventV1(EventModelV1 eventModelV1) {
        }

        @Override // com.bytedance.android.btm.api.inner.IAppLog
        public void onEventV3(EventModelV3 eventModelV3) {
        }
    };
    public static final EmptyServiceImpl$emptyMonitor$1 emptyMonitor = new IMonitor() { // from class: com.bytedance.android.btm.api.inner.EmptyServiceImpl$emptyMonitor$1
        @Override // com.bytedance.android.btm.api.inner.IMonitor
        public void check(boolean z, Function0<? extends Object> function0) {
        }

        @Override // com.bytedance.android.btm.api.inner.IMonitor
        public void checkPageBtm(String str, String str2, int i) {
        }

        @Override // com.bytedance.android.btm.api.inner.IMonitor
        public void monitor(int i, String str, Object obj, Throwable th, boolean z) {
        }

        @Override // com.bytedance.android.btm.api.inner.IMonitor
        public void monitor(int i, String str, Object obj, Throwable th, boolean z, Function1<? super JSONObject, Unit> function1) {
        }

        @Override // com.bytedance.android.btm.api.inner.IMonitor
        public void monitor(int i, String str, String str2, Object obj, Throwable th, boolean z, Function1<? super JSONObject, Unit> function1) {
        }
    };
    public static final EmptyServiceImpl$emptyActivityLifeCycleAopListener$1 emptyActivityLifeCycleAopListener = new IActivityLifeCycleAopListener() { // from class: com.bytedance.android.btm.api.inner.EmptyServiceImpl$emptyActivityLifeCycleAopListener$1
        @Override // com.bytedance.android.btm.api.inner.IActivityLifeCycleAopListener
        public void onActivityPreResumeAop(Activity activity) {
        }

        @Override // com.bytedance.android.btm.api.inner.IActivityLifeCycleAopListener
        public void onActivityPreStartAop(Activity activity) {
        }
    };
    public static final EmptyServiceImpl$emptyLifecycle$1 emptyLifecycle = new BtmPageLifecycle() { // from class: com.bytedance.android.btm.api.inner.EmptyServiceImpl$emptyLifecycle$1
        @Override // com.bytedance.android.btm.api.BtmPageLifecycle
        public BtmPageLifecycle.State getNativeState(Object obj) {
            return null;
        }

        @Override // com.bytedance.android.btm.api.BtmPageLifecycle
        public BtmPageLifecycle.State getPageState(Object obj) {
            return null;
        }

        @Override // com.bytedance.android.btm.api.BtmPageLifecycle
        public void onPageDestroy(Object obj) {
        }

        @Override // com.bytedance.android.btm.api.BtmPageLifecycle
        public void onPageHide(Object obj, Boolean bool, PageHideParams pageHideParams) {
        }

        @Override // com.bytedance.android.btm.api.BtmPageLifecycle
        public void onPageShow(Object obj, Boolean bool, PageShowParams pageShowParams) {
        }

        @Override // com.bytedance.android.btm.api.BtmPageLifecycle
        public void setNativeState(Object obj, BtmPageLifecycle.State state) {
        }

        @Override // com.bytedance.android.btm.api.BtmPageLifecycle
        public void setUserVisibleHint(Object obj, boolean z) {
        }

        @Override // com.bytedance.android.btm.api.BtmPageLifecycle
        public boolean setUserVisibleHintCore(Object obj, boolean z, boolean z2, PageShowParams pageShowParams) {
            return false;
        }
    };
    public static final EmptyServiceImpl$emptyThreadExecutor$1 emptyThreadExecutor = new BtmThreadExecutor() { // from class: com.bytedance.android.btm.api.inner.EmptyServiceImpl$emptyThreadExecutor$1
        @Override // com.bytedance.android.btm.api.BtmThreadExecutor
        public void submitCPUTask(Runnable runnable, boolean z) {
        }

        @Override // com.bytedance.android.btm.api.BtmThreadExecutor
        public void submitIOTask(Runnable runnable, boolean z) {
        }

        @Override // com.bytedance.android.btm.api.BtmThreadExecutor
        public void submitScheduledTask(Runnable runnable, long j) {
        }
    };
    public static final EmptyServiceImpl$emptyLaunch$1 emptyLaunch = new BtmLaunchApi() { // from class: com.bytedance.android.btm.api.inner.EmptyServiceImpl$emptyLaunch$1
        @Override // com.bytedance.android.btm.api.BtmLaunchApi
        public String getLaunchMode() {
            return "";
        }

        @Override // com.bytedance.android.btm.api.BtmLaunchApi
        public void onAppExit() {
        }
    };
    public static final EmptyServiceImpl$emptyCallback$1 emptyCallback = new OnSettingUpdateCallback() { // from class: com.bytedance.android.btm.api.inner.EmptyServiceImpl$emptyCallback$1
        @Override // com.bytedance.android.btm.api.depend.OnSettingUpdateCallback
        public void callback() {
        }
    };

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void checkEventParam(EventModelV1 eventModelV1) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String createBtmId(BtmItem btmItem) {
        return "";
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String createExternalEvokeBtmToken(String str, String str2, BcmParams bcmParams) {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String createJumpSourceBtmToken(BtmModel btmModel, boolean z) {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean delayEventHook() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean enableDeepLinkProcess(String str) {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean enableRouterMonitor() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean fixBcmValueNotConvert() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean fixSourceTokenError() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IALogWriter getALogWriter() {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public BtmPageInfo getBtmPageInfo(PageFinder pageFinder) {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Object getCurrentResumedPage() {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Object getLastCreatedPage() {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String getLastPageBtm() {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public ILogWriter getLogWriter() {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String getPageId(PageFinder pageFinder) {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Object getReportParamsByIdAndKey(String str, String str2) {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Object getReportParamsByKey(String str, String str2, PageFinder pageFinder) {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Activity getTopActivity() {
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void init() {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean isHybridContainer(View view) {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean judgeTopActivity() {
        return true;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void monitorRegisterPageBtmEmpty(boolean z, String str, String str2) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean onEventHook(Context context, String str, String str2, String str3, Long l, Long l2, Boolean bool, JSONObject jSONObject, boolean z) {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onLowMemory() {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onRegisterHybridContainer(HybridContainerClass hybridContainerClass) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onRegisterPage(BtmPageClass btmPageClass) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onRegisterPage(BtmPageInstance btmPageInstance) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onUnregisterPage(BtmPageInstance btmPageInstance) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean processEventModel(EventModelV1 eventModelV1) {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean registerBtmPage(View view, String str, String str2) {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void registerBtmPageCallback(IBtmPageCallback iBtmPageCallback) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void registerEventChecker(EventChecker eventChecker) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean registerFEBtmPage(View view, String str, String str2, Boolean bool) {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void registerPageBtmWithSchemaAsync(String str, Object obj, String str2, String str3) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean removeBcmChainPageId() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean removeSearchTokenC() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean removeSourceBtmTokenInQueue(String str) {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void setInitInActivity(Activity activity) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void setInitTag(String str) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void setStartNode(StartNodeInfo startNodeInfo) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void unregisterBtmPageCallback(IBtmPageCallback iBtmPageCallback) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void updateBtmPage(Object obj, String str) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void updateLazyDataSettings() {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean useV2Api() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean useV2ApiMall() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IActivityLifeCycleAopListener getActivityLifeCycleAopListener() {
        return emptyActivityLifeCycleAopListener;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IAppLog getAppLog() {
        return emptyAppLog;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public BtmLaunchApi getLaunchApi() {
        return emptyLaunch;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IMonitor getMonitor() {
        return emptyMonitor;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public BtmPageLifecycle getPageLifecycle() {
        return emptyLifecycle;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public OnSettingUpdateCallback getSchemaSettingCallback() {
        return emptyCallback;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public BtmThreadExecutor getThreadExecutor() {
        return emptyThreadExecutor;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IOnHybridContainerLoadSchemaCallback getHybridContainerLoadSchemaCallback() {
        return new IOnHybridContainerLoadSchemaCallback() { // from class: com.bytedance.android.btm.api.inner.EmptyServiceImpl.getHybridContainerLoadSchemaCallback.1
            @Override // com.bytedance.android.btm.api.IOnHybridContainerLoadSchemaCallback
            public void registerHybridContainerSchemaPageAsync(String str, View view, String str2, String str3) {
            }
        };
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public JSONObject createBtmChain(BtmItem btmItem) {
        return new JSONObject();
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public EventModelV3 addBtmEventParam(EventModelV3 eventModelV3) {
        JSONObject params = eventModelV3.getParams();
        if (params != null) {
            params.remove("btm_id");
        }
        return eventModelV3;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public EventModelV1 addBtmEventParam(EventModelV1 eventModelV1) {
        JSONObject ext_json = eventModelV1.getExt_json();
        if (ext_json != null) {
            ext_json.remove("btm_id");
        }
        return eventModelV1;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Map<String, Object> createFullyReportParams(String str, PageFinder pageFinder) {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void getPageBtmWithSchemaAsync(String str, ISchemaCallback iSchemaCallback) {
        iSchemaCallback.call("");
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Map<String, Object> createReportParams(String str, PageFinder pageFinder, Set<String> set) {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Map<String, Object> generateBtmEventParams(String str, int i, String str2) {
        return new LinkedHashMap();
    }
}
