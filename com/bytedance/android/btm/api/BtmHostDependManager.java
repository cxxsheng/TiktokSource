package com.bytedance.android.btm.api;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.bytedance.android.btm.api.depend.IALogDepend;
import com.bytedance.android.btm.api.depend.IAppLaunchDepend;
import com.bytedance.android.btm.api.depend.IAppLogDepend;
import com.bytedance.android.btm.api.depend.IExecutorDepend;
import com.bytedance.android.btm.api.depend.ILogDepend;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IBtmService;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmSDKBuilder;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class BtmHostDependManager {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final BtmHostDependManager INSTANCE;
    public static final LazySet aLogDepend$delegate;
    public static final LazySet app$delegate;
    public static final LazySet appId$delegate;
    public static final LazySet appIds$delegate;
    public static final LazySet appLaunchDepend$delegate;
    public static final LazySet appLogDepend$delegate;
    public static final LazySet clientDataTrackerConfig$delegate;
    public static final LazySet coldStartBPage$delegate;
    public static final LazySet debug$delegate;
    public static final LazySet defaultA$delegate;
    public static final LazySet deviceId$delegate;
    public static final LazySet enableBtmPageAnnotation$delegate;
    public static final LazySet enableDebugCrash$delegate;
    public static final LazySet executorDepend$delegate;
    public static final LazySet hasLancet$delegate;
    public static final Lazy hybridContainerSet$delegate;
    public static final LazySet localTestSettingDepend$delegate;
    public static final LazySet logDepend$delegate;
    public static final LazySet monitorDepend$delegate;
    public static final CopyOnWriteArraySet<BtmPageClass> pageClassSet;
    public static final CopyOnWriteArraySet<BtmPageInstance> pageInstanceSet;
    public static final LazySet schemaSettingDepend$delegate;
    public static final LazySet settingDepend$delegate;
    public static final LazySet shareNodeCD$delegate;
    public static final Lazy unknownWhiteSet$delegate;
    public static final LazySet updateVersionCode$delegate;
    public static final LazySet uploadALog$delegate;
    public static final LazySet versionName$delegate;

    public final IALogDepend getALogDepend() {
        return (IALogDepend) aLogDepend$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final Application getApp() {
        return (Application) app$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final int getAppId() {
        return ((Number) appId$delegate.getValue(this, $$delegatedProperties[19])).intValue();
    }

    public final String[] getAppIds() {
        return (String[]) appIds$delegate.getValue(this, $$delegatedProperties[12]);
    }

    public final IAppLaunchDepend getAppLaunchDepend() {
        return (IAppLaunchDepend) appLaunchDepend$delegate.getValue(this, $$delegatedProperties[11]);
    }

    public final IAppLogDepend getAppLogDepend() {
        return (IAppLogDepend) appLogDepend$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final ISettingDepend getClientDataTrackerConfig() {
        return (ISettingDepend) clientDataTrackerConfig$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final String getColdStartBPage() {
        return (String) coldStartBPage$delegate.getValue(this, $$delegatedProperties[23]);
    }

    public final boolean getDebug() {
        return ((Boolean) debug$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final String getDefaultA() {
        return (String) defaultA$delegate.getValue(this, $$delegatedProperties[13]);
    }

    public final String getDeviceId() {
        return (String) deviceId$delegate.getValue(this, $$delegatedProperties[17]);
    }

    public final boolean getEnableBtmPageAnnotation() {
        return ((Boolean) enableBtmPageAnnotation$delegate.getValue(this, $$delegatedProperties[16])).booleanValue();
    }

    public final boolean getEnableDebugCrash() {
        return ((Boolean) enableDebugCrash$delegate.getValue(this, $$delegatedProperties[15])).booleanValue();
    }

    public final IExecutorDepend getExecutorDepend() {
        return (IExecutorDepend) executorDepend$delegate.getValue(this, $$delegatedProperties[10]);
    }

    public final boolean getHasLancet() {
        return ((Boolean) hasLancet$delegate.getValue(this, $$delegatedProperties[14])).booleanValue();
    }

    public final CopyOnWriteArraySet<HybridContainerClass> getHybridContainerSet() {
        return (CopyOnWriteArraySet) hybridContainerSet$delegate.getValue();
    }

    public final ISettingDepend getLocalTestSettingDepend() {
        return (ISettingDepend) localTestSettingDepend$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final ILogDepend getLogDepend() {
        return (ILogDepend) logDepend$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final IMonitorDepend getMonitorDepend() {
        return (IMonitorDepend) monitorDepend$delegate.getValue(this, $$delegatedProperties[9]);
    }

    public final ISettingDepend getSchemaSettingDepend() {
        return (ISettingDepend) schemaSettingDepend$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final ISettingDepend getSettingDepend() {
        return (ISettingDepend) settingDepend$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final Map<String, String> getShareNodeCD() {
        return (Map) shareNodeCD$delegate.getValue(this, $$delegatedProperties[22]);
    }

    public final CopyOnWriteArraySet<String> getUnknownWhiteSet() {
        return (CopyOnWriteArraySet) unknownWhiteSet$delegate.getValue();
    }

    public final String getUpdateVersionCode() {
        return (String) updateVersionCode$delegate.getValue(this, $$delegatedProperties[20]);
    }

    public final Function3<Long, Long, String, Object> getUploadALog() {
        return (Function3) uploadALog$delegate.getValue(this, $$delegatedProperties[21]);
    }

    public final String getVersionName() {
        return (String) versionName$delegate.getValue(this, $$delegatedProperties[18]);
    }

    public final void setALogDepend(IALogDepend iALogDepend) {
        aLogDepend$delegate.setValue(this, $$delegatedProperties[8], iALogDepend);
    }

    public final void setApp(Application application) {
        app$delegate.setValue(this, $$delegatedProperties[0], application);
    }

    public final void setAppId(int i) {
        appId$delegate.setValue(this, $$delegatedProperties[19], Integer.valueOf(i));
    }

    public final void setAppIds(String[] strArr) {
        appIds$delegate.setValue(this, $$delegatedProperties[12], strArr);
    }

    public final void setAppLaunchDepend(IAppLaunchDepend iAppLaunchDepend) {
        appLaunchDepend$delegate.setValue(this, $$delegatedProperties[11], iAppLaunchDepend);
    }

    public final void setAppLogDepend(IAppLogDepend iAppLogDepend) {
        appLogDepend$delegate.setValue(this, $$delegatedProperties[2], iAppLogDepend);
    }

    public final void setClientDataTrackerConfig(ISettingDepend iSettingDepend) {
        clientDataTrackerConfig$delegate.setValue(this, $$delegatedProperties[7], iSettingDepend);
    }

    public final void setColdStartBPage(String str) {
        coldStartBPage$delegate.setValue(this, $$delegatedProperties[23], str);
    }

    public final void setDebug(boolean z) {
        debug$delegate.setValue(this, $$delegatedProperties[1], Boolean.valueOf(z));
    }

    public final void setDefaultA(String str) {
        defaultA$delegate.setValue(this, $$delegatedProperties[13], str);
    }

    public final void setDeviceId(String str) {
        deviceId$delegate.setValue(this, $$delegatedProperties[17], str);
    }

    public final void setEnableBtmPageAnnotation(boolean z) {
        enableBtmPageAnnotation$delegate.setValue(this, $$delegatedProperties[16], Boolean.valueOf(z));
    }

    public final void setEnableDebugCrash(boolean z) {
        enableDebugCrash$delegate.setValue(this, $$delegatedProperties[15], Boolean.valueOf(z));
    }

    public final void setExecutorDepend(IExecutorDepend iExecutorDepend) {
        executorDepend$delegate.setValue(this, $$delegatedProperties[10], iExecutorDepend);
    }

    public final void setHasLancet(boolean z) {
        hasLancet$delegate.setValue(this, $$delegatedProperties[14], Boolean.valueOf(z));
    }

    public final void setLocalTestSettingDepend(ISettingDepend iSettingDepend) {
        localTestSettingDepend$delegate.setValue(this, $$delegatedProperties[5], iSettingDepend);
    }

    public final void setLogDepend(ILogDepend iLogDepend) {
        logDepend$delegate.setValue(this, $$delegatedProperties[6], iLogDepend);
    }

    public final void setMonitorDepend(IMonitorDepend iMonitorDepend) {
        monitorDepend$delegate.setValue(this, $$delegatedProperties[9], iMonitorDepend);
    }

    public final void setSchemaSettingDepend(ISettingDepend iSettingDepend) {
        schemaSettingDepend$delegate.setValue(this, $$delegatedProperties[4], iSettingDepend);
    }

    public final void setSettingDepend(ISettingDepend iSettingDepend) {
        settingDepend$delegate.setValue(this, $$delegatedProperties[3], iSettingDepend);
    }

    public final void setShareNodeCD(Map<String, String> map) {
        shareNodeCD$delegate.setValue(this, $$delegatedProperties[22], map);
    }

    public final void setUpdateVersionCode(String str) {
        updateVersionCode$delegate.setValue(this, $$delegatedProperties[20], str);
    }

    public final void setUploadALog(Function3<? super Long, ? super Long, ? super String, ? extends Object> function3) {
        uploadALog$delegate.setValue(this, $$delegatedProperties[21], function3);
    }

    public final void setVersionName(String str) {
        versionName$delegate.setValue(this, $$delegatedProperties[18], str);
    }

    public final CopyOnWriteArraySet<BtmPageClass> getPageClassSet() {
        return pageClassSet;
    }

    public final CopyOnWriteArraySet<BtmPageInstance> getPageInstanceSet() {
        return pageInstanceSet;
    }

    public final void initDependByLazy$btm_api_cnRelease() {
        initRegisterCallback();
    }

    private final void initRegisterCallback() {
        Application app2 = getApp();
        if (app2 != null) {
            app2.registerComponentCallbacks(new ComponentCallbacks2() { // from class: com.bytedance.android.btm.api.BtmHostDependManager.initRegisterCallback.1
                @Override // android.content.ComponentCallbacks
                public void onConfigurationChanged(Configuration configuration) {
                }

                @Override // android.content.ComponentCallbacks
                public void onLowMemory() {
                    BtmSDK.INSTANCE.getService().onLowMemory();
                }

                @Override // android.content.ComponentCallbacks2
                public void onTrimMemory(int i) {
                    if (i == 80) {
                        BtmSDK.INSTANCE.getService().onLowMemory();
                    }
                }
            });
        }
    }

    public final Context getContext() {
        Application app2 = getApp();
        if (app2 != null) {
            return app2.getApplicationContext();
        }
        return null;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "app", "getApp()Landroid/app/Application;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "debug", "getDebug()Z");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "appLogDepend", "getAppLogDepend()Lcom/bytedance/android/btm/api/depend/IAppLogDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "settingDepend", "getSettingDepend()Lcom/bytedance/android/btm/api/depend/ISettingDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "schemaSettingDepend", "getSchemaSettingDepend()Lcom/bytedance/android/btm/api/depend/ISettingDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "localTestSettingDepend", "getLocalTestSettingDepend()Lcom/bytedance/android/btm/api/depend/ISettingDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "logDepend", "getLogDepend()Lcom/bytedance/android/btm/api/depend/ILogDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "clientDataTrackerConfig", "getClientDataTrackerConfig()Lcom/bytedance/android/btm/api/depend/ISettingDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "aLogDepend", "getALogDepend()Lcom/bytedance/android/btm/api/depend/IALogDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "monitorDepend", "getMonitorDepend()Lcom/bytedance/android/btm/api/depend/IMonitorDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "executorDepend", "getExecutorDepend()Lcom/bytedance/android/btm/api/depend/IExecutorDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "appLaunchDepend", "getAppLaunchDepend()Lcom/bytedance/android/btm/api/depend/IAppLaunchDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "appIds", "getAppIds()[Ljava/lang/String;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "defaultA", "getDefaultA()Ljava/lang/String;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "hasLancet", "getHasLancet()Z");
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "enableDebugCrash", "getEnableDebugCrash()Z");
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "enableBtmPageAnnotation", "getEnableBtmPageAnnotation()Z");
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "deviceId", "getDeviceId()Ljava/lang/String;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), AwarenessInBean.VERSION_NAME, "getVersionName()Ljava/lang/String;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "appId", "getAppId()I");
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "updateVersionCode", "getUpdateVersionCode()Ljava/lang/String;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "uploadALog", "getUploadALog()Lkotlin/jvm/functions/Function3;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        MutablePropertyReference1Impl mutablePropertyReference1Impl23 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "shareNodeCD", "getShareNodeCD()Ljava/util/Map;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl23);
        MutablePropertyReference1Impl mutablePropertyReference1Impl24 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmHostDependManager.class), "coldStartBPage", "getColdStartBPage()Ljava/lang/String;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl24);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, mutablePropertyReference1Impl23, mutablePropertyReference1Impl24};
        INSTANCE = new BtmHostDependManager();
        app$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(66));
        debug$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(75));
        appLogDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(72));
        settingDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(89));
        schemaSettingDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(88));
        localTestSettingDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(85));
        logDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(86));
        clientDataTrackerConfig$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(73));
        aLogDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(64));
        monitorDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(87));
        executorDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(81));
        appLaunchDepend$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(70));
        appIds$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(69));
        defaultA$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(77));
        hasLancet$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(82));
        enableDebugCrash$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(80));
        enableBtmPageAnnotation$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(79));
        deviceId$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(78));
        versionName$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(94));
        appId$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(67));
        updateVersionCode$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(92));
        pageClassSet = new CopyOnWriteArraySet<>();
        pageInstanceSet = new CopyOnWriteArraySet<>();
        hybridContainerSet$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(83));
        unknownWhiteSet$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(91));
        uploadALog$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(93));
        shareNodeCD$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(90));
        coldStartBPage$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(74));
    }

    public final <T> void registerBtmPageOnCreate(BtmPageInstanceV2<T> btmPageInstanceV2) {
        registerPageInstance(btmPageInstanceV2.trans2BtmPageInstance());
    }

    public final void addUnknownWhiteClass(String... strArr) {
        for (String str : strArr) {
            if (str != null && str.length() != 0) {
                getUnknownWhiteSet().add(str);
            }
        }
    }

    public final void registerHybridContainer(HybridContainerClass hybridContainerClass) {
        getHybridContainerSet().add(hybridContainerClass);
        BtmSDK.INSTANCE.getService().onRegisterHybridContainer(hybridContainerClass);
    }

    public final void unregisterPageInstance(Object obj) {
        String name = obj.getClass().getName();
        Iterator<BtmPageInstance> it = pageInstanceSet.iterator();
        while (it.hasNext()) {
            BtmPageInstance next = it.next();
            if (Intrinsics.areEqual(next.getPageRef().get(), obj)) {
                pageInstanceSet.remove(next);
                BtmSDK.INSTANCE.getService().onUnregisterPage(next);
                ALogger.INSTANCE.btmApi("NA_unregisterPageInstance", false, new ALambdaS203S1100000_27(obj, name, 0));
                return;
            }
        }
        ALogger.INSTANCE.btmApi("NA_unregisterPageInstance", false, new ALambdaS132S1000000_39(name, 2));
    }

    public final void initDepend$btm_api_cnRelease(BtmSDKBuilder btmSDKBuilder) {
        setApp(btmSDKBuilder.getApp());
        setDebug(btmSDKBuilder.getDebug());
        setAppLogDepend(btmSDKBuilder.getAppLogDepend());
        setSettingDepend(btmSDKBuilder.getSettingDepend());
        setSchemaSettingDepend(btmSDKBuilder.getSchemaSettingDepend());
        setLocalTestSettingDepend(btmSDKBuilder.getLocalTestSettingDepend());
        setLogDepend(btmSDKBuilder.getLogDepend());
        setClientDataTrackerConfig(btmSDKBuilder.getClientDataTrackerConfig());
        setALogDepend(btmSDKBuilder.getALogDepend());
        setMonitorDepend(btmSDKBuilder.getMonitorDepend());
        setExecutorDepend(btmSDKBuilder.getExecutorDepend());
        setAppLaunchDepend(btmSDKBuilder.getAppLaunchDepend());
        setAppIds(btmSDKBuilder.getAppIds());
        setDefaultA(btmSDKBuilder.getDefaultA());
        setHasLancet(btmSDKBuilder.getHasLancet());
        setEnableDebugCrash(btmSDKBuilder.getEnableDebugCrash());
        setEnableBtmPageAnnotation(btmSDKBuilder.getEnableBtmPageAnnotation());
        setDeviceId(btmSDKBuilder.getDeviceId());
        setVersionName(btmSDKBuilder.getVersionName());
        setUploadALog(btmSDKBuilder.getUploadALog());
        setAppId(btmSDKBuilder.getAppId());
        setUpdateVersionCode(btmSDKBuilder.getUpdateVersionCode());
        setShareNodeCD(btmSDKBuilder.getShareNodeCD());
        setColdStartBPage(btmSDKBuilder.getColdStartBPage());
        IMonitor monitor = BtmSDK.INSTANCE.getService().getMonitor();
        boolean z = false;
        if (getApp() != null && getAppLogDepend() != null && getAppIds().length != 0 && getDefaultA().length() > 0) {
            z = true;
        }
        monitor.check(z, AFLambdaS348S0000000_50.get$arr$(84));
        initRegisterCallback();
    }

    public final void registerPageClass(BtmPageClass btmPageClass) {
        Class<?> clazz;
        if (btmPageClass.getBtm().length() == 0) {
            IBtmService service = BtmSDK.INSTANCE.getService();
            String clazzName = btmPageClass.getClazzName();
            if (clazzName.length() == 0 && ((clazz = btmPageClass.getClazz()) == null || (clazzName = clazz.getCanonicalName()) == null)) {
                clazzName = "null";
            }
            service.monitorRegisterPageBtmEmpty(false, clazzName, null);
            return;
        }
        pageClassSet.add(btmPageClass);
        ALogger.INSTANCE.btmApi("registerPageClass", false, new ALambdaS881S0100000_50(btmPageClass, 39));
        BtmSDK.INSTANCE.getService().onRegisterPage(btmPageClass);
    }

    public final void registerPageInstance(BtmPageInstance btmPageInstance) {
        String canonicalName;
        if (btmPageInstance.getBtm().length() == 0) {
            IBtmService service = BtmSDK.INSTANCE.getService();
            Object obj = btmPageInstance.getPageRef().get();
            if (obj == null || (canonicalName = obj.getClass().getCanonicalName()) == null) {
                canonicalName = "null";
            }
            service.monitorRegisterPageBtmEmpty(false, canonicalName, null);
            return;
        }
        pageInstanceSet.add(btmPageInstance);
        ALogger.INSTANCE.btmApi("NA_registerPageInstance", false, new ALambdaS881S0100000_50(btmPageInstance, 40));
        BtmSDK.INSTANCE.getService().onRegisterPage(btmPageInstance);
    }

    public final void registerPageInstance(Object obj, String str, String str2) {
        registerPageInstance(new BtmPageInstance(new WeakReference(obj), str, true, false, false, str2));
    }

    public final void registerPageInstance(final Object obj, final String str, final boolean z) {
        if (str.length() == 0) {
            IBtmService service = BtmSDK.INSTANCE.getService();
            String canonicalName = obj.getClass().getCanonicalName();
            if (canonicalName == null) {
                canonicalName = "null";
            }
            service.monitorRegisterPageBtmEmpty(false, canonicalName, null);
            return;
        }
        BtmPageInstance btmPageInstance = new BtmPageInstance(new WeakReference(obj), str, z, false, false, null);
        ALogger.INSTANCE.btmApi("NA_registerPageInstance", false, new Function0<String>() { // from class: com.bytedance.android.btm.api.BtmHostDependManager.registerPageInstance.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("page: ");
                sb.append(obj.getClass().getName());
                sb.append('\n');
                sb.append("btm: ");
                sb.append(str);
                sb.append('\n');
                sb.append("auto: ");
                sb.append(z);
                return StringBuilderCache.release(sb);
            }
        });
        pageInstanceSet.add(btmPageInstance);
        BtmSDK.INSTANCE.getService().onRegisterPage(btmPageInstance);
    }

    public final void registerPageClass(String str, String str2, boolean z, boolean z2) {
        if (str2.length() == 0) {
            BtmSDK.INSTANCE.getService().monitorRegisterPageBtmEmpty(false, str, null);
            return;
        }
        BtmPageClass btmPageClass = new BtmPageClass(null, str, str2, z, z2, false);
        pageClassSet.add(btmPageClass);
        BtmSDK.INSTANCE.getService().onRegisterPage(btmPageClass);
    }

    public final void registerPageClass(Class<?> cls, String str, boolean z, boolean z2) {
        if (str.length() == 0) {
            IBtmService service = BtmSDK.INSTANCE.getService();
            String canonicalName = cls.getCanonicalName();
            if (canonicalName == null) {
                canonicalName = "null";
            }
            service.monitorRegisterPageBtmEmpty(false, canonicalName, null);
            return;
        }
        BtmPageClass btmPageClass = new BtmPageClass(cls, "", str, z, z2, false);
        pageClassSet.add(btmPageClass);
        BtmSDK.INSTANCE.getService().onRegisterPage(btmPageClass);
    }
}
