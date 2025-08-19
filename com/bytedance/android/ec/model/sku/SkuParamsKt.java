package com.bytedance.android.ec.model.sku;

/* loaded from: classes53.dex */
public final class SkuParamsKt {
    public static final float adjustValid(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f <= 1.0f) {
                return f;
            }
        }
        return f2;
    }
}
