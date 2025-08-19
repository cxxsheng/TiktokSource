package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1471, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1471 {
    public static void LIZ(AnonymousClass1475 anonymousClass1475, String str) {
        String simpleName = anonymousClass1475.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear() tag=");
        sb.append(str);
        C147P.LIZ(simpleName, StringBuilderCache.release(sb));
    }
}
