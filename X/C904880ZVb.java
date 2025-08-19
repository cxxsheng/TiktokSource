package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904880ZVb {
    public static final C904880ZVb LIZ = new C904880ZVb();

    public static Object LIZ(String key, Object defaultValue, Function0 origin) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            return OptSettingManager.getLiveSetting(key, origin.invoke(), defaultValue);
        }
        return origin.invoke();
    }
}
