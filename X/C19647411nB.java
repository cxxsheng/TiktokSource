package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19647411nB extends C19624411jT {
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final Long LJFF;
    public final int LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final Float LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19647411nB)) {
            return false;
        }
        C19647411nB c19647411nB = (C19647411nB) obj;
        return Intrinsics.areEqual(this.LIZIZ, c19647411nB.LIZIZ) && this.LIZJ == c19647411nB.LIZJ && this.LIZLLL == c19647411nB.LIZLLL && Intrinsics.areEqual(this.LJ, c19647411nB.LJ) && Intrinsics.areEqual(this.LJFF, c19647411nB.LJFF) && this.LJI == c19647411nB.LJI && this.LJII == c19647411nB.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c19647411nB.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c19647411nB.LJIIIZ);
    }

    @Override // X.C19624411jT, com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 8;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZIZ.hashCode() * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode3 = (((((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + this.LJI) * 31) + this.LJII) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LJIIIZ;
        return iHashCode4 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameOrderButtonItemProps(ID=");
        sb.append(this.LIZIZ);
        sb.append(", hasDone=");
        sb.append(this.LIZJ);
        sb.append(", showLoading=");
        sb.append(this.LIZLLL);
        sb.append(", floatType=");
        sb.append(this.LJ);
        sb.append(", supportPlatform=");
        sb.append(this.LJFF);
        sb.append(", totalBtnNumber=");
        sb.append(this.LJI);
        sb.append(", reserveTheme=");
        sb.append(this.LJII);
        sb.append(", subTitle=");
        sb.append(this.LJIIIIZZ);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C19624411jT, com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZIZ;
    }

    public static C19647411nB LIZJ(C19647411nB c19647411nB, boolean z, boolean z2, Float f, int i) {
        String ID;
        String str;
        Long l;
        int i2;
        int i3;
        Float f2 = f;
        boolean z3 = z2;
        boolean z4 = z;
        String str2 = null;
        if ((i & 1) != 0) {
            ID = c19647411nB.LIZIZ;
        } else {
            ID = null;
        }
        if ((i & 2) != 0) {
            z4 = c19647411nB.LIZJ;
        }
        if ((i & 4) != 0) {
            z3 = c19647411nB.LIZLLL;
        }
        if ((i & 8) != 0) {
            str = c19647411nB.LJ;
        } else {
            str = null;
        }
        if ((i & 16) != 0) {
            l = c19647411nB.LJFF;
        } else {
            l = null;
        }
        if ((i & 32) != 0) {
            i2 = c19647411nB.LJI;
        } else {
            i2 = 0;
        }
        if ((i & 64) != 0) {
            i3 = c19647411nB.LJII;
        } else {
            i3 = 0;
        }
        if ((i & 128) != 0) {
            str2 = c19647411nB.LJIIIIZZ;
        }
        if ((i & 256) != 0) {
            f2 = c19647411nB.LJIIIZ;
        }
        c19647411nB.getClass();
        Intrinsics.checkNotNullParameter(ID, "ID");
        return new C19647411nB(ID, z4, z3, str, l, i2, i3, str2, f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19647411nB(String ID, boolean z, boolean z2, String str, Long l, int i, int i2, String str2, Float f) {
        super(i);
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZIZ = ID;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str;
        this.LJFF = l;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = f;
    }
}
