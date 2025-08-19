package X;

import com.bytedance.android.live.profit.lottery.LotteryState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21071617Rf {
    public static final boolean LIZIZ(LotteryState lotteryState) {
        Intrinsics.checkNotNullParameter(lotteryState, "<this>");
        if (!(lotteryState instanceof C1485810oeu) && !(lotteryState instanceof C21073417Rx) && !(lotteryState instanceof C21073317Rw)) {
            return false;
        }
        return true;
    }

    public static final C21072517Ro LIZ(LotteryState lotteryState) {
        Intrinsics.checkNotNullParameter(lotteryState, "<this>");
        if (lotteryState instanceof C1485830oew) {
            return ((C1485830oew) lotteryState).LIZ;
        }
        if (lotteryState instanceof C1485820oev) {
            return ((C1485820oev) lotteryState).LIZ;
        }
        if (lotteryState instanceof C1485810oeu) {
            return ((C1485810oeu) lotteryState).LIZ;
        }
        if (lotteryState instanceof C21073417Rx) {
            return ((C21073417Rx) lotteryState).LIZIZ;
        }
        if (lotteryState instanceof C21073217Rv) {
            return ((C21073217Rv) lotteryState).LIZ;
        }
        return null;
    }
}
