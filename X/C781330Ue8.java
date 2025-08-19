package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ue8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781330Ue8 {
    public static final void LIZ(String key, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringExtKt.isNotNullOrEmpty(str)) {
            eventMapBuilder.appendParam(key, str);
        }
    }
}
