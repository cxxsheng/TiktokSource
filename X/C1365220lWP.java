package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lWP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365220lWP {
    public String LIZ;
    public final String LIZIZ;
    public final AbstractC20638615if LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1365220lWP)) {
            return false;
        }
        C1365220lWP c1365220lWP = (C1365220lWP) obj;
        return Intrinsics.areEqual(this.LIZ, c1365220lWP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1365220lWP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1365220lWP.LIZJ) && this.LIZLLL == c1365220lWP.LIZLLL && this.LJ == c1365220lWP.LJ && this.LJFF == c1365220lWP.LJFF && this.LJI == c1365220lWP.LJI && this.LJII == c1365220lWP.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1365220lWP.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIIZZ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pager(title=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", titleTextStyle=");
        sb.append(this.LIZJ);
        sb.append(", needShowDot=");
        sb.append(this.LIZLLL);
        sb.append(", needShowSearch=");
        sb.append(this.LJ);
        sb.append(", needShowSetting=");
        sb.append(this.LJFF);
        sb.append(", needShowArrow=");
        sb.append(this.LJI);
        sb.append(", needShowNotice=");
        sb.append(this.LJII);
        sb.append(", rightIcon=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1365220lWP(String title, String type, AbstractC20638615if titleTextStyle, boolean z, boolean z2, int i) {
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 128) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(titleTextStyle, "titleTextStyle");
        this.LIZ = title;
        this.LIZIZ = type;
        this.LIZJ = titleTextStyle;
        this.LIZLLL = false;
        this.LJ = z;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = z2;
        this.LJIIIIZZ = null;
    }
}
