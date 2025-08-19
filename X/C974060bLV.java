package X;

import com.bytedance.android.ec.core.opt.ab.LazyHostSettingsKt$lazyOptHostSettingsOrNull$3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974060bLV {
    public static C974050bLU LIZJ(String configKey, Object defaultConfig, Function0 isEnable) {
        LazyHostSettingsKt$lazyOptHostSettingsOrNull$3 lazyHostSettingsKt$lazyOptHostSettingsOrNull$3 = new LazyHostSettingsKt$lazyOptHostSettingsOrNull$3(null);
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        Intrinsics.checkNotNullParameter(isEnable, "isEnable");
        return LIZ(configKey, defaultConfig, null, isEnable, lazyHostSettingsKt$lazyOptHostSettingsOrNull$3);
    }

    public static final C974050bLU LIZ(String configKey, Object defaultConfig, C974080bLX c974080bLX, Function0 isEnable, Function2 onConfigReady) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        Intrinsics.checkNotNullParameter(isEnable, "isEnable");
        Intrinsics.checkNotNullParameter(onConfigReady, "onConfigReady");
        return new C974050bLU(configKey, defaultConfig, c974080bLX, isEnable, onConfigReady);
    }
}
