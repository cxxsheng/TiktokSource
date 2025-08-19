package com.bytedance.android.ecom.arch.slice.render.util;

import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class SlcDimensExtensionsKt {
    public static final int slcDp(Number number, SlcDisplayMetrics slcDisplayMetrics) {
        return Math.round(slcDpFloat(number, slcDisplayMetrics));
    }

    public static final float slcDpFloat(Number number, SlcDisplayMetrics slcDisplayMetrics) {
        float fFloatValue = number.floatValue();
        if (fFloatValue == 0.0f) {
            return 0.0f;
        }
        return fFloatValue * slcDisplayMetrics.viewScaledDensity;
    }

    public static final float slcSpFloat(Number number, SlcTemplateContext slcTemplateContext) {
        return slcSpFloat(number, slcTemplateContext.getTemplateDisplayMetrics());
    }

    public static final int slcDp(Number number, SlcTemplateContext slcTemplateContext) {
        return slcDp(number, slcTemplateContext.getTemplateDisplayMetrics());
    }

    public static final float slcPxToDpFloat(Number number, SlcDisplayMetrics slcDisplayMetrics) {
        float fFloatValue = number.floatValue();
        if (fFloatValue == 0.0f) {
            return 0.0f;
        }
        float f = slcDisplayMetrics.viewScaledDensity;
        if (f == 0.0f) {
            SlcDebug.assertNotPossible(null, AFLambdaS303S0000000_7.get$arr$(241));
            f = 3.0f;
        }
        return fFloatValue / f;
    }

    public static final float slcSpFloat(Number number, SlcDisplayMetrics slcDisplayMetrics) {
        float fFloatValue = number.floatValue();
        if (fFloatValue == 0.0f) {
            return 0.0f;
        }
        return fFloatValue * slcDisplayMetrics.fontScaledDensity;
    }

    @Deprecated(message = "已废弃，请使用Number.slcDp(templateContext: SlcTemplateContext)或Number.slcDp(slcDisplayMetrics: SlcDisplayMetrics)")
    public static final int slcDp(Number number, SlcRenderContext slcRenderContext) {
        return slcDp(number, slcRenderContext.getDisplayMetrics());
    }
}
