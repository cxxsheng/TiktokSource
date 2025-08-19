package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("sp_preload_opt")
/* renamed from: X.01ET, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ET {
    public static int LIZ() {
        if (!C709802j7.LIZIZ()) {
            return 0;
        }
        if (C01EV.LIZIZ()) {
            return 1;
        }
        return Keva.getRepo("sp_preload_opt_repo").getInt("sp_preload_opt_key", 0);
    }

    public static void LIZIZ() {
        Keva.getRepo("sp_preload_opt_repo").storeInt("sp_preload_opt_key", ABManager.getInstance().getIntValue(true, "sp_preload_opt", 31744, 0));
    }
}
