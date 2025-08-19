package com.alibaba.gaiax.render.node.text;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.render.view.GXViewExtKt;
import com.alibaba.gaiax.render.view.GXViewFactory;
import com.alibaba.gaiax.render.view.basic.GXText;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXMeasureViewPool {
    public static final int CPU_COUNT;
    public static final GXMeasureViewPool INSTANCE = new GXMeasureViewPool();
    public static final int MAXIMUM_POOL_SIZE;
    public static boolean cacheInit;
    public static float cacheLineSpacingExtra;
    public static float cacheLineSpacingMultiplier;
    public static float cacheTextSize;
    public static Typeface cacheTypeFace;
    public static final Pools.SynchronizedPool<WeakReference<GXText>> pool;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        int i = (iAvailableProcessors * 2) + 1;
        MAXIMUM_POOL_SIZE = i;
        pool = new Pools.SynchronizedPool<>(i);
    }

    private final GXText createTv(Context context) {
        GXText gXText = (GXText) GXViewFactory.INSTANCE.createView(context, "text", null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gXText, new ViewGroup.LayoutParams(-2, -2));
        gXText.setPreview(true);
        return gXText;
    }

    public final void release(GXText gxText) {
        Intrinsics.checkNotNullParameter(gxText, "gxText");
        try {
            resetTv(gxText);
            pool.release(new WeakReference<>(gxText));
        } catch (Exception unused) {
        }
    }

    private final void resetTv(GXText gXText) {
        GXViewExtKt.setTextFontFamily(gXText, cacheTypeFace);
        GXViewExtKt.setFontSize(gXText, Float.valueOf(cacheTextSize));
        gXText.setLineSpacing(cacheLineSpacingExtra, cacheLineSpacingMultiplier);
        gXText.setSingleLine(false);
        gXText.setMaxLines(UserPublishActiveness.INVALID_VALUE);
        gXText.setPadding(0, 0, 0, 0);
    }

    public final GXText obtain(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GXText gXTextObtainInner = obtainInner(context);
        if (!cacheInit) {
            cacheInit = true;
            cacheTypeFace = gXTextObtainInner.getTypeface();
            cacheTextSize = gXTextObtainInner.getTextSize();
            cacheLineSpacingExtra = gXTextObtainInner.getLineSpacingExtra();
            cacheLineSpacingMultiplier = gXTextObtainInner.getLineSpacingMultiplier();
        }
        return gXTextObtainInner;
    }

    private final GXText obtainInner(Context context) {
        WeakReference<GXText> weakReferenceAcquire = pool.acquire();
        if (weakReferenceAcquire != null) {
            GXText gXText = weakReferenceAcquire.get();
            if (gXText != null && (gXText.getContext() instanceof Activity)) {
                if (!Intrinsics.areEqual(gXText.getContext(), context)) {
                    return createTv(context);
                }
                Context context2 = gXText.getContext();
                if (context2 != null) {
                    if (((Activity) context2).isDestroyed()) {
                        return createTv(context);
                    }
                    return gXText;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
            }
            return createTv(context);
        }
        return createTv(context);
    }
}
