package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784560UjL {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public C784560UjL() {
        this(null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784560UjL)) {
            return false;
        }
        C784560UjL c784560UjL = (C784560UjL) obj;
        return Intrinsics.areEqual(this.LIZ, c784560UjL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c784560UjL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c784560UjL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c784560UjL.LIZLLL) && Intrinsics.areEqual(this.LJ, c784560UjL.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KmpDuxToastSpec(toastText=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(", xOffset=");
        sb.append(this.LIZLLL);
        sb.append(", yOffset=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C784560UjL(String str, int i) {
        Integer num;
        Integer num2;
        Integer num3;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            num = 3000;
        } else {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = 2;
        } else {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = 0;
        } else {
            num3 = null;
        }
        Integer num4 = (i & 16) != 0 ? 0 : null;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
    }
}
