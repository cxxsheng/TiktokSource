package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FHN, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHN {
    public static final long LIZIZ(int i, int i2) {
        int iMin;
        int iMin2 = Math.min(i, 262142);
        if (iMin2 < 8191) {
            iMin = Math.min(i2, 262142);
        } else if (iMin2 < 32767) {
            iMin = Math.min(i2, 65534);
        } else if (iMin2 < 65535) {
            iMin = Math.min(i2, 32766);
        } else {
            iMin = Math.min(i2, 8190);
        }
        return C0F41.LIZJ(iMin2, iMin);
    }

    public static final long LIZ(int i, float f, long j, boolean z) {
        int iLJII;
        if ((z || i == 2) && C0F43.LIZLLL(j)) {
            iLJII = C0F43.LJII(j);
        } else {
            iLJII = UserPublishActiveness.INVALID_VALUE;
        }
        if (C0F43.LJIIIZ(j) != iLJII) {
            iLJII = RangesKt___RangesKt.coerceIn(C0FHQ.LIZ(f), C0F43.LJIIIZ(j), iLJII);
        }
        return C0F42.LIZ(0, iLJII, 0, C0F43.LJI(j));
    }
}
