package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0v9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735580v9l extends AbstractC1735650v9s {
    public final String LIZ;
    public final String LIZIZ;

    public C1735580v9l() {
        this((String) null, 3);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cache(source=");
        sb.append(this.LIZ);
        sb.append(", skipReason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1735580v9l(String str, int i) {
        this((String) null, (i & 2) != 0 ? null : str);
    }

    public C1735580v9l(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
