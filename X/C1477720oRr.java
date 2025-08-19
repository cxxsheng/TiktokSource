package X;

import com.bytedance.android.live.xplay.basic.api.ErrorCodeException;
import com.bytedance.android.live.xplay.basic.api.XplayErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477720oRr {
    public static C1477700oRp LIZIZ(Integer num, String str) {
        return LIZ(XplayErrorCode.XPLAY_INTERNAL_ERROR, num, str, null);
    }

    public static C1477700oRp LIZ(XplayErrorCode xplayErrorCode, Integer num, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(xplayErrorCode, "xplayErrorCode");
        if (num == null && th == null && str == null) {
            throw new IllegalArgumentException("confirm arguments");
        }
        return new C1477700oRp(xplayErrorCode, new ErrorCodeException(num, str, th));
    }
}
