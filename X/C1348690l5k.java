package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348690l5k {
    public final int LIZ;
    public final float LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1348690l5k)) {
            return false;
        }
        C1348690l5k c1348690l5k = (C1348690l5k) obj;
        return this.LIZ == c1348690l5k.LIZ && Float.compare(this.LIZIZ, c1348690l5k.LIZIZ) == 0 && this.LIZJ == c1348690l5k.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1348690l5k.LIZLLL);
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
        sb.append("ProgressParams(position=");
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

    public C1348690l5k(int i, long j, float f, String str) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = j;
        this.LIZLLL = str;
    }
}
