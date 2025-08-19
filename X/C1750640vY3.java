package X;

import com.ss.android.ugc.aweme.im.streak.constant.StreakState;

/* renamed from: X.0vY3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750640vY3 {
    public static final boolean LIZ(StreakState streakState) {
        if (streakState == StreakState.LIGHT_DOWN) {
            return true;
        }
        return false;
    }

    public static final StreakState LIZIZ(int i) {
        for (StreakState streakState : StreakState.values()) {
            if (streakState.getState() == i) {
                return streakState;
            }
        }
        return StreakState.LIGHT_DOWN;
    }

    public static final int LIZJ(StreakState streakState) {
        if (streakState != null) {
            int i = C1750650vY4.LIZ[streakState.ordinal()];
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            if (i == 3) {
                return 3;
            }
        }
        return 0;
    }
}
