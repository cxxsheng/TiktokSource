package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Gww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436270Gww {
    public static float LIZ() {
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        long j = Runtime.getRuntime().totalMemory();
        long jFreeMemory = j - Runtime.getRuntime().freeMemory();
        float f = jFreeMemory / jMaxMemory;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javaMax:");
        sb.append(jMaxMemory);
        sb.append(" javaTotal:");
        sb.append(j);
        sb.append(" javaUsed:");
        sb.append(jFreeMemory);
        sb.append(" proportion:");
        sb.append(f);
        StringBuilderCache.release(sb);
        return f;
    }
}
