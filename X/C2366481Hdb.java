package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366481Hdb {
    public float LIZ;
    public float LIZIZ;

    public C2366481Hdb() {
        this(1.0f, 1.0f);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("x");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C2366481Hdb(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
