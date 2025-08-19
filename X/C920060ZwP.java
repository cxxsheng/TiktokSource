package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C920060ZwP {
    public final String LIZ;
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event: ");
        sb.append(this.LIZ);
        sb.append(" : ");
        sb.append(this.LIZIZ);
        sb.append("\n");
        return StringBuilderCache.release(sb);
    }

    public C920060ZwP(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
