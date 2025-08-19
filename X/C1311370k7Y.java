package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311370k7Y {
    public final int LIZ;
    public final float LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1311370k7Y)) {
            return false;
        }
        C1311370k7Y c1311370k7Y = (C1311370k7Y) obj;
        return this.LIZ == c1311370k7Y.LIZ && Float.compare(this.LIZIZ, c1311370k7Y.LIZIZ) == 0 && this.LIZJ == c1311370k7Y.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1311370k7Y.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((this.LIZ * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        long j = this.LIZJ;
        int i = (iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZLLL;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenPhotosProgress(position=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", animationInterval=");
        sb.append(this.LIZJ);
        sb.append(", aid=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1311370k7Y(int i, long j, float f, String str) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = j;
        this.LIZLLL = str;
    }
}
