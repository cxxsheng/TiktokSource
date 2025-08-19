package X;

import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Enq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379670Enq {
    public static UserCenterResponse LIZ(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new UserCenterResponse(null, exception);
    }

    public static UserCenterResponse LIZIZ(Object obj) {
        UserCenterResponse userCenterResponse = new UserCenterResponse(obj, null);
        userCenterResponse.success = true;
        return userCenterResponse;
    }
}
