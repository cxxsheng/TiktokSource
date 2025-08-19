package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("performance_opt_great_reversal")
/* renamed from: X.01Y7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Y7 {
    public static final boolean LIZ = Keva.getRepo("ab_repo_cold_boot").getBoolean("keva_performance_opt_great_reversal", false);

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("keva_performance_opt_great_reversal", ABManager.getInstance().getBooleanValue(true, "performance_opt_great_reversal", 31744, false));
    }
}
