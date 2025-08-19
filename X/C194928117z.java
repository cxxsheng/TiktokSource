package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194928117z {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final boolean LJFF;
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194928117z)) {
            return false;
        }
        C194928117z c194928117z = (C194928117z) obj;
        return Intrinsics.areEqual(this.LIZ, c194928117z.LIZ) && this.LIZIZ == c194928117z.LIZIZ && this.LIZJ == c194928117z.LIZJ && this.LIZLLL == c194928117z.LIZLLL && Intrinsics.areEqual(this.LJ, c194928117z.LJ) && this.LJFF == c194928117z.LJFF && Intrinsics.areEqual(this.LJI, c194928117z.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Integer num2 = this.LJI;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RightAreaUIState(text=");
        sb.append(this.LIZ);
        sb.append(", isTextBold=");
        sb.append(this.LIZIZ);
        sb.append(", gravity=");
        sb.append(this.LIZJ);
        sb.append(", textColorRes=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundRes=");
        sb.append(this.LJ);
        sb.append(", isEnabled=");
        sb.append(this.LJFF);
        sb.append(", leftIconRes=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C194928117z(String text, boolean z, int i, int i2, Integer num, boolean z2, Integer num2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = num;
        this.LJFF = z2;
        this.LJI = num2;
    }
}
