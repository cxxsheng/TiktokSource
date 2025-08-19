package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("ApplogLancetServiceManagerAb")
/* renamed from: X.0jBV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275380jBV {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (!C2319031FjG.LIZLLL()) {
            z = Keva.getRepo("ab_repo_cold_boot").getBoolean("applog_lancet_servicemanager_ab", false);
        }
        LIZ = z;
    }
}
