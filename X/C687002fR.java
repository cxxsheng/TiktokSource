package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.player.ab.abs.EnablePlayerALogExperiment;
import kotlin.Lazy;

/* renamed from: X.02fR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C687002fR {
    public static boolean LIZ = false;
    public static int LIZIZ = -1;

    public static int LIZIZ() {
        return ABManager.getInstance().getIntValue(true, "preloader_type", 31744, 2);
    }

    public static boolean LIZ() {
        if (!LIZ) {
            Lazy lazy = EnablePlayerALogExperiment.LIZ;
            return ((Boolean) EnablePlayerALogExperiment.LIZ.getValue()).booleanValue();
        }
        return true;
    }

    public static boolean LIZJ() {
        if (LIZIZ == -1) {
            LIZIZ = ABManager.getInstance().getIntValue(true, "enable_dynamic_rate", 31744, 1);
        }
        if (LIZIZ == 1) {
            return true;
        }
        return false;
    }
}
