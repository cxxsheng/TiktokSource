package X;

import com.bytedance.android.gamecp.business.GamePlatformV2Type;

/* renamed from: X.11hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19615011hx {
    public static boolean LIZ(Integer num) {
        GamePlatformV2Type gamePlatformV2Type;
        GamePlatformV2Type[] gamePlatformV2TypeArrValues = GamePlatformV2Type.values();
        int length = gamePlatformV2TypeArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                gamePlatformV2Type = gamePlatformV2TypeArrValues[i];
                int type = gamePlatformV2Type.getType();
                if (num != null && type == num.intValue()) {
                    break;
                }
                i++;
            } else {
                gamePlatformV2Type = GamePlatformV2Type.UNKNOWN;
                break;
            }
        }
        if (gamePlatformV2Type != GamePlatformV2Type.PC_GAME) {
            return false;
        }
        return true;
    }
}
