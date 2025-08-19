package X;

import com.bytedance.ug.sdk.luckycat.debug.api.IDebugAPI;
import com.bytedance.ug.sdk.tools.check.api.CheckToolSDK;

/* renamed from: X.0gAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1159330gAK {
    public static IDebugAPI LIZ;
    public static boolean LIZIZ;

    public static void LIZIZ(String str) {
        if (!LIZIZ) {
            return;
        }
        CheckToolSDK.checkSuccess("luckycat", str);
    }

    public static void LIZJ(String str, String str2) {
        if (!LIZIZ) {
            return;
        }
        CheckToolSDK.checkSuccess("luckycat", str, str2);
    }

    public static void LIZ(int i, String str, String str2) {
        if (!LIZIZ) {
            return;
        }
        CheckToolSDK.checkFailed("luckycat", str, i, str2);
    }
}
