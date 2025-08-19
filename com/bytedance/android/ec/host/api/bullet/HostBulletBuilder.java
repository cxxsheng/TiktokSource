package com.bytedance.android.ec.host.api.bullet;

import android.app.Application;
import android.view.View;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HostBulletBuilder {
    public static Application application;
    public static Function1<? super ContextProviderFactory, ? extends List<? extends IBridgeMethod>> bridgesProvider;
    public static Boolean debuggable;
    public static Object defaultPackageBundle;
    public static View loadingView;
    public static Function1<? super ContextProviderFactory, ? extends List<? extends Object>> lynxBehaviorProvider;
    public static Object rifleResourceLoadDepend;
    public static GlobalSchemaConfig schemaConfig;
    public static Boolean showDebugTagView;
    public static final HostBulletBuilder INSTANCE = new HostBulletBuilder();
    public static final List<Object> globalSettingsBundles = new ArrayList();
    public static final Map<String, Object> packageBundleMap = new LinkedHashMap();
    public static int geckoUnzipType = 1;

    public final Application getApplication() {
        return application;
    }

    public final Function1<ContextProviderFactory, List<IBridgeMethod>> getBridgesProvider() {
        return bridgesProvider;
    }

    public final Boolean getDebuggable() {
        return debuggable;
    }

    public final Object getDefaultPackageBundle() {
        return defaultPackageBundle;
    }

    public final int getGeckoUnzipType() {
        return geckoUnzipType;
    }

    public final List<Object> getGlobalSettingsBundles() {
        return globalSettingsBundles;
    }

    public final View getLoadingView() {
        return loadingView;
    }

    public final Function1<ContextProviderFactory, List<Object>> getLynxBehaviorProvider() {
        return lynxBehaviorProvider;
    }

    public final Map<String, Object> getPackageBundleMap() {
        return packageBundleMap;
    }

    public final Object getRifleResourceLoadDepend() {
        return rifleResourceLoadDepend;
    }

    public final GlobalSchemaConfig getSchemaConfig() {
        return schemaConfig;
    }

    public final Boolean getShowDebugTagView() {
        return showDebugTagView;
    }

    public final void setApplication(Application application2) {
        application = application2;
    }

    public final void setBridgesProvider(Function1<? super ContextProviderFactory, ? extends List<? extends IBridgeMethod>> function1) {
        bridgesProvider = function1;
    }

    public final void setDebuggable(Boolean bool) {
        debuggable = bool;
    }

    public final void setDefaultPackageBundle(Object obj) {
        defaultPackageBundle = obj;
    }

    public final void setGeckoUnzipType(int i) {
        geckoUnzipType = i;
    }

    public final void setLoadingView(View view) {
        loadingView = view;
    }

    public final void setLynxBehaviorProvider(Function1<? super ContextProviderFactory, ? extends List<? extends Object>> function1) {
        lynxBehaviorProvider = function1;
    }

    public final void setRifleResourceLoadDepend(Object obj) {
        rifleResourceLoadDepend = obj;
    }

    public final void setSchemaConfig(GlobalSchemaConfig globalSchemaConfig) {
        schemaConfig = globalSchemaConfig;
    }

    public final void setShowDebugTagView(Boolean bool) {
        showDebugTagView = bool;
    }

    public final void registerDefaultPackageBundle(Object packageBundle) {
        Intrinsics.checkNotNullParameter(packageBundle, "packageBundle");
        defaultPackageBundle = packageBundle;
    }

    public final void registerGlobalSettingsBundle(Object globalSettingsBundle) {
        Intrinsics.checkNotNullParameter(globalSettingsBundle, "globalSettingsBundle");
        globalSettingsBundles.add(globalSettingsBundle);
    }

    public final void registerPackageBundle(String name, Object packageBundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageBundle, "packageBundle");
        packageBundleMap.put(name, packageBundle);
    }
}
