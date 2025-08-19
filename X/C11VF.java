package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey(preciseExperiment = true, value = "gamecp_ac_opt_abtest")
/* renamed from: X.11VF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11VF {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "gamecp_ac_opt_abtest", 31744, -1) == 2) {
            return true;
        }
        return false;
    }
}
