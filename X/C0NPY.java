package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NPY {
    public final Long LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NPY)) {
            return false;
        }
        C0NPY c0npy = (C0NPY) obj;
        return Intrinsics.areEqual(this.LIZ, c0npy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0npy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0npy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0npy.LIZLLL) && Float.compare(this.LJ, c0npy.LJ) == 0;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabIconModel(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", selectedIconUrl=");
        sb.append(this.LIZLLL);
        sb.append(", scale=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NPY() {
        this(null, null, null, null, 1.0f);
    }

    public C0NPY(Long l, Long l2, String str, String str2, float f) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = f;
    }
}
