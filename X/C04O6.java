package X;

import android.os.Build;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* renamed from: X.04O6, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04O6 {
    public static int LIZ;

    public static boolean LIZ() {
        if (Build.VERSION.SDK_INT >= 24) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (!LIZLLL() && !LJ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        if (LIZ() && C04O9.LIZ.getValue().LIZ) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (LIZ() && C04O9.LIZ.getValue().LIZJ) {
            return true;
        }
        return false;
    }

    public static boolean LJFF() {
        int iIntValue = new SSettingKey<Integer>() { // from class: X.04O7
        }.getValue().intValue();
        if (LIZ() && iIntValue > 0 && LIZ < iIntValue && LIZLLL()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(LiveMode liveMode) {
        if (!LIZ()) {
            return false;
        }
        int i = C04O5.LIZ[liveMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return C04O9.LIZ.getValue().LJI;
            }
            return C04O9.LIZ.getValue().LJ;
        }
        return C04O9.LIZ.getValue().LIZLLL;
    }
}
