package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686940ttJ {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final int LIZJ;
    public final Integer LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1686940ttJ)) {
            return false;
        }
        C1686940ttJ c1686940ttJ = (C1686940ttJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1686940ttJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1686940ttJ.LIZIZ) && this.LIZJ == c1686940ttJ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1686940ttJ.LIZLLL) && this.LJ == c1686940ttJ.LJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LIZJ) * 31;
        Integer num3 = this.LIZLLL;
        return ((iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggConfig(iconColor=");
        sb.append(this.LIZ);
        sb.append(", iconSize=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", textSize=");
        sb.append(this.LIZLLL);
        sb.append(", enableClick=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1686940ttJ(Integer num, int i, boolean z, int i2) {
        Integer num2;
        Integer num3 = (i2 & 1) != 0 ? null : num;
        if ((i2 & 2) != 0) {
            num2 = 16;
        } else {
            num2 = null;
        }
        this(i, num3, num2, (i2 & 8) != 0 ? 12 : null, z);
    }

    public static C1686940ttJ LIZ(C1686940ttJ c1686940ttJ, Integer num, Integer num2, int i) {
        Integer num3;
        int i2;
        boolean z;
        Integer num4 = num2;
        Integer num5 = num;
        if ((i & 1) != 0) {
            num3 = c1686940ttJ.LIZ;
        } else {
            num3 = null;
        }
        if ((i & 2) != 0) {
            num5 = c1686940ttJ.LIZIZ;
        }
        if ((i & 4) != 0) {
            i2 = c1686940ttJ.LIZJ;
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            num4 = c1686940ttJ.LIZLLL;
        }
        if ((i & 16) != 0) {
            z = c1686940ttJ.LJ;
        } else {
            z = false;
        }
        return new C1686940ttJ(i2, num3, num5, num4, z);
    }

    public C1686940ttJ(int i, Integer num, Integer num2, Integer num3, boolean z) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = i;
        this.LIZLLL = num3;
        this.LJ = z;
    }
}
