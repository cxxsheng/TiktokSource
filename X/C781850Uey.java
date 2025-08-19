package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Uey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781850Uey {
    public static final void LIZ(EventMapBuilder eventMapBuilder, String key, Long l) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (l != null && l.longValue() > 0) {
            eventMapBuilder.appendParam(key, l.longValue());
        }
    }

    public static final void LIZIZ(String key, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            eventMapBuilder.appendParam(key, str);
        }
    }
}
