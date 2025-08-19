package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CP {
    public static final String LIZIZ(C17CN c17cn) {
        Intrinsics.checkNotNullParameter(c17cn, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needMovePlayer4StatusBar = ");
        sb.append(c17cn.LIZ);
        sb.append(", distance = ");
        sb.append(c17cn.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static final int LIZ(C17CN c17cn, boolean z) {
        Intrinsics.checkNotNullParameter(c17cn, "<this>");
        if (z && c17cn.LIZ) {
            return c17cn.LIZIZ;
        }
        return 0;
    }
}
