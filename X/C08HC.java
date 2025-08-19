package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.LogAllocOptType;

@ABKey("log_alloc_opt")
/* renamed from: X.08HC, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HC {
    public static final int LIZ;

    public static boolean LIZ() {
        int i = LIZ;
        int value = LogAllocOptType.ApmLog.getValue();
        if ((i & value) == value) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        int i = LIZ;
        int value = LogAllocOptType.DrawLog.getValue();
        if ((i & value) == value) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        int i = LIZ;
        int value = LogAllocOptType.TouchLog.getValue();
        if ((i & value) == value) {
            return true;
        }
        return false;
    }

    static {
        int i;
        if (C2319031FjG.LJ()) {
            i = 7;
        } else if (C2319031FjG.LJFF()) {
            i = 5;
        } else {
            i = Keva.getRepo("ab_repo_cold_boot").getInt("key_log_alloc_opt", 0);
        }
        LIZ = i;
    }
}
