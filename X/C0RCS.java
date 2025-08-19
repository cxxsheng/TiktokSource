package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0RCS, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0RCS {
    public final String LIZ;
    public int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[scene:");
        sb.append(this.LIZ);
        sb.append(", priority:");
        sb.append(this.LIZIZ);
        sb.append(", flag:");
        sb.append(this.LIZJ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C0RCS(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
