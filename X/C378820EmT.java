package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378820EmT {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableOldRepoCheck:");
        sb.append(this.LIZ);
        sb.append(", enableUCRepoCheck:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C378820EmT(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
