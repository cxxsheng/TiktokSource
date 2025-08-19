package com.bytedance.android.accessibilityLib_Impl.config;

import X.C3214016j;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseLargeTouchAreaConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes12.dex */
public final class LargerAreaConfig implements IBaseLargeTouchAreaConfig {
    public static volatile LargerAreaConfig LIZ;

    public static LargerAreaConfig LIZIZ() {
        if (LIZ == null) {
            synchronized (LargerAreaConfig.class) {
                if (LIZ == null) {
                    LIZ = new LargerAreaConfig();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseLargeTouchAreaConfig
    public final String name() {
        return "LargerAreaConfig_HOMEPAGE_MAIN_PAGE";
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseLargeTouchAreaConfig
    public final List<Integer> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(C3214016j.LIZ()));
    }
}
