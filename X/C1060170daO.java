package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0daO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060170daO implements InterfaceC374110Ees {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final C1060310dac LJ;
    public final int LJFF;

    public C1060170daO() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1060170daO)) {
            return false;
        }
        C1060170daO c1060170daO = (C1060170daO) obj;
        return Intrinsics.areEqual(this.LIZ, c1060170daO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1060170daO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1060170daO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1060170daO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1060170daO.LJ) && this.LJFF == c1060170daO.LJFF;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        C1060310dac c1060310dac = this.LJ;
        return ((iHashCode4 + (c1060310dac != null ? c1060310dac.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullPageBtnState(enterBtnVisibility=");
        sb.append(this.LIZ);
        sb.append(", enterContainerVisibility=");
        sb.append(this.LIZIZ);
        sb.append(", exitBtnVisibility=");
        sb.append(this.LIZJ);
        sb.append(", exitContainerVisibility=");
        sb.append(this.LIZLLL);
        sb.append(", adjustEnterFullPagePosition=");
        sb.append(this.LJ);
        sb.append(", modCount=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1060170daO(int i) {
        this(null, null, null, null, null, 0);
    }

    public C1060170daO(Integer num, Integer num2, Integer num3, Integer num4, C1060310dac c1060310dac, int i) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = c1060310dac;
        this.LJFF = i;
    }

    public static C1060170daO LIZ(C1060170daO c1060170daO, Integer num, Integer num2, C1060310dac c1060310dac, int i, int i2) {
        Integer num3;
        int i3 = i;
        C1060310dac c1060310dac2 = c1060310dac;
        Integer num4 = num2;
        Integer num5 = num;
        if ((i2 & 1) != 0) {
            num5 = c1060170daO.LIZ;
        }
        if ((i2 & 2) != 0) {
            num4 = c1060170daO.LIZIZ;
        }
        Integer num6 = null;
        if ((i2 & 4) != 0) {
            num3 = c1060170daO.LIZJ;
        } else {
            num3 = null;
        }
        if ((i2 & 8) != 0) {
            num6 = c1060170daO.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            c1060310dac2 = c1060170daO.LJ;
        }
        if ((i2 & 32) != 0) {
            i3 = c1060170daO.LJFF;
        }
        c1060170daO.getClass();
        return new C1060170daO(num5, num4, num3, num6, c1060310dac2, i3);
    }
}
