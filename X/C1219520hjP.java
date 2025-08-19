package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219520hjP {
    public static final C1219530hjQ LIZ = new C1219530hjQ();

    public static String LIZ(String cacheKey, String containerId) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cacheKey);
        sb.append('_');
        sb.append(containerId);
        return StringBuilderCache.release(sb);
    }
}
