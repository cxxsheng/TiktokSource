package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2048907tc {
    public final int LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C2048907tc(int i) {
        this.LIZ = i;
        this.LIZIZ = "Attributes incorrectly present on end tag";
    }

    public C2048907tc(int i, String str, Object... objArr) {
        this.LIZIZ = String.format(str, objArr);
        this.LIZ = i;
    }
}
