package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674810tZk implements InterfaceC374620Efh {
    public final String LIZ;
    public final float LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1674810tZk)) {
            return false;
        }
        C1674810tZk c1674810tZk = (C1674810tZk) obj;
        return Intrinsics.areEqual(this.LIZ, c1674810tZk.LIZ) && Float.compare(this.LIZIZ, c1674810tZk.LIZIZ) == 0 && this.LIZJ == c1674810tZk.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdPlayerProgress(aid=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1674810tZk(long j, String str, float f) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = j;
    }
}
