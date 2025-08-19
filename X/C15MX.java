package X;

import com.ss.android.ugc.aweme.location.AwemeLocationError;
import com.ss.android.ugc.aweme.location.LocationException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15MX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15MX {
    public static final LocationException LIZ(AwemeLocationError awemeLocationError, String str) {
        Intrinsics.checkNotNullParameter(awemeLocationError, "<this>");
        String code = awemeLocationError.getCode();
        if (str == null) {
            str = awemeLocationError.getDesc();
        }
        return new LocationException(code, null, str, awemeLocationError.getFrom());
    }
}
