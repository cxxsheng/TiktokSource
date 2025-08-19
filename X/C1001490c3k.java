package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001490c3k {
    public static final void LIZ(long j, long j2, String param, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (j2 > 0 && j2 <= j) {
            builder.appendParam(param, String.valueOf(j - j2));
        }
    }
}
