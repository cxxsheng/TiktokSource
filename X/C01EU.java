package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("exp_perf_playback_reverse")
/* renamed from: X.01EU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EU {
    public static final boolean LIZ = Keva.getRepo("ab_repo_cold_boot").getBoolean("keva_exp_perf_playback_reverse", false);

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("keva_exp_perf_playback_reverse", ABManager.getInstance().getBooleanValue(true, "exp_perf_playback_reverse", 31744, false));
    }
}
