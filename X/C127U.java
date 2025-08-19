package X;

import com.bytedance.gamecp.cloudgame_impl.hybrid.CGForceStopType;

/* renamed from: X.127U, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127U {
    public static CGForceStopType LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 3) {
                return CGForceStopType.DISCONNECT;
            }
            if (num.intValue() == 64) {
                return CGForceStopType.ACCOUNT_OFFLINE;
            }
            if (num.intValue() != 1005 && num.intValue() != 1009) {
                if (num.intValue() == 1008) {
                    return CGForceStopType.GAME_CRASH;
                }
            } else {
                return CGForceStopType.SERVER_EXCEPTION;
            }
        }
        return CGForceStopType.UNKNOWN;
    }
}
