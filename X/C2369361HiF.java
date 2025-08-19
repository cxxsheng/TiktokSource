package X;

import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.speed.PlaySpeedMode;

/* renamed from: X.1HiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2369361HiF {
    public static PlaySpeedMode LIZIZ(float f) {
        if (LIZ(f, 0.5f)) {
            return PlaySpeedMode.ZERO_POINT_FIVE;
        }
        if (LIZ(f, 0.75f)) {
            return PlaySpeedMode.ZERO_POINT_SEVEN_FIVE;
        }
        if (LIZ(f, 1.0f)) {
            return PlaySpeedMode.ONE;
        }
        if (LIZ(f, 1.25f)) {
            return PlaySpeedMode.ONE_POINT_TWO_FIVE;
        }
        if (LIZ(f, 1.5f)) {
            return PlaySpeedMode.ONE_POINT_FIVE;
        }
        if (LIZ(f, 2.0f)) {
            return PlaySpeedMode.TWO;
        }
        if (LIZ(f, 3.0f)) {
            return PlaySpeedMode.THREE;
        }
        return PlaySpeedMode.ONE;
    }

    public static boolean LIZ(float f, float f2) {
        if (Math.abs(f - f2) < 0.001f) {
            return true;
        }
        return false;
    }
}
