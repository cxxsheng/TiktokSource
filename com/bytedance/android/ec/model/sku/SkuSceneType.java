package com.bytedance.android.ec.model.sku;

/* loaded from: classes53.dex */
public final class SkuSceneType {
    public static final SkuSceneType INSTANCE = new SkuSceneType();

    public static int tag2SceneType$default(SkuSceneType skuSceneType, long j, Integer num, boolean z, Integer num2, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            z2 = true;
        }
        skuSceneType.getClass();
        if (num2 != null && num2.intValue() > 0) {
            return num2.intValue();
        }
        if (j == 0) {
            if (num != null && num.intValue() == 4) {
                if (num.intValue() == 4) {
                    return 102;
                }
            } else {
                return 101;
            }
        }
        if (j == 1) {
            return 201;
        }
        if (j != 9 && j != 7 && j != 8) {
            if (j == 10) {
                return 302;
            }
            if (j == 5) {
                return 601;
            }
            if (j == 6) {
                if (!z2) {
                    return 703;
                }
                if (z) {
                    return 702;
                }
                return 701;
            }
            if (j == 2) {
                return 901;
            }
            if (j == 13) {
                return 1201;
            }
            if (j == 4) {
                return 1001;
            }
            if (j == 12) {
                return 1101;
            }
            if (j != 11) {
                return 0;
            }
            return 1301;
        }
        return 301;
    }
}
