package X;

import com.bytedance.android.gamecp.business.GamePlatformType;

/* renamed from: X.11ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19614611ht {
    public static GamePlatformType LIZ(Long l) {
        for (GamePlatformType gamePlatformType : GamePlatformType.values()) {
            long type = gamePlatformType.getType();
            if (l != null && type == l.longValue()) {
                return gamePlatformType;
            }
        }
        return GamePlatformType.UNKNOWN;
    }

    public static boolean LIZIZ(Integer num) {
        GamePlatformType gamePlatformType;
        GamePlatformType[] gamePlatformTypeArrValues = GamePlatformType.values();
        int length = gamePlatformTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                gamePlatformType = gamePlatformTypeArrValues[i];
                int type = gamePlatformType.getType();
                if (num != null && type == num.intValue()) {
                    break;
                }
                i++;
            } else {
                gamePlatformType = GamePlatformType.UNKNOWN;
                break;
            }
        }
        if (gamePlatformType != GamePlatformType.MINI_GAME && gamePlatformType != GamePlatformType.MINI_PLAY) {
            return false;
        }
        return true;
    }
}
