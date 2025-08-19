package com.bytedance.android.btm.api;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.EmptyServiceImpl;
import com.bytedance.android.btm.api.inner.IBtmService;
import com.bytedance.android.btm.api.inner.ISchemaCallback;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.BtmSDKBuilder;
import com.bytedance.android.btm.api.model.EventChecker;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.PageHideParams;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmSDK {
    public static final BtmSDK INSTANCE = new BtmSDK();
    public static final Lazy service$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(95));

    public final String getBtmJsbVersion() {
        return "20000";
    }

    public final IBtmService getService() {
        return (IBtmService) service$delegate.getValue();
    }

    public final BtmHostDependManager getDepend() {
        return BtmHostDependManager.INSTANCE;
    }

    public final void updateLazyDataSettings() {
        getService().updateLazyDataSettings();
    }

    public final boolean delayEventHook() {
        return getService().delayEventHook();
    }

    public final boolean enableRouterMonitor() {
        return getService().enableRouterMonitor();
    }

    public final boolean fixBcmValueNotConvert() {
        return getService().fixBcmValueNotConvert();
    }

    public final Object getCurrentResumedPage() {
        return getService().getCurrentResumedPage();
    }

    public final Object getLastCreatedPage() {
        return getService().getLastCreatedPage();
    }

    public final BtmLaunchApi getLaunchApi() {
        return getService().getLaunchApi();
    }

    public final IOnHybridContainerLoadSchemaCallback getOnHybridContainerLoadSchemaCallback() {
        return getService().getHybridContainerLoadSchemaCallback();
    }

    public final BtmPageLifecycle getPageLifecycle() {
        return getService().getPageLifecycle();
    }

    public final BtmThreadExecutor getThreadExecutor() {
        return getService().getThreadExecutor();
    }

    public final void initByLazy() {
        BtmHostDependManager.INSTANCE.initDependByLazy$btm_api_cnRelease();
        getService().init();
    }

    public final boolean removeBcmChainPageId() {
        return getService().removeBcmChainPageId();
    }

    public final boolean removeSearchTokenC() {
        return getService().removeSearchTokenC();
    }

    public final boolean useV2Api() {
        return getService().useV2ApiMall();
    }

    public final IBtmService createService() {
        try {
            try {
                Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.btm.impl.BtmServiceImpl").getDeclaredConstructor(new Class[0]);
                Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(new Object[0]);
                if (objNewInstance != null) {
                    return (IBtmService) objNewInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.btm.api.inner.IBtmService");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.api.BtmSDK", "cser", "java/lang/Throwable", ProfileManager.VERSION);
                return EmptyServiceImpl.INSTANCE;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.bt.api.BtmSDK", "cser", "java/lang/Throwable", ProfileManager.VERSION);
            return EmptyServiceImpl.INSTANCE;
        }
    }

    public final void externalEvoke(StartNodeInfo startNodeInfo) {
        getService().setStartNode(startNodeInfo);
    }

    public final void registerBtmPageCallback(IBtmPageCallback iBtmPageCallback) {
        getService().registerBtmPageCallback(iBtmPageCallback);
    }

    public final void registerBtmPageOnCreate(ActivityPageInstance activityPageInstance) {
        getDepend().registerBtmPageOnCreate(activityPageInstance);
    }

    public final void registerEventChecker(EventChecker eventChecker) {
        getService().registerEventChecker(eventChecker);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "registerBtmPageOnCreate", imports = {}))
    public final void registerPageClass(BtmPageClass btmPageClass) {
        getDepend().registerPageClass(btmPageClass);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "registerBtmPageOnCreate", imports = {}))
    public final void registerPageInstance(BtmPageInstance btmPageInstance) {
        getDepend().registerPageInstance(btmPageInstance);
    }

    public final void setInitInActivity(Activity activity) {
        getService().setInitInActivity(activity);
    }

    public final void setInitTag(String str) {
        getService().setInitTag(str);
    }

    public final void unregisterBtmPageCallback(IBtmPageCallback iBtmPageCallback) {
        getService().unregisterBtmPageCallback(iBtmPageCallback);
    }

    public final void unregisterPageInstance(Object obj) {
        getDepend().unregisterPageInstance(obj);
    }

    public final EventModelV1 addBtmEventParam(EventModelV1 eventModelV1) {
        return getService().addBtmEventParam(eventModelV1);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "createReportParams || createJumpSourceBtmToken", imports = {}))
    public final JSONObject createBtmChain(BtmItem btmItem) {
        return getService().createBtmChain(btmItem);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "createReportParams || createJumpSourceBtmToken", imports = {}))
    public final String createBtmId(BtmItem btmItem) {
        return getService().createBtmId(btmItem);
    }

    public final String createJumpSourceBtmToken(BtmModel btmModel) {
        return getService().createJumpSourceBtmToken(btmModel, false);
    }

    public final String createJumpSourceBtmTokenForJSB(BtmModel btmModel) {
        return getService().createJumpSourceBtmToken(btmModel, true);
    }

    public final boolean enableExternalEvokeAbility(String str) {
        return getService().enableDeepLinkProcess(str);
    }

    public final BtmPageInfo getBtmPageInfo(PageFinder pageFinder) {
        return getService().getBtmPageInfo(pageFinder);
    }

    public final String getPageId(PageFinder pageFinder) {
        return getService().getPageId(pageFinder);
    }

    public final void init(BtmSDKBuilder btmSDKBuilder) {
        BtmHostDependManager.INSTANCE.initDepend$btm_api_cnRelease(btmSDKBuilder);
        getService().init();
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "createReportParams", imports = {}))
    public final String obtainEventBtmParams(BtmItem btmItem) {
        btmItem.set_enterPage(Boolean.FALSE);
        return getService().createBtmId(btmItem);
    }

    public final boolean processEventModel(EventModelV1 eventModelV1) {
        return getService().processEventModel(eventModelV1);
    }

    public final void registerBtmPageOnCreate(FragmentPageInstance fragmentPageInstance) {
        getDepend().registerBtmPageOnCreate(fragmentPageInstance);
    }

    public final boolean removeSourceBtmTokenInQueue(String str) {
        return getService().removeSourceBtmTokenInQueue(str);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "createJumpSourceBtmToken", imports = {}))
    public final void willJumpToNextPage(BtmItem btmItem) {
        btmItem.set_enterPage(Boolean.TRUE);
        getService().createBtmId(btmItem);
    }

    public final EventModelV3 addBtmEventParam(EventModelV3 eventModelV3) {
        return getService().addBtmEventParam(eventModelV3);
    }

    public final void getPageBtmWithSchemaAsync(String str, ISchemaCallback iSchemaCallback) {
        getService().getPageBtmWithSchemaAsync(str, iSchemaCallback);
    }

    public final void onPageHide(Fragment fragment, Boolean bool) {
        onPageHide(fragment, bool, (PageHideParams) null);
    }

    public final void onPageShow(Fragment fragment, Boolean bool) {
        onPageShow(fragment, bool, (PageShowParams) null);
    }

    public final void updateBtmPage(Fragment fragment, String str) {
        getService().updateBtmPage(fragment, str);
    }

    public final Map<String, Object> createFullyReportParams(String str, PageFinder pageFinder) {
        return getService().createFullyReportParams(str, pageFinder);
    }

    @Deprecated(message = "page必须为Activity/Fragment类型")
    public final void onPageHide(Object obj, Boolean bool) {
        onPageHide(obj, bool, (PageHideParams) null);
    }

    public final void onPageShow(Activity activity, Boolean bool) {
        onPageShow(activity, bool, (PageShowParams) null);
    }

    public final void updateBtmPage(Activity activity, String str) {
        getService().updateBtmPage(activity, str);
    }

    public final Map<String, Object> createReportParams(String str, PageFinder pageFinder) {
        return getService().createReportParams(str, pageFinder, null);
    }

    public final void onPageHide(Activity activity, Boolean bool) {
        onPageHide(activity, bool, (PageHideParams) null);
    }

    @Deprecated(message = "page必须为Activity/Fragment类型")
    public final void onPageShow(Object obj, Boolean bool) {
        onPageShow(obj, bool, (PageShowParams) null);
    }

    @Deprecated(message = "biz out of use")
    public final BcmRawChain getBcmChainByFinder(PageFinder pageFinder, List<String> list, int i) {
        return BcmSDK.LIZ(pageFinder, list, i);
    }

    @Deprecated(message = "biz out of use")
    public final BcmRawChain getBcmChainByToken(String str, List<String> list, int i) {
        return BcmSDK.LIZ.getBcmChainByToken(str, list, i, false);
    }

    public final String createExternalEvokeBtmToken(String str, String str2, BcmParams bcmParams) {
        return getService().createExternalEvokeBtmToken(str, str2, bcmParams);
    }

    public final Map<String, Object> createReportParams(String str, PageFinder pageFinder, Set<String> set) {
        return getService().createReportParams(str, pageFinder, set);
    }

    public final Map<String, Object> generateBtmEventParams(String str, int i, String str2) {
        return getService().generateBtmEventParams(str, i, str2);
    }

    public final BcmRawChain getBcmChainByBtmModel(BtmModel btmModel, int i, boolean z) {
        return BcmSDK.LIZ.getBcmChainByBtmModel(btmModel, CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance"), i, z);
    }

    public final BcmRawChain getBcmChainByFinder(PageFinder pageFinder, int i, boolean z) {
        return BcmSDK.LIZ.getBcmChainByFinder(pageFinder, CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance"), i, z);
    }

    public final BcmRawChain getBcmChainByToken(String str, int i, boolean z) {
        return BcmSDK.LIZ.getBcmChainByToken(str, CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance"), i, z);
    }

    public final Object getReportParamsByKey(String str, String str2, PageFinder pageFinder) {
        return getService().getReportParamsByKey(str, str2, pageFinder);
    }

    public final boolean registerBtmPage(View view, String str, String str2) {
        return getService().registerBtmPage(view, str, str2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "registerBtmPageOnCreate", imports = {}))
    public final void registerPageInstance(Object obj, String str, boolean z) {
        getDepend().registerPageInstance(obj, str, z);
    }

    public final void setBcmPageParams(PageFinder pageFinder, BcmParams bcmParams, boolean z) {
        BcmSDK.LIZIZ.getClass();
        BcmSDK.LIZIZ(pageFinder, bcmParams, z);
    }

    public final String createJumpSourceBtmToken(String str, PageFinder pageFinder, BcmParams bcmParams) {
        IBtmService service = getService();
        BtmModel btmModel = new BtmModel();
        btmModel.setBtm(str);
        btmModel.setPageFinder(pageFinder);
        btmModel.setBcm(bcmParams);
        return service.createJumpSourceBtmToken(btmModel, false);
    }

    public final void registerBtmPageOnCreate(Activity activity, String str, String str2) {
        registerBtmPageOnCreate(new ActivityPageInstance(activity, str, true, false, false, str2));
    }

    @Deprecated(message = "page必须为Activity/Fragment类型")
    public final void onPageHide(Object obj, Boolean bool, PageHideParams pageHideParams) {
        String name;
        if (obj != null) {
            name = obj.getClass().getName();
        } else {
            name = null;
        }
        ALogger.INSTANCE.btmApi("NA_onPageHide", false, new ALambdaS174S1200000_50(name, bool, pageHideParams, 1));
        getPageLifecycle().onPageHide(obj, bool, pageHideParams);
    }

    public final void onPageShow(Fragment fragment, Boolean bool, PageShowParams pageShowParams) {
        String name;
        if (fragment != null) {
            name = fragment.getClass().getName();
        } else {
            name = null;
        }
        ALogger.INSTANCE.btmApi("NA_onPageShow", false, new ALambdaS174S1200000_50(name, bool, pageShowParams, 6));
        getPageLifecycle().onPageShow(fragment, bool, pageShowParams);
    }

    public final void registerBtmPageOnCreate(Fragment fragment, String str, String str2) {
        registerBtmPageOnCreate(new FragmentPageInstance(fragment, str, true, false, false, str2));
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "registerBtmPageOnCreate", imports = {}))
    public final void registerPageClass(Class<?> cls, String str, boolean z) {
        getDepend().registerPageClass(cls, str, z, false);
    }

    public final void onPageHide(Fragment fragment, Boolean bool, PageHideParams pageHideParams) {
        String name;
        if (fragment != null) {
            name = fragment.getClass().getName();
        } else {
            name = null;
        }
        ALogger.INSTANCE.btmApi("NA_onPageHide", false, new ALambdaS174S1200000_50(name, bool, pageHideParams, 3));
        getPageLifecycle().onPageHide(fragment, bool, pageHideParams);
    }

    @Deprecated(message = "page必须为Activity/Fragment类型")
    public final void onPageShow(Object obj, Boolean bool, PageShowParams pageShowParams) {
        String name;
        if (obj != null) {
            name = obj.getClass().getName();
        } else {
            name = null;
        }
        ALogger.INSTANCE.btmApi("NA_onPageShow", false, new ALambdaS174S1200000_50(name, bool, pageShowParams, 4));
        getPageLifecycle().onPageShow(obj, bool, pageShowParams);
    }

    public final void onPageHide(Activity activity, Boolean bool, PageHideParams pageHideParams) {
        String name;
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        ALogger.INSTANCE.btmApi("NA_onPageHide", false, new ALambdaS174S1200000_50(name, bool, pageHideParams, 2));
        getPageLifecycle().onPageHide(activity, bool, pageHideParams);
    }

    public final void onPageShow(Activity activity, Boolean bool, PageShowParams pageShowParams) {
        String name;
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        ALogger.INSTANCE.btmApi("NA_onPageShow", false, new ALambdaS174S1200000_50(name, bool, pageShowParams, 5));
        getPageLifecycle().onPageShow(activity, bool, pageShowParams);
    }

    public final void registerPageBtmWithSchemaAsync(String str, Object obj, String str2, String str3) {
        getService().registerPageBtmWithSchemaAsync(str, obj, str2, str3);
    }

    public final boolean registerFEBtmPage(View view, String str, String str2, Boolean bool) {
        return getService().registerFEBtmPage(view, str, str2, bool);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "registerBtmPageOnCreate", imports = {}))
    public final void registerPageClass(Class<?> cls, String str, boolean z, boolean z2) {
        getDepend().registerPageClass(cls, str, z, z2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "registerBtmPageOnCreate", imports = {}))
    public final void registerPageClass(String str, String str2, boolean z, boolean z2) {
        getDepend().registerPageClass(str, str2, z, z2);
    }

    public final boolean onEventHook(Context context, String str, String str2, String str3, Long l, Long l2, Boolean bool, JSONObject jSONObject, boolean z) {
        return getService().onEventHook(context, str, str2, str3, l, l2, bool, jSONObject, z);
    }
}
