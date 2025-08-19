package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0tpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684710tpi {
    public final int LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1684710tpi)) {
            return false;
        }
        C1684710tpi c1684710tpi = (C1684710tpi) obj;
        return this.LIZ == c1684710tpi.LIZ && this.LIZIZ == c1684710tpi.LIZIZ && Float.compare(this.LIZJ, c1684710tpi.LIZJ) == 0;
    }

    public final int hashCode() {
        return (((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blockType=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZJ);
        sb.append(", isPreview=");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1684710tpi(int i, boolean z, float f) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = f;
    }
}
