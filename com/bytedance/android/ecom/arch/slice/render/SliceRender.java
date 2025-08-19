package com.bytedance.android.ecom.arch.slice.render;

import X.C359400DwF;
import android.content.Context;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class SliceRender {
    public static final SliceRender INSTANCE;
    public static final /* synthetic */ KProperty[] LIZ;
    public static ISliceRenderConfig LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public final ExecutorService getBgSingleExecutor() {
        Lazy lazy = LIZLLL;
        KProperty[] kPropertyArr = LIZ;
        return (ExecutorService) lazy.getValue();
    }

    public final boolean getEnableCustomA11yProcess$slice_render_release() {
        Lazy lazy = LJFF;
        KProperty[] kPropertyArr = LIZ;
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    public final Map<String, Object> getGlobalProps$slice_render_release() {
        Lazy lazy = LJI;
        KProperty[] kPropertyArr = LIZ;
        return (Map) lazy.getValue();
    }

    public final Executor getImageRequestExecutor$slice_render_release() {
        Lazy lazy = LJ;
        KProperty[] kPropertyArr = LIZ;
        return (Executor) lazy.getValue();
    }

    public final ExecutorService getLogExecutor() {
        Lazy lazy = LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return (ExecutorService) lazy.getValue();
    }

    public final ISliceRenderConfig getConfig() {
        return LIZIZ;
    }

    public final boolean isShowSliceIcon() {
        ISliceRenderConfig config = getConfig();
        if (config != null && config.isShowSliceTag()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SliceRender.class), "logExecutor", "getLogExecutor()Ljava/util/concurrent/ExecutorService;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SliceRender.class), "bgSingleExecutor", "getBgSingleExecutor()Ljava/util/concurrent/ExecutorService;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SliceRender.class), "imageRequestExecutor", "getImageRequestExecutor$slice_render_release()Ljava/util/concurrent/Executor;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SliceRender.class), "enableCustomA11yProcess", "getEnableCustomA11yProcess$slice_render_release()Z");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SliceRender.class), "globalProps", "getGlobalProps$slice_render_release()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl5);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        INSTANCE = new SliceRender();
        LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS303S0000000_7.get$arr$(234));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(230));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(233));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(231));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(232));
    }

    public final void init(ISliceRenderConfig iSliceRenderConfig) {
        if (LIZIZ != null) {
            return;
        }
        LIZIZ = iSliceRenderConfig;
    }

    public static Map LIZ(Map map) {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("data", map));
    }

    public final void registerCustomElement(final String str, Function1<? super SlcTemplateContext, ? extends BaseSlcViewManager<?>> function1) {
        C359400DwF.LIZLLL.getClass();
        HashMap<String, Function1<SlcTemplateContext, BaseSlcViewManager<?>>> map = C359400DwF.LIZ;
        if (map.containsKey(str)) {
            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.ElementTypes$registerCustomElement$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("element type:");
                    sb.append(str);
                    sb.append(" 已经注册过了");
                    return StringBuilderCache.release(sb);
                }
            });
        } else {
            map.put(str, function1);
        }
    }

    public static void LIZLLL(final String str, List list) {
        C359400DwF.LIZLLL.getClass();
        SlcDebug.assertMainThread();
        HashMap<String, HashMap<String, BaseSlcPoolCreator>> map = C359400DwF.LIZJ;
        if (map.containsKey(str)) {
            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.ElementTypes$registerCustomManagerPoolCreator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" 业务的pool creators已经注册过了");
                    return StringBuilderCache.release(sb);
                }
            });
            return;
        }
        HashMap<String, BaseSlcPoolCreator> map2 = new HashMap<>();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseSlcPoolCreator baseSlcPoolCreator = (BaseSlcPoolCreator) it.next();
            map2.put(baseSlcPoolCreator.getElementType(), baseSlcPoolCreator);
        }
        map.put(str, map2);
    }

    public static SlcTemplateViewInfo LIZIZ(SlcRenderContext slcRenderContext, SlcElement slcElement, SlcTemplateInfo slcTemplateInfo) {
        return SlcTemplateViewInfo.Companion.LIZ(slcRenderContext, slcElement, slcTemplateInfo);
    }

    public static Map LIZJ(Context context, SlcDisplayMetrics slcDisplayMetrics, Map map) {
        HashMap map2 = new HashMap();
        map2.putAll(INSTANCE.getGlobalProps$slice_render_release());
        map2.put("status_bar_height", Integer.valueOf(Math.round(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(SlcOsUtils.getStatusBarHeight(context)), slcDisplayMetrics))));
        map2.put("custom", map);
        map2.put("screen_width", Integer.valueOf(Math.round(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(SlcOsUtils.getScreenWidth(context)), slcDisplayMetrics))));
        map2.put("screen_height", Integer.valueOf(Math.round(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(SlcOsUtils.getScreenHeight(context)), slcDisplayMetrics))));
        map2.put("scale", Float.valueOf(slcDisplayMetrics.viewScaledDensity / SlcDisplayMetrics.Companion.getDefaultDisplayMetrics().density));
        map2.put("font_scale", Float.valueOf(slcDisplayMetrics.fontScale));
        return map2;
    }
}
