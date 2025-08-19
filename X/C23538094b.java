package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.094b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23538094b {
    public static final long LIZ(Aweme aweme) {
        Long l;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Object otherParam = aweme.getOtherParam("questionnaire_ts");
        if ((otherParam instanceof Long) && (l = (Long) otherParam) != null) {
            return l.longValue();
        }
        return -1L;
    }
}
