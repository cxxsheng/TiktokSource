package com.alibaba.gaiax.render.view;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.render.view.basic.GXIconFont;
import com.alibaba.gaiax.render.view.basic.GXImageView;
import com.alibaba.gaiax.render.view.basic.GXProgressView;
import com.alibaba.gaiax.render.view.basic.GXShadowLayout;
import com.alibaba.gaiax.render.view.basic.GXText;
import com.alibaba.gaiax.render.view.basic.GXView;
import com.alibaba.gaiax.render.view.container.GXGridView;
import com.alibaba.gaiax.render.view.container.GXScrollView;
import com.alibaba.gaiax.render.view.container.slider.GXSliderView;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public final class GXViewFactory {
    public static final GXViewFactory INSTANCE = new GXViewFactory();
    public static final Map<String, Function1<Context, View>> viewCreatorSupport;
    public static final Map<String, Class<?>> viewSupport;

    public final Map<String, Function1<Context, View>> getViewCreatorSupport$GaiaX() {
        return viewCreatorSupport;
    }

    public final Map<String, Class<?>> getViewSupport$GaiaX() {
        return viewSupport;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        viewSupport = linkedHashMap;
        viewCreatorSupport = new LinkedHashMap();
        linkedHashMap.put("gaia-template", GXView.class);
        linkedHashMap.put("view", GXView.class);
        linkedHashMap.put("text", GXText.class);
        linkedHashMap.put("richtext", GXText.class);
        linkedHashMap.put("image", GXImageView.class);
        linkedHashMap.put("scroll", GXScrollView.class);
        linkedHashMap.put("grid", GXGridView.class);
        linkedHashMap.put("iconfont", GXIconFont.class);
        linkedHashMap.put("shadow", GXShadowLayout.class);
        linkedHashMap.put("slider", GXSliderView.class);
        linkedHashMap.put("progress", GXProgressView.class);
    }

    private final <T extends View> T newInstance(Class<?> cls, Context context) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (cls != null) {
            Object objNewInstance = cls.getConstructor(Context.class).newInstance(context);
            if (objNewInstance != null) {
                return (T) objNewInstance;
            }
            throw new NullPointerException("null cannot be cast to non-null type T");
        }
        return null;
    }

    private final <T extends View> View newInstance(String str, Context context) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (str != null) {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getConstructor(Context.class).newInstance(context);
            if (objNewInstance != null) {
                return (View) objNewInstance;
            }
            throw new NullPointerException("null cannot be cast to non-null type T");
        }
        return new GXView(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends android.view.View> T createView(android.content.Context r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = 0
            java.lang.String r0 = "custom"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto L1a
            if (r6 == 0) goto L1a
            android.view.View r0 = r3.newInstance(r6, r4)     // Catch: java.lang.Exception -> L3e
            goto L3d
        L1a:
            java.util.Map<java.lang.String, java.lang.Class<?>> r1 = com.alibaba.gaiax.render.view.GXViewFactory.viewSupport     // Catch: java.lang.Exception -> L3e
            boolean r0 = r1.containsKey(r5)     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r1.get(r5)     // Catch: java.lang.Exception -> L3e
            java.lang.Class r0 = (java.lang.Class) r0     // Catch: java.lang.Exception -> L3e
            android.view.View r0 = r3.newInstance(r0, r4)     // Catch: java.lang.Exception -> L3e
            goto L3d
        L2d:
            java.util.Map<java.lang.String, kotlin.jvm.functions.Function1<android.content.Context, android.view.View>> r0 = com.alibaba.gaiax.render.view.GXViewFactory.viewCreatorSupport     // Catch: java.lang.Exception -> L3e
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Exception -> L3e
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r0.invoke(r4)     // Catch: java.lang.Exception -> L3e
            android.view.View r0 = (android.view.View) r0     // Catch: java.lang.Exception -> L3e
        L3d:
            r2 = r0
        L3e:
            if (r2 != 0) goto L45
            android.view.View r2 = new android.view.View
            r2.<init>(r4)
        L45:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.render.view.GXViewFactory.createView(android.content.Context, java.lang.String, java.lang.String):android.view.View");
    }
}
