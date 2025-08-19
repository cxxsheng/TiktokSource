package X;

import androidx.core.view.MotionEventCompat;

/* renamed from: X.0o23, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461720o23 {
    public static volatile C1461720o23 LIZ;

    public static String LIZ(int i) {
        if (i == -1) {
            return "ttlive_watermelon_rank_api";
        }
        if (i == 7 || i == 9) {
            return "ttlive_week_rank_api";
        }
        if (i == 12) {
            return "ttlive_hour_rank_api";
        }
        switch (i) {
            case 16:
                return "ttlive_hour_rank_api";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
                return "ttlive_current_rank_api";
            default:
                return "";
        }
    }
}
