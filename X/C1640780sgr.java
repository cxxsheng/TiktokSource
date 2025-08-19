package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640780sgr {
    public static String LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name);
        sb.append("_all");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name);
        sb.append("_error");
        return StringBuilderCache.release(sb);
    }
}
