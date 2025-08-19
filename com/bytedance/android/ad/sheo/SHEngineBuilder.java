package com.bytedance.android.ad.sheo;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sheo.api.ISHEngine;
import com.bytedance.android.ad.sheo.behavior.SHBehavior;
import com.bytedance.android.ad.sheo.model.ExtraParams;
import com.bytedance.android.ad.sheo.spi.BDSheoServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHEngineBuilder {
    public final Map<Integer, Class<? extends SHBehavior<? extends View>>> behaviorConstructors;
    public Map<String, ? extends Object> commonMonitorParams;
    public String componentData;
    public final Context context;
    public CustomViewProvider customViewProvider;
    public boolean enableIOParseTemplate;
    public ExtraParams extraConfig;
    public String globalProps;
    public float height;
    public int heightMode;
    public JSBHandler jsbHandler;
    public SheoLifecycle lifecycleListener;
    public boolean loadGeckoInIOThread;
    public float width;
    public int widthMode;

    public final Map<Integer, Class<? extends SHBehavior<? extends View>>> getBehaviorConstructors() {
        return this.behaviorConstructors;
    }

    public final Map<String, Object> getCommonMonitorParams() {
        return this.commonMonitorParams;
    }

    public final String getComponentData() {
        return this.componentData;
    }

    public final Context getContext() {
        return this.context;
    }

    public final CustomViewProvider getCustomViewProvider() {
        return this.customViewProvider;
    }

    public final boolean getEnableIOParseTemplate() {
        return this.enableIOParseTemplate;
    }

    public final ExtraParams getExtraConfig() {
        return this.extraConfig;
    }

    public final String getGlobalProps() {
        return this.globalProps;
    }

    public final float getHeight() {
        return this.height;
    }

    public final int getHeightMode() {
        return this.heightMode;
    }

    public final JSBHandler getJsbHandler() {
        return this.jsbHandler;
    }

    public final SheoLifecycle getLifecycleListener() {
        return this.lifecycleListener;
    }

    public final boolean getLoadGeckoInIOThread() {
        return this.loadGeckoInIOThread;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int getWidthMode() {
        return this.widthMode;
    }

    public final ISHEngine build() {
        return (ISHEngine) BDSheoServiceManager.INSTANCE.getService(ISHEngine.class, this);
    }

    public final SHEngineBuilder loadGeckoInIOThread(boolean z) {
        this.loadGeckoInIOThread = z;
        return this;
    }

    public final SHEngineBuilder parseTemplateInIOThread(boolean z) {
        this.enableIOParseTemplate = z;
        return this;
    }

    public final SHEngineBuilder commonMonitorParams(Map<String, ? extends Object> commonMonitorParams) {
        Intrinsics.checkNotNullParameter(commonMonitorParams, "commonMonitorParams");
        this.commonMonitorParams = commonMonitorParams;
        return this;
    }

    public final SHEngineBuilder componentData(String componentData) {
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        this.componentData = componentData;
        return this;
    }

    public final SHEngineBuilder extraConfig(ExtraParams extraConfig) {
        Intrinsics.checkNotNullParameter(extraConfig, "extraConfig");
        this.extraConfig = extraConfig;
        return this;
    }

    public final SHEngineBuilder globalProps(String globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        this.globalProps = globalProps;
        return this;
    }

    public final SHEngineBuilder jsbHandler(JSBHandler jsbHandler) {
        Intrinsics.checkNotNullParameter(jsbHandler, "jsbHandler");
        this.jsbHandler = jsbHandler;
        return this;
    }

    public final SHEngineBuilder lifecycleListener(SheoLifecycle lifecycleListener) {
        Intrinsics.checkNotNullParameter(lifecycleListener, "lifecycleListener");
        this.lifecycleListener = lifecycleListener;
        return this;
    }

    public final SHEngineBuilder setCustomViewProvider(CustomViewProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.customViewProvider = provider;
        return this;
    }

    public final SHEngineBuilder addBehaviors(Map<Integer, ? extends Class<? extends SHBehavior<? extends View>>> behaviors) {
        Intrinsics.checkNotNullParameter(behaviors, "behaviors");
        this.behaviorConstructors.putAll(behaviors);
        return this;
    }

    public SHEngineBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.componentData = "";
        this.globalProps = "";
        this.enableIOParseTemplate = true;
        this.loadGeckoInIOThread = true;
        this.commonMonitorParams = new LinkedHashMap();
        this.behaviorConstructors = new LinkedHashMap();
    }

    public final SHEngineBuilder addBehavior(int i, Class<? extends SHBehavior<? extends View>> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.behaviorConstructors.put(Integer.valueOf(i), clazz);
        return this;
    }

    public final SHEngineBuilder size(float f, float f2, int i, int i2) {
        this.width = f;
        this.height = f2;
        this.widthMode = i;
        this.heightMode = i2;
        return this;
    }
}
