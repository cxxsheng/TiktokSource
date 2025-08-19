package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920050ZwO {
    public final String LIZ;
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event: ");
        sb.append(this.LIZ);
        sb.append(" : ");
        sb.append(this.LIZIZ);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public C920050ZwO(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = j;
    }
}
