package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ugb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717500ugb {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;
    public final int LJ;
    public final int LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1717500ugb() {
        Object[] objArr = 0 == true ? 1 : 0;
        this(0, (String) null, (int) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (Integer) objArr, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1717500ugb)) {
            return false;
        }
        C1717500ugb c1717500ugb = (C1717500ugb) obj;
        return Intrinsics.areEqual(this.LIZ, c1717500ugb.LIZ) && this.LIZIZ == c1717500ugb.LIZIZ && this.LIZJ == c1717500ugb.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1717500ugb.LIZLLL) && this.LJ == c1717500ugb.LJ && this.LJFF == c1717500ugb.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExposureInputDrawerState(inputString=");
        sb.append(this.LIZ);
        sb.append(", isEditing=");
        sb.append(this.LIZIZ);
        sb.append(", sendBtnGoneAnimating=");
        sb.append(this.LIZJ);
        sb.append(", curSelectedChannelType=");
        sb.append(this.LIZLLL);
        sb.append(", curInputType=");
        sb.append(this.LJ);
        sb.append(", curPanelType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1717500ugb(int i, String str, int i2, boolean z, boolean z2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = num;
        this.LJ = i;
        this.LJFF = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1717500ugb(int i, String str, int i2, boolean z, Integer num, int i3) {
        int i4 = i2;
        int i5 = i;
        boolean z2 = z;
        this((i3 & 16) != 0 ? 4 : i5, (i3 & 1) != 0 ? null : str, (i3 & 32) != 0 ? -1 : i4, (i3 & 2) != 0 ? false : z2, false, (i3 & 8) == 0 ? num : null);
    }

    public static C1717500ugb LIZ(C1717500ugb c1717500ugb, String str, boolean z, boolean z2, Integer num, int i, int i2, int i3) {
        int i4 = i2;
        int i5 = i;
        Integer num2 = num;
        boolean z3 = z2;
        boolean z4 = z;
        String str2 = str;
        if ((i3 & 1) != 0) {
            str2 = c1717500ugb.LIZ;
        }
        if ((i3 & 2) != 0) {
            z4 = c1717500ugb.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            z3 = c1717500ugb.LIZJ;
        }
        if ((i3 & 8) != 0) {
            num2 = c1717500ugb.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            i5 = c1717500ugb.LJ;
        }
        if ((i3 & 32) != 0) {
            i4 = c1717500ugb.LJFF;
        }
        return new C1717500ugb(i5, str2, i4, z4, z3, num2);
    }
}
