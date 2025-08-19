package com.bytedance.android.ec.model.sku;

/* loaded from: classes53.dex */
public final class SkuActionType {
    public static final SkuActionType INSTANCE = new SkuActionType();

    public final int getActionType(long j, boolean z, Integer num) {
        if (num != null) {
            return num.intValue();
        }
        if (z) {
            return 2;
        }
        if (j != 0 && j != 1 && j != 10 && j != 9 && j != 8 && j != 7 && j != 5) {
            if (j != 4 && j != 2 && j != 11 && j != 6 && j != 12 && j != 13) {
                return 0;
            }
            return 3;
        }
        return 1;
    }
}
