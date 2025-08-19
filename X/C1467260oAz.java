package X;

import com.bytedance.android.live.broadcastgame.xplay.ErrorCodeException;
import com.bytedance.android.live.broadcastgame.xplay.XplayErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467260oAz {
    public static C1467230oAw LIZLLL(Integer num, String str) {
        return LIZ(XplayErrorCode.XPLAY_INTERNAL_ERROR, num, str, null);
    }

    public static C1467230oAw LIZJ(Integer num, Throwable th, int i) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        return LIZ(XplayErrorCode.UNKNOWN, num, null, th);
    }

    public static C1467230oAw LIZ(XplayErrorCode xplayErrorCode, Integer num, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(xplayErrorCode, "xplayErrorCode");
        if (num == null && th == null && str == null) {
            throw new IllegalArgumentException("confirm arguments");
        }
        return new C1467230oAw(xplayErrorCode, new ErrorCodeException(num, str, th));
    }
}
