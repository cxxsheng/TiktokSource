package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16wB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20977216wB {
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideEffect.");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC20977216wB(String str) {
        this.LIZ = str;
    }
}
