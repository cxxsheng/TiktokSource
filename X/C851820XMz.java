package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851820XMz {
    public final List<C851810XMy> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;

    public C851820XMz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C851820XMz)) {
            return false;
        }
        C851820XMz c851820XMz = (C851820XMz) obj;
        return Intrinsics.areEqual(this.LIZ, c851820XMz.LIZ) && this.LIZIZ == c851820XMz.LIZIZ && this.LIZJ == c851820XMz.LIZJ && Intrinsics.areEqual(this.LIZLLL, c851820XMz.LIZLLL) && Intrinsics.areEqual(this.LJ, c851820XMz.LJ) && Intrinsics.areEqual(this.LJFF, c851820XMz.LJFF) && Intrinsics.areEqual(this.LJI, c851820XMz.LJI) && Intrinsics.areEqual(this.LJII, c851820XMz.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c851820XMz.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJII;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIIIIZZ;
        return iHashCode6 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchTextConfig(itemConfigs=");
        sb.append(this.LIZ);
        sb.append(", itemWidth=");
        sb.append(this.LIZIZ);
        sb.append(", itemHeight=");
        sb.append(this.LIZJ);
        sb.append(", backgroundId=");
        sb.append(this.LIZLLL);
        sb.append(", selectorBackground=");
        sb.append(this.LJ);
        sb.append(", selectorWidth=");
        sb.append(this.LJFF);
        sb.append(", selectorHeight=");
        sb.append(this.LJI);
        sb.append(", paddingHorizontal=");
        sb.append(this.LJII);
        sb.append(", paddingVertical=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C851820XMz(List itemConfigs, int i, int i2) {
        Intrinsics.checkNotNullParameter(itemConfigs, "itemConfigs");
        this.LIZ = itemConfigs;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }
}
