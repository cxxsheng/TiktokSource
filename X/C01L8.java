package X;

import com.bytedance.ies.abmock.SettingsManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01L8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01L8 {
    public static Boolean LIZ;

    static {
        new C01L8();
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == null) {
            boolean z = true;
            if (SettingsManager.getInstance().getIntValue("feed_loading_use_background", 1) != 1) {
                z = false;
            }
            LIZ = Boolean.valueOf(z);
        }
        Boolean bool = LIZ;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }
}
