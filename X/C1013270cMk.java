package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0cMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013270cMk extends AbstractC1013290cMm {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public /* synthetic */ C1013270cMk() {
        this(3, 0, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fail(code: ");
        sb.append(this.LIZ);
        sb.append(", from: ");
        sb.append(this.LIZIZ);
        sb.append(", aid: ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1013270cMk(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
