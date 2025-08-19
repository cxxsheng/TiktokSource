package com.bytedance.android.btm.impl;

import X.C025S;
import X.C1414320mnb;
import X.C1F00;
import X.C1F07;
import X.C1F0E;
import X.C1F0H;
import X.C20308514Rs;
import X.C2302851EyG;
import X.C2303151Eyk;
import X.C2303321Ez1;
import X.C2303881Ezv;
import X.C2304101F0r;
import X.C438700H2b;
import X.InterfaceC2214971Bfo;
import X.InterfaceC2303331Ez2;
import X.InterfaceC2303751Ezi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmLaunchApi;
import com.bytedance.android.btm.api.BtmPageClass;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.btm.api.IOnHybridContainerLoadSchemaCallback;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.EmptyServiceImpl;
import com.bytedance.android.btm.api.inner.IALogWriter;
import com.bytedance.android.btm.api.inner.IActivityLifeCycleAopListener;
import com.bytedance.android.btm.api.inner.IAppLog;
import com.bytedance.android.btm.api.inner.IBtmService;
import com.bytedance.android.btm.api.inner.ILogWriter;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.inner.ISchemaCallback;
import com.bytedance.android.btm.api.inner.Logger;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.model.Event2CheckModel;
import com.bytedance.android.btm.api.model.EventChecker;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback;
import com.bytedance.android.btm.api.provider.BtmDefaultConfigProvider;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.btm.impl.event.BtmEventParamFiller;
import com.bytedance.android.btm.impl.event.EventCheckerManager;
import com.bytedance.android.btm.impl.event.EventParamConfigSetting;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageFinder;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.BufferQueue;
import com.bytedance.android.btm.impl.page.HybridContainerFinder;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.AppLifecycleCallback;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.ProcessRecycleDiskCache;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.BtmActivityLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.BtmManualLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.android.btm.impl.pageshow.checker.DuplicatedEnterPageChecker;
import com.bytedance.android.btm.impl.schema.SchemaSetting;
import com.bytedance.android.btm.impl.schema.SchemaUtils;
import com.bytedance.android.btm.impl.schema.SchemaUtils$registerPageBtmWithSchemaAsync$1;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.share.ShareManager;
import com.bytedance.android.btm.impl.startnode.StartNodeManager;
import com.bytedance.android.btm.impl.util.SchemaPathUtil;
import com.bytedance.android.btm.impl.virtualnode.VirtualNodeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS157S1200000_29;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS36S2000000_4;
import kotlin.jvm.internal.ALambdaS45S2000000_29;
import kotlin.jvm.internal.ALambdaS53S0010000_1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmServiceImpl implements IBtmService {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final BtmServiceImpl INSTANCE;
    public static final String TAG_CLASS_PREFIX;
    public static final String TAG_INIT;
    public static C438700H2b<Activity> initInActivity;
    public static final LazySet saveCacheCallback$delegate;

    public final InterfaceC2303331Ez2 getSaveCacheCallback() {
        return (InterfaceC2303331Ez2) saveCacheCallback$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onRegisterHybridContainer(HybridContainerClass hybridContainerClass) {
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onRegisterPage(BtmPageClass btmPageClass) {
    }

    public final void setSaveCacheCallback(InterfaceC2303331Ez2 interfaceC2303331Ez2) {
        saveCacheCallback$delegate.setValue(this, $$delegatedProperties[0], interfaceC2303331Ez2);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IActivityLifeCycleAopListener getActivityLifeCycleAopListener() {
        return BtmActivityLifecycleCallbackV2.a;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IOnHybridContainerLoadSchemaCallback getHybridContainerLoadSchemaCallback() {
        return SchemaUtils.LJIIIZ;
    }

    public final C438700H2b<Activity> getInitInActivity() {
        return initInActivity;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public BtmLaunchApi getLaunchApi() {
        return BtmLaunchImpl.LIZIZ;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IMonitor getMonitor() {
        return BtmMonitor.LIZJ;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public BtmThreadExecutor getThreadExecutor() {
        return C2304101F0r.LJ;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IAppLog getAppLog() {
        return C2303321Ez1.LJFF.LIZ();
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Object getLastCreatedPage() {
        CopyOnWriteArrayList<C438700H2b<Object>> copyOnWriteArrayList = C20308514Rs.LIZ;
        return C20308514Rs.LIZJ;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public IALogWriter getALogWriter() {
        if (!BtmDefaultConfigProvider.INSTANCE.isLazyOpt()) {
            return null;
        }
        return C1F0E.LIZ;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public ILogWriter getLogWriter() {
        if (!BtmDefaultConfigProvider.INSTANCE.isLazyOpt()) {
            return null;
        }
        return C1F0H.LIZ;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public OnSettingUpdateCallback getSchemaSettingCallback() {
        SchemaSetting.LJI.getClass();
        return (OnSettingUpdateCallback) SchemaSetting.LJ.getValue();
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Activity getTopActivity() {
        return C2303321Ez1.LIZIZ().getTopActivity();
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void updateLazyDataSettings() {
        BtmSetting.LIZLLL.getClass();
        BtmSetting.LIZLLL();
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean delayEventHook() {
        EventParamConfigSetting eventParamConfigSetting = EventParamConfigSetting.LIZJ;
        eventParamConfigSetting.getClass();
        if (((C1414320mnb) EventParamConfigSetting.LIZIZ.getValue(eventParamConfigSetting, EventParamConfigSetting.LIZ[0])).LIZ != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean enableRouterMonitor() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJ().LJFF() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean fixBcmValueNotConvert() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIIZILJ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean fixSourceTokenError() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJJJ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public BtmPageLifecycle getPageLifecycle() {
        ALogger.INSTANCE.btmApi("NA_getPageLifecycle", false, AFLambdaS348S0000000_50.get$arr$(108));
        return BtmManualLifecycleCallbackV2.LIZ;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean judgeTopActivity() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJJJJL() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean removeBcmChainPageId() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean useV2Api() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJ().LIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean useV2ApiMall() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJ().LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String getLastPageBtm() {
        C2303881Ezv c2303881Ezv;
        BtmIdCreator.LJFF.getClass();
        String str = BtmPageRecorder.LIZ;
        Object objLIZ = C20308514Rs.LIZ();
        if (objLIZ == null) {
            objLIZ = C20308514Rs.LIZJ;
        }
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
        if (pageInfoLJII == null && ((c2303881Ezv = BtmPageLifecycleCallbackV2.LJII) == null || c2303881Ezv.LIZLLL || (pageInfoLJII = c2303881Ezv.LIZIZ) == null)) {
            return null;
        }
        return pageInfoLJII.getPageBtm();
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onLowMemory() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIILJJIL() != 1) {
            boolean zIsAppBackground = C2303321Ez1.LIZIZ().isAppBackground();
            ALogger.INSTANCE.btm("onLowMemory", true, new ALambdaS53S0010000_1(zIsAppBackground, 0));
            if (zIsAppBackground) {
                ProcessRecycleDiskCache.LIZJ();
            }
        }
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean removeSearchTokenC() {
        VirtualNodeManager.LIZJ.getClass();
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJJJJI().LIZJ() && btmSetting.LIZIZ().LIZJ().LJJJJI().LIZ()) {
            return true;
        }
        return false;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmServiceImpl.class), "saveCacheCallback", "getSaveCacheCallback()Lcom/bytedance/android/btm/impl/SaveCacheCallback;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        INSTANCE = new BtmServiceImpl();
        TAG_CLASS_PREFIX = "BtmServiceImpl_";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmServiceImpl_");
        sb.append("init");
        TAG_INIT = StringBuilderCache.release(sb);
        saveCacheCallback$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(110));
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Object getCurrentResumedPage() {
        C438700H2b<Object> c438700H2b;
        Object obj;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIILLIIL() != 1) {
            return null;
        }
        Object objLIZ = C20308514Rs.LIZ();
        if (objLIZ != null) {
            ALogger.INSTANCE.btm("getCurrentResumedPage", false, new ALambdaS856S0100000_25(objLIZ, 5));
            return C20308514Rs.LIZ();
        }
        C2303881Ezv c2303881Ezv = BtmPageLifecycleCallbackV2.LJII;
        if (c2303881Ezv != null && (c438700H2b = c2303881Ezv.LIZ) != null && (obj = c438700H2b.get()) != null) {
            String str = BtmPageRecorder.LIZ;
            if (BtmPageRecorder.LJII(obj) != null) {
                ALogger.INSTANCE.btm("getCurrentResumedPage", false, new ALambdaS856S0100000_25(obj, 6));
                return obj;
            }
        }
        ALogger.INSTANCE.btm("getCurrentResumedPage", false, AFLambdaS348S0000000_50.get$arr$(107));
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void init() {
        Activity activity;
        if (!BtmDefaultConfigProvider.INSTANCE.isLazyOpt()) {
            Logger.INSTANCE.setLogWriter(C1F0H.LIZ);
            ALogger aLogger = ALogger.INSTANCE;
            aLogger.setALogWriter(C1F0E.LIZ);
            C2303321Ez1.LJFF.LIZLLL();
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            btmSetting.getClass();
            BtmSetting.LIZIZ.setValue(btmSetting, BtmSetting.LIZ[0], BtmSetting.LIZJ());
            aLogger.btmInit(TAG_INIT, false, AFLambdaS348S0000000_50.get$arr$(109));
            SchemaSetting schemaSetting = SchemaSetting.LJI;
            schemaSetting.getClass();
            LazySet lazySet = SchemaSetting.LIZLLL;
            KProperty<?>[] kPropertyArr = SchemaSetting.LIZ;
            if (!((Boolean) lazySet.getValue(schemaSetting, kPropertyArr[0])).booleanValue()) {
                ISettingDepend schemaSettingDepend = BtmHostDependManager.INSTANCE.getSchemaSettingDepend();
                if (schemaSettingDepend != null) {
                    schemaSettingDepend.registerUpdateCallback((OnSettingUpdateCallback) SchemaSetting.LJ.getValue());
                }
                lazySet.setValue(schemaSetting, kPropertyArr[0], Boolean.TRUE);
            }
            boolean z = BtmPageLifecycleCallbackV2.LIZ;
            BtmPageLifecycleCallbackV2.LIZ().add(BtmLaunchImpl.LIZIZ);
            BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new Runnable() { // from class: X.1F01
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventParamConfigSetting eventParamConfigSetting = EventParamConfigSetting.LIZJ;
                    eventParamConfigSetting.getClass();
                    EventParamConfigSetting.LIZIZ.setValue(eventParamConfigSetting, EventParamConfigSetting.LIZ[0], EventParamConfigSetting.LIZ());
                }
            }, false, 2, null);
        }
        InterfaceC2214971Bfo interfaceC2214971BfoLIZIZ = C2303321Ez1.LIZIZ();
        BtmHostDependManager btmHostDependManager = BtmHostDependManager.INSTANCE;
        Application app2 = btmHostDependManager.getApp();
        if (app2 != null) {
            app2.registerActivityLifecycleCallbacks(interfaceC2214971BfoLIZIZ);
        }
        interfaceC2214971BfoLIZIZ.LJJIFFI(AppLifecycleCallback.LIZ);
        interfaceC2214971BfoLIZIZ.LJJIFFI(PageShowLog.LIZLLL);
        Application app3 = btmHostDependManager.getApp();
        if (app3 != null) {
            app3.registerActivityLifecycleCallbacks(BtmActivityLifecycleCallbackV2.a);
        }
        C438700H2b<Activity> c438700H2b = initInActivity;
        if (c438700H2b != null && (activity = c438700H2b.get()) != null) {
            C2303321Ez1.LIZIZ().onActivityCreated(activity, null);
            C2303321Ez1.LIZIZ().onActivityStarted(activity);
            C2303321Ez1.LIZIZ().onActivityResumed(activity);
            BtmActivityLifecycleCallbackV2 btmActivityLifecycleCallbackV2 = BtmActivityLifecycleCallbackV2.a;
            btmActivityLifecycleCallbackV2.onActivityCreated(activity, null);
            btmActivityLifecycleCallbackV2.onActivityStarted(activity);
            btmActivityLifecycleCallbackV2.onActivityResumed(activity);
        }
        if (btmHostDependManager.getDebug()) {
            C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: X.02P5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.btm.debugtool.base.DebugToolInitializer");
                        Constructor constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                        Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
                        constructor.setAccessible(true);
                        Object objNewInstance = constructor.newInstance(new Object[0]);
                        Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("init", new Class[0]);
                        Intrinsics.checkExpressionValueIsNotNull(method, "method");
                        method.setAccessible(true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, objNewInstance, new Object[0]);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.bt.im.BtmServiceImpl$init$5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }, true);
        }
    }

    public final void setInitInActivity(C438700H2b<Activity> c438700H2b) {
        initInActivity = c438700H2b;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean isHybridContainer(View view) {
        String str = HybridContainerFinder.LIZ;
        return HybridContainerFinder.LIZIZ(view);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void registerBtmPageCallback(IBtmPageCallback iBtmPageCallback) {
        BtmPageLifecycleCallbackV2.LIZ().add(iBtmPageCallback);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void setInitInActivity(Activity activity) {
        initInActivity = new C438700H2b<>(activity);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void setInitTag(String str) {
        ALogger.INSTANCE.setInitTag(str);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void setStartNode(StartNodeInfo startNodeInfo) {
        StartNodeManager.LJIIIZ(startNodeInfo);
        ShareManager.LIZ(startNodeInfo);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void unregisterBtmPageCallback(IBtmPageCallback iBtmPageCallback) {
        BtmPageLifecycleCallbackV2.LIZ().remove(iBtmPageCallback);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public EventModelV3 addBtmEventParam(EventModelV3 eventModelV3) {
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            EmptyServiceImpl.INSTANCE.addBtmEventParam(eventModelV3);
            return eventModelV3;
        }
        Lazy lazy = BtmEventParamFiller.LIZ;
        JSONObject params = eventModelV3.getParams();
        if (params != null && params.has("btm_id")) {
            Lazy lazy2 = BtmEventParamFiller.LIZ;
            BtmEventParamFiller.LIZ(eventModelV3.getEvent(), params);
        }
        return eventModelV3;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public BtmPageInfo getBtmPageInfo(PageFinder pageFinder) {
        String str = BtmPageFinder.LIZ;
        Object objLIZ = BtmPageFinder.LIZ(pageFinder);
        if (objLIZ == null) {
            objLIZ = C20308514Rs.LIZ();
        }
        String str2 = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
        if (pageInfoLJII != null) {
            String pageShowId = pageInfoLJII.getPageShowId();
            String pageBtm = pageInfoLJII.getPageBtm();
            if (pageBtm == null) {
                pageBtm = "";
            }
            return new BtmPageInfo(pageShowId, pageBtm, pageInfoLJII.getPageId(), pageInfoLJII.getInstanceId(), pageInfoLJII.getLastPageShowId(), false, 1, null, null);
        }
        return null;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void registerEventChecker(EventChecker eventChecker) {
        EventCheckerManager.y.getClass();
        if (!EventCheckerManager.w) {
            synchronized (EventCheckerManager.x) {
                if (!EventCheckerManager.w) {
                    ((ArrayBlockingQueue) EventCheckerManager.u.getValue()).add(eventChecker);
                }
            }
        }
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean removeSourceBtmTokenInQueue(String str) {
        String str2 = BufferQueue.LIZ;
        Iterator<BufferBtm> it = BufferQueue.LJII.iterator();
        Intrinsics.checkExpressionValueIsNotNull(it, "btmQueue.iterator()");
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getBtm(), str)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void checkEventParam(EventModelV1 eventModelV1) {
        EventCheckerManager.y.getClass();
        if (EventCheckerManager.w) {
            Event2CheckModel event2CheckModel = new Event2CheckModel(eventModelV1);
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayBlockingQueue) EventCheckerManager.u.getValue()).iterator();
                while (it.hasNext()) {
                    EventChecker eventChecker = (EventChecker) it.next();
                    if (eventChecker.shouldCheck(event2CheckModel)) {
                        arrayList.add(eventChecker);
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (!((LinkedBlockingDeque) EventCheckerManager.v.getValue()).offer(new C1F07(event2CheckModel, arrayList))) {
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1499, "EventCheckerManager, Queue is full", null, null, false, 28, null);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.im.ev.eve8", "sene", "java/lang/Exception", ProfileManager.VERSION);
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "EventCheckerManager#sendEvent", null, e, false, 20, null);
            }
        }
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public JSONObject createBtmChain(BtmItem btmItem) throws JSONException {
        int btmChainLength;
        ALogger.INSTANCE.btmApi("NA_createBtmChain", false, new ALambdaS860S0100000_29(btmItem, 29));
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return EmptyServiceImpl.INSTANCE.createBtmChain(btmItem);
        }
        JSONObject jSONObject = new JSONObject();
        String strLIZJ = BtmIdCreator.LJFF.LIZJ(btmItem);
        if (btmItem.getAddBtmChain()) {
            btmChainLength = btmItem.getBtmChainLength();
        } else {
            btmChainLength = 0;
        }
        Map mapLIZIZ = BtmEventParamFiller.LIZIZ(strLIZJ, btmChainLength, null);
        if (!mapLIZIZ.isEmpty()) {
            for (Map.Entry entry : ((LinkedHashMap) mapLIZIZ).entrySet()) {
                jSONObject.putOpt((String) entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String createBtmId(BtmItem btmItem) {
        ALogger.INSTANCE.btmApi("NA_createBtmId", false, new ALambdaS860S0100000_29(btmItem, 30));
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LJ() != 1) {
            return EmptyServiceImpl.INSTANCE.createBtmId(btmItem);
        }
        if (btmItem.getEnterPage() && btmSetting.LIZIZ().LIZJ().LJJIJ().LJI() != 0) {
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 2310, "use old api", null, null, false, new ALambdaS934S0100000_50(btmItem, 17), 28, null);
        }
        return BtmIdCreator.LJFF.LIZJ(btmItem);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean enableDeepLinkProcess(String str) {
        VirtualNodeManager.LIZJ.getClass();
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJJJJI().LIZJ()) {
            if (str != null) {
                List<String> listLIZLLL = btmSetting.LIZIZ().LIZJ().LJJJJI().LIZLLL();
                if (!(listLIZLLL instanceof Collection) || !listLIZLLL.isEmpty()) {
                    Iterator<String> it = listLIZLLL.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                            return true;
                        }
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String getPageId(PageFinder pageFinder) {
        String str;
        if (pageFinder != null && (str = pageFinder.btmPageId) != null) {
            return str;
        }
        String str2 = BtmPageFinder.LIZ;
        Object objLIZ = BtmPageFinder.LIZ(pageFinder);
        String pageId = null;
        if (objLIZ == null) {
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, BuildConfig.VERSION_CODE, null, null, null, false, new ALambdaS934S0100000_50(pageFinder, 18), 30, null);
            return null;
        }
        String str3 = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
        if (pageInfoLJII == null || (pageId = pageInfoLJII.getPageId()) == null) {
            String canonicalName = objLIZ.getClass().getCanonicalName();
            Lazy lazy = BtmMonitor.LIZ;
            BtmMonitor.LJ(BuildConfig.VERSION_CODE, pageInfoLJII, null, null, new ALambdaS174S1100000_50(pageFinder, canonicalName, 2), null, 188);
        }
        return pageId;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void onUnregisterPage(BtmPageInstance btmPageInstance) {
        if (btmPageInstance.getPageRef().get() == null) {
            ALogger.INSTANCE.btmLayer1("OnRegisterPageCallback_onUnregisterPage", false, AFLambdaS348S0000000_50.get$arr$(151));
        }
        String name = BtmPageInstance.class.getName();
        Object obj = btmPageInstance.getPageRef().get();
        if (obj != null) {
            ALogger.INSTANCE.btmLayer1("OnRegisterPageCallback_onUnregisterPage", false, new ALambdaS137S1000000_50(name, 30));
            if (obj instanceof View) {
                ((ArrayList) BtmPageRecorder.LJIILL).remove(new C438700H2b(obj));
            }
            BtmPageRecorder.LIZLLL.remove(new C438700H2b(obj));
        }
    }

    private final void handleDebugMessageCreateOrConsumption(BtmPageInstance btmPageInstance) {
        boolean z;
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            if (btmPageInstance.getBtm().length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("pageType", "CreateOrConsumption");
                    jSONObject.put("type", "consume");
                    String sourceBtmToken = btmPageInstance.getSourceBtmToken();
                    if (sourceBtmToken != null && sourceBtmToken.length() != 0) {
                        jSONObject.put("source_btm_token", btmPageInstance.getSourceBtmToken());
                    }
                    jSONObject.put("success", 0);
                    Object obj = btmPageInstance.getPageRef().get();
                    if (obj != null) {
                        jSONObject.put("page", obj.getClass().getCanonicalName());
                    }
                    jSONObject.put("page_btm", btmPageInstance.getBtm());
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "consume_6");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bt.im.BtmServiceImpl", "handleDebugMessageCreateOrConsumption", "java/lang/Throwable", ProfileManager.VERSION);
                }
                btmDebugTool.updateSchemaPathInfo(jSONObject);
                return;
            }
            String sourceBtmToken2 = btmPageInstance.getSourceBtmToken();
            if (sourceBtmToken2 == null || sourceBtmToken2.length() == 0) {
                BtmDebugTool btmDebugTool2 = BtmDebugTool.INSTANCE;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pageType", "CreateOrConsumption");
                    jSONObject2.put("type", "consume");
                    jSONObject2.put("success", 0);
                    Object obj2 = btmPageInstance.getPageRef().get();
                    if (obj2 != null) {
                        jSONObject2.put("page", obj2.getClass().getCanonicalName());
                    }
                    jSONObject2.put("page_btm", btmPageInstance.getBtm());
                    jSONObject2.put(MiPushCommandMessage.KEY_REASON, "consume_1");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.bt.im.BtmServiceImpl", "handleDebugMessageCreateOrConsumption", "java/lang/Throwable", ProfileManager.VERSION);
                }
                btmDebugTool2.updateSchemaPathInfo(jSONObject2);
            }
        }
    }

    private final void handleDebugMessageRegister(BtmPageInstance btmPageInstance) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageType", "Register");
                String sourceBtmToken = btmPageInstance.getSourceBtmToken();
                if (sourceBtmToken != null && sourceBtmToken.length() != 0) {
                    jSONObject.put("source_btm_token", btmPageInstance.getSourceBtmToken());
                }
                Object obj = btmPageInstance.getPageRef().get();
                if (obj != null) {
                    jSONObject.put("page", obj.getClass().getCanonicalName());
                }
                jSONObject.put("page_btm", btmPageInstance.getBtm());
                jSONObject.put("btm", btmPageInstance.getBtm());
                jSONObject.put(MiPushCommandMessage.KEY_REASON, "consume_6");
                jSONObject.put("isHybridContainer", "0");
                jSONObject.put("btmOriginPage", btmPageInstance.getPageRef().get());
                jSONObject.put("finalPageOriginBtm", btmPageInstance.getBtm());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.BtmServiceImpl", "handleDebugMessageRegister", "java/lang/Throwable", ProfileManager.VERSION);
            }
            btmDebugTool.updateSchemaPathInfo(jSONObject);
        }
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public EventModelV1 addBtmEventParam(EventModelV1 eventModelV1) {
        JSONObject ext_json;
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            EmptyServiceImpl.INSTANCE.addBtmEventParam(eventModelV1);
            return eventModelV1;
        }
        Lazy lazy = BtmEventParamFiller.LIZ;
        JSONObject ext_json2 = eventModelV1.getExt_json();
        if (ext_json2 != null) {
            if (((Boolean) DuplicatedEnterPageChecker.LIZIZ.getValue()).booleanValue() && (ext_json = eventModelV1.getExt_json()) != null) {
                if (ext_json.has("btm_id")) {
                    String strOptString = ext_json.optString("btm_id");
                    Intrinsics.checkExpressionValueIsNotNull(strOptString, "json.optString(BtmConst.BTM_ID)");
                    DuplicatedEnterPageChecker.LIZ(strOptString, eventModelV1.getEvent());
                    ext_json.remove("btm_enter_page");
                } else if (ext_json.has("btm_enter_page")) {
                    Object objRemove = ext_json.remove("btm_enter_page");
                    if (!(objRemove instanceof String)) {
                        objRemove = null;
                    }
                    String str = (String) objRemove;
                    if (str == null) {
                        str = "";
                    }
                    DuplicatedEnterPageChecker.LIZ(str, eventModelV1.getEvent());
                }
            }
            boolean zHas = ext_json2.has("btm_id");
            Lazy lazy2 = BtmEventParamFiller.LIZ;
            if (zHas) {
                BtmEventParamFiller.LIZ(eventModelV1.getEvent(), ext_json2);
            } else {
                if (ext_json2.has("btm") || ext_json2.has("btm_pre") || ext_json2.has("btm_ppre")) {
                    eventModelV1.getFrom_lancet();
                }
                BtmEventParamFiller.LJ(eventModelV1.getEvent(), ext_json2, false);
                return eventModelV1;
            }
        }
        return eventModelV1;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean processEventModel(EventModelV1 eventModelV1) {
        boolean zAreEqual;
        EventParamConfigSetting eventParamConfigSetting = EventParamConfigSetting.LIZJ;
        eventParamConfigSetting.getClass();
        LazySet lazySet = EventParamConfigSetting.LIZIZ;
        KProperty<?>[] kPropertyArr = EventParamConfigSetting.LIZ;
        C1414320mnb c1414320mnb = (C1414320mnb) lazySet.getValue(eventParamConfigSetting, kPropertyArr[0]);
        String event = eventModelV1.getEvent();
        JSONObject ext_json = eventModelV1.getExt_json();
        if (c1414320mnb.LIZ != 1 || event == null || ext_json == null || !c1414320mnb.LIZLLL.contains(event)) {
            return false;
        }
        Map<String, String> map = ((C1414320mnb) lazySet.getValue(eventParamConfigSetting, kPropertyArr[0])).LIZJ;
        if (map.isEmpty()) {
            return false;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), "btm")) {
                String strOptString = ext_json.optString(entry.getKey());
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "data.optString(it.key)");
                zAreEqual = StringsKt__StringsJVMKt.startsWith$default(strOptString, entry.getValue(), false, 2, null);
            } else {
                zAreEqual = Intrinsics.areEqual(ext_json.optString(entry.getKey()), entry.getValue());
            }
            if (zAreEqual) {
                Object objOpt = c1414320mnb.LIZIZ.opt(event);
                if (objOpt instanceof String) {
                    return Intrinsics.areEqual(objOpt, "NULL");
                }
                if (!(objOpt instanceof JSONObject)) {
                    return false;
                }
                C025S.LIZ(ext_json, (JSONObject) objOpt);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e7, code lost:
    
        if (((androidx.fragment.app.Fragment) r2).isResumed() != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.NativeStateWriter.LJ(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ec, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0107, code lost:
    
        if (r1.getCurrentState().compareTo(androidx.lifecycle.Lifecycle.State.RESUMED) >= 0) goto L38;
     */
    @Override // com.bytedance.android.btm.api.inner.IBtmService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRegisterPage(com.bytedance.android.btm.api.BtmPageInstance r18) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.BtmServiceImpl.onRegisterPage(com.bytedance.android.btm.api.BtmPageInstance):void");
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void updateBtmPage(Object obj, String str) {
        SchemaPathUtil.LIZJ(obj, str);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void getPageBtmWithSchemaAsync(String str, ISchemaCallback iSchemaCallback) {
        SchemaUtils.LJIIIZ.LIZIZ(str, "", iSchemaCallback);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Map<String, Object> createFullyReportParams(String str, PageFinder pageFinder) {
        return createReportParams(str, pageFinder, SetsKt__SetsKt.setOf((Object[]) new String[]{"launch_id", "step", "btm_pre_show_id"}));
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Object getReportParamsByIdAndKey(String str, String str2) {
        ALogger.INSTANCE.btmApi("getReportParamsByBtmIdAndKey", false, new ALambdaS36S2000000_4(str, str2, 0));
        Lazy lazy = BtmEventParamFiller.LIZ;
        return BtmEventParamFiller.LIZJ(str, str2);
    }

    private final void reportTokenCreateError(BtmModel btmModel, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = BtmPageRecorder.LIZ;
        String str2 = BtmPageFinder.LIZ;
        jSONObject.putOpt("page_info", BtmPageRecorder.LJII(BtmPageFinder.LIZ(btmModel.getPageFinder())));
        jSONObject.putOpt("is_from_jsb", Boolean.valueOf(z));
        C2303151Eyk c2303151Eyk = C2302851EyG.LIZ;
        C2302851EyG.LIZIZ(2313, btmModel.getBtm(), jSONObject);
        ALogger.INSTANCE.btmApi("reportTokenCreateError", false, new ALambdaS881S0100000_50(btmModel, 43));
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String createJumpSourceBtmToken(BtmModel btmModel, boolean z) throws JSONException {
        boolean z2;
        boolean z3;
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmApi("SourceBtmToken:createJumpSourceBtmToken", false, new ALambdaS881S0100000_50(btmModel, 42));
        if (btmModel.getBtm().length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJ() == 1) {
            reportTokenCreateError(btmModel, z);
            if (BtmHostDependManager.INSTANCE.getDebug()) {
                BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("pageType", "CreateOrConsumption");
                    jSONObject.put("type", "create");
                    jSONObject.put("success", 0);
                    jSONObject.put("btm", btmModel.getBtm());
                    jSONObject.put("page_btm", btmModel.getBtm());
                    BcmParams bcm = btmModel.getBcm();
                    if (bcm != null) {
                        jSONObject.put("bcm", bcm.toMap());
                    }
                    jSONObject.put("page_finder", C1F00.LIZ(btmModel.getPageFinder()));
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "create_2");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bt.im.BtmServiceImpl", "cjusobtmtok", "java/lang/Throwable", ProfileManager.VERSION);
                }
                btmDebugTool.updateSchemaPathInfo(jSONObject);
            }
            BtmMonitor btmMonitor = BtmMonitor.LIZJ;
            String str = BtmPageFinder.LIZ;
            Object objLIZ = BtmPageFinder.LIZ(btmModel.getPageFinder());
            if (objLIZ == null) {
                objLIZ = C20308514Rs.LIZ();
            }
            String btm = btmModel.getBtm();
            String str2 = BtmPageRecorder.LIZ;
            btmMonitor.LIZIZ(btm, true, "createBtmIdFromSourceBtmToken", objLIZ, BtmPageRecorder.LJII(objLIZ), Boolean.valueOf(z));
            return null;
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btmModel.getBtm(), null);
        btmItemBuilder.withPageFinder(btmModel.getPageFinder());
        btmItemBuilder.setUseTopPageWhenNotFindPage(btmModel.getUseTopPageWhenNotFindPage());
        btmItemBuilder.setEnterPage(true);
        BtmItem btmItemBuild = btmItemBuilder.build();
        BtmIdCreator btmIdCreator = BtmIdCreator.LJFF;
        String strLIZLLL = btmIdCreator.LIZLLL(btmItemBuild, "createBtmIdFromSourceBtmToken", true, btmModel.getBcm(), z);
        InterfaceC2303751Ezi interfaceC2303751Ezi = (InterfaceC2303751Ezi) BtmIdCreator.LJ.getValue(btmIdCreator, BtmIdCreator.LIZ[1]);
        if (interfaceC2303751Ezi != null) {
            interfaceC2303751Ezi.LIZJ(btmItemBuild, strLIZLLL);
        }
        if (strLIZLLL.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            reportTokenCreateError(btmModel, z);
            if (BtmHostDependManager.INSTANCE.getDebug()) {
                BtmDebugTool btmDebugTool2 = BtmDebugTool.INSTANCE;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pageType", "CreateOrConsumption");
                    jSONObject2.put("type", "create");
                    boolean z4 = false;
                    jSONObject2.put("success", 0);
                    jSONObject2.put("btm", btmModel.getBtm());
                    if (strLIZLLL.length() == 0) {
                        z4 = true;
                    }
                    if (!z4) {
                        jSONObject2.put("source_btm_token", strLIZLLL);
                    }
                    BcmParams bcm2 = btmModel.getBcm();
                    if (bcm2 != null) {
                        jSONObject2.put("bcm", bcm2.toMap());
                    }
                    jSONObject2.put("page_finder", C1F00.LIZ(btmItemBuild.getPageFinder()));
                    jSONObject2.put(MiPushCommandMessage.KEY_REASON, "create_3");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.bt.im.BtmServiceImpl", "cjusobtmtok", "java/lang/Throwable", ProfileManager.VERSION);
                }
                btmDebugTool2.updateSchemaPathInfo(jSONObject2);
            }
            return null;
        }
        aLogger.btmApi("SourceBtmToken:createJumpSourceBtmToken", false, new ALambdaS105S1000000_7(strLIZLLL, 1));
        return strLIZLLL;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Map<String, Object> generateBtmEventParams(String str, int i, String str2) {
        Lazy lazy = BtmEventParamFiller.LIZ;
        return BtmEventParamFiller.LIZIZ(str, i, str2);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public String createExternalEvokeBtmToken(String str, String str2, BcmParams bcmParams) {
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return null;
        }
        return VirtualNodeManager.LIZJ.LIZ(str, str2, bcmParams);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void monitorRegisterPageBtmEmpty(final boolean z, final String str, final String str2) {
        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 2009, null, null, null, false, new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.btm.impl.BtmServiceImpl.monitorRegisterPageBtmEmpty.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                String str3;
                JSONObject jSONObject2 = jSONObject;
                if (z) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                jSONObject2.put("is_hybrid", str3);
                String str4 = str;
                if (str4 != null) {
                    jSONObject2.put("page_name", str4);
                }
                String str5 = str2;
                if (str5 != null) {
                    jSONObject2.put("url", str5);
                }
                return Unit.INSTANCE;
            }
        }, 30, null);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Object getReportParamsByKey(final String str, final String str2, final PageFinder pageFinder) {
        ALogger.INSTANCE.btmApi("getReportParamsByKey", false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.BtmServiceImpl.getReportParamsByKey.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("btm=");
                sb.append(str);
                sb.append(", key=");
                sb.append(str2);
                sb.append(", pageFinder=");
                sb.append(pageFinder);
                return StringBuilderCache.release(sb);
            }
        });
        BtmIdCreator btmIdCreator = BtmIdCreator.LJFF;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, null);
        btmItemBuilder.withPageFinder(pageFinder);
        btmItemBuilder.setEnterPage(false);
        String strLIZJ = btmIdCreator.LIZJ(btmItemBuilder.build());
        Lazy lazy = BtmEventParamFiller.LIZ;
        return BtmEventParamFiller.LIZJ(strLIZJ, str2);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean registerBtmPage(View view, String str, String str2) {
        ALogger.INSTANCE.btmApi("NA_registerBtmPage", false, new ALambdaS45S2000000_29(view.getClass().getName(), str, 0));
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return EmptyServiceImpl.INSTANCE.registerBtmPage(view, str, str2);
        }
        return RegisterBtmPageHelper.LIZIZ(view, str, str2);
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public Map<String, Object> createReportParams(String str, PageFinder pageFinder, Set<String> set) {
        boolean z;
        ALogger.INSTANCE.btmApi("createReportParams", false, new ALambdaS157S1200000_29(str, pageFinder, set, 0));
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, null);
        btmItemBuilder.withPageFinder(pageFinder);
        btmItemBuilder.setEnterPage(false);
        BtmItem btmItemBuild = btmItemBuilder.build();
        BtmIdCreator btmIdCreator = BtmIdCreator.LJFF;
        btmIdCreator.getClass();
        Pair pairLJ = BtmIdCreator.LJ(btmItemBuild, "createReportParams");
        InterfaceC2303751Ezi interfaceC2303751Ezi = (InterfaceC2303751Ezi) BtmIdCreator.LJ.getValue(btmIdCreator, BtmIdCreator.LIZ[1]);
        if (interfaceC2303751Ezi != null) {
            interfaceC2303751Ezi.LIZJ(btmItemBuild, (String) pairLJ.getFirst());
        }
        String str2 = (String) pairLJ.getFirst();
        Map<String, Object> mapLIZIZ = BtmEventParamFiller.LIZIZ(str2, 0, null);
        if (((Boolean) pairLJ.getSecond()).booleanValue()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("show_id_generate_by_empty_host", 1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.BtmIdCreator", "crp", "java/lang/Throwable", ProfileManager.VERSION);
            }
            mapLIZIZ.put("btm_debug_params", jSONObject);
        }
        if (set != null) {
            for (String str3 : set) {
                if (str3.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && ((LinkedHashMap) mapLIZIZ).get(str3) == null) {
                    Lazy lazy = BtmEventParamFiller.LIZ;
                    Object objLIZJ = BtmEventParamFiller.LIZJ(str2, str3);
                    if (objLIZJ != null) {
                        mapLIZIZ.put(str3, objLIZJ);
                    }
                }
            }
        }
        return mapLIZIZ;
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public void registerPageBtmWithSchemaAsync(String str, Object obj, String str2, String str3) {
        SchemaUtils schemaUtils = SchemaUtils.LJIIIZ;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIJI()) {
            schemaUtils.LIZIZ(str, str2, new SchemaUtils$registerPageBtmWithSchemaAsync$1(obj, str, str3, str2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0251  */
    @Override // com.bytedance.android.btm.api.inner.IBtmService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean registerFEBtmPage(android.view.View r31, java.lang.String r32, java.lang.String r33, java.lang.Boolean r34) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.BtmServiceImpl.registerFEBtmPage(android.view.View, java.lang.String, java.lang.String, java.lang.Boolean):boolean");
    }

    @Override // com.bytedance.android.btm.api.inner.IBtmService
    public boolean onEventHook(Context context, String str, String str2, String str3, Long l, Long l2, Boolean bool, JSONObject jSONObject, boolean z) {
        long jLongValue;
        boolean zBooleanValue = false;
        if (!delayEventHook()) {
            return false;
        }
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        return processEventModel(new EventModelV1(context, str, str2, str3, jLongValue, jLongValue2, zBooleanValue, jSONObject, z));
    }
}
