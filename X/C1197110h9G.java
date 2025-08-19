package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h9G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197110h9G<T> {
    public final String LIZ;
    public final String LIZIZ;
    public final T LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1197110h9G)) {
            return false;
        }
        C1197110h9G c1197110h9G = (C1197110h9G) obj;
        return Intrinsics.areEqual(this.LIZ, c1197110h9G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1197110h9G.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1197110h9G.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        T t2 = this.LIZJ;
        return iHashCode2 + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkData(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1197110h9G(String str, String str2, T t2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = t2;
    }
}
