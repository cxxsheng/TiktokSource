package com.bytedance.android.ecom.arch.slice.render;

/* loaded from: classes53.dex */
public final class SlcBasicTypesKt {
    public static final boolean isFontBold(Integer num) {
        if (num != null && num.intValue() >= 500) {
            return true;
        }
        return false;
    }
}
