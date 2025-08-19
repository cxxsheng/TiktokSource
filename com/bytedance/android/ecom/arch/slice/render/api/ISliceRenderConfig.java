package com.bytedance.android.ecom.arch.slice.render.api;

import android.graphics.Typeface;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface ISliceRenderConfig {

    public static final class DefaultImpls {
        public static ISlcImageLoaderHook getImageLoaderHook(ISliceRenderConfig iSliceRenderConfig) {
            return null;
        }
    }

    BaseSlcViewManager<?> createViewManager(String str, SlcTemplateContext slcTemplateContext);

    void ensureNotReachHere(Throwable th, String str);

    String getAppId();

    String getAppVersionName();

    int getAppVersionNumber();

    SlcEnvInfo getEnvInfo();

    ISlcImageLoaderHook getImageLoaderHook();

    Typeface getTypeface(String str, int i, boolean z);

    boolean isDebug();

    boolean isLocalTest();

    boolean isNightMode();

    boolean isShowSliceTag();

    void log(int i, Function1<? super SlcLogBuilder, Unit> function1);

    void logEvent(String str, Map<String, ? extends Object> map);

    void openDebugPanel(Map<String, ? extends Object> map);

    Map<String, Object> provideExtraGlobalProps();

    Object provideImageCallerContext(String str, String str2);

    JSONObject provideSliceSwitch();

    void reportMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);
}
