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
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public interface IBtmService {
    EventModelV1 addBtmEventParam(EventModelV1 eventModelV1);

    EventModelV3 addBtmEventParam(EventModelV3 eventModelV3);

    void checkEventParam(EventModelV1 eventModelV1);

    JSONObject createBtmChain(BtmItem btmItem);

    String createBtmId(BtmItem btmItem);

    String createExternalEvokeBtmToken(String str, String str2, BcmParams bcmParams);

    Map<String, Object> createFullyReportParams(String str, PageFinder pageFinder);

    String createJumpSourceBtmToken(BtmModel btmModel, boolean z);

    Map<String, Object> createReportParams(String str, PageFinder pageFinder, Set<String> set);

    boolean delayEventHook();

    boolean enableDeepLinkProcess(String str);

    boolean enableRouterMonitor();

    boolean fixBcmValueNotConvert();

    boolean fixSourceTokenError();

    Map<String, Object> generateBtmEventParams(String str, int i, String str2);

    IALogWriter getALogWriter();

    IActivityLifeCycleAopListener getActivityLifeCycleAopListener();

    IAppLog getAppLog();

    BtmPageInfo getBtmPageInfo(PageFinder pageFinder);

    Object getCurrentResumedPage();

    IOnHybridContainerLoadSchemaCallback getHybridContainerLoadSchemaCallback();

    Object getLastCreatedPage();

    String getLastPageBtm();

    BtmLaunchApi getLaunchApi();

    ILogWriter getLogWriter();

    IMonitor getMonitor();

    void getPageBtmWithSchemaAsync(String str, ISchemaCallback iSchemaCallback);

    String getPageId(PageFinder pageFinder);

    BtmPageLifecycle getPageLifecycle();

    Object getReportParamsByIdAndKey(String str, String str2);

    Object getReportParamsByKey(String str, String str2, PageFinder pageFinder);

    OnSettingUpdateCallback getSchemaSettingCallback();

    BtmThreadExecutor getThreadExecutor();

    Activity getTopActivity();

    void init();

    boolean isHybridContainer(View view);

    boolean judgeTopActivity();

    void monitorRegisterPageBtmEmpty(boolean z, String str, String str2);

    boolean onEventHook(Context context, String str, String str2, String str3, Long l, Long l2, Boolean bool, JSONObject jSONObject, boolean z);

    void onLowMemory();

    void onRegisterHybridContainer(HybridContainerClass hybridContainerClass);

    void onRegisterPage(BtmPageClass btmPageClass);

    void onRegisterPage(BtmPageInstance btmPageInstance);

    void onUnregisterPage(BtmPageInstance btmPageInstance);

    boolean processEventModel(EventModelV1 eventModelV1);

    boolean registerBtmPage(View view, String str, String str2);

    void registerBtmPageCallback(IBtmPageCallback iBtmPageCallback);

    void registerEventChecker(EventChecker eventChecker);

    boolean registerFEBtmPage(View view, String str, String str2, Boolean bool);

    void registerPageBtmWithSchemaAsync(String str, Object obj, String str2, String str3);

    boolean removeBcmChainPageId();

    boolean removeSearchTokenC();

    boolean removeSourceBtmTokenInQueue(String str);

    void setInitInActivity(Activity activity);

    void setInitTag(String str);

    void setStartNode(StartNodeInfo startNodeInfo);

    void unregisterBtmPageCallback(IBtmPageCallback iBtmPageCallback);

    void updateBtmPage(Object obj, String str);

    void updateLazyDataSettings();

    boolean useV2Api();

    boolean useV2ApiMall();

    /* loaded from: classes26.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Map generateBtmEventParams$default(IBtmService iBtmService, String str, int i, String str2, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    i = 0;
                }
                if ((i2 & 4) != 0) {
                    str2 = null;
                }
                return iBtmService.generateBtmEventParams(str, i, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateBtmEventParams");
        }
    }
}
