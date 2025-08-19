package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1A98, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1A98 {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final float LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("op = ");
        sb.append(this.LIZ);
        sb.append(", duration = ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1A98)) {
            return false;
        }
        C1A98 c1a98 = (C1A98) obj;
        if (this.LIZ != c1a98.LIZ || this.LIZIZ != c1a98.LIZIZ) {
            return false;
        }
        return true;
    }

    public C1A98(float f, int i) {
        this.LIZ = i;
        this.LIZIZ = f;
    }
}
