package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("mall_multi_tab_false_exposure_opt")
/* renamed from: X.010A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010A {
    public static Boolean LIZ;

    public static boolean LIZ() {
        if (LIZ == null) {
            LIZ = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mall_multi_tab_false_exposure_opt", true));
        }
        return Intrinsics.areEqual(LIZ, Boolean.TRUE);
    }
}
