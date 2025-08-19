package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rWT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595900rWT implements C039O {
    public final int LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLocalResource[");
        sb.append(this.LIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1595900rWT(int i) {
        this.LIZ = i;
    }
}
