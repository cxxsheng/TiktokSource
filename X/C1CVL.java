package X;

import com.ss.android.ugc.aweme.listen.player.PlaySpeedMode;

/* renamed from: X.1CVL, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CVL {
    public static PlaySpeedMode LIZIZ(float f) {
        if (LIZ(f, 0.5f)) {
            return PlaySpeedMode.P50;
        }
        if (LIZ(f, 0.75f)) {
            return PlaySpeedMode.P75;
        }
        if (LIZ(f, 1.25f)) {
            return PlaySpeedMode.P125;
        }
        if (LIZ(f, 1.5f)) {
            return PlaySpeedMode.P150;
        }
        if (LIZ(f, 2.0f)) {
            return PlaySpeedMode.P200;
        }
        if (LIZ(f, 3.0f)) {
            return PlaySpeedMode.P300;
        }
        return PlaySpeedMode.P100;
    }

    public static boolean LIZ(float f, float f2) {
        if (Math.abs(f - f2) < 0.001f) {
            return true;
        }
        return false;
    }
}
