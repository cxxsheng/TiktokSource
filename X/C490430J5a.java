package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490430J5a {
    public static String LIZ(String launchFrom, String location) {
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(location, "location");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(launchFrom);
        sb.append("##");
        sb.append(location);
        return StringBuilderCache.release(sb);
    }
}
