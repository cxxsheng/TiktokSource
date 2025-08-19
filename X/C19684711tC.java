package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11tC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19684711tC implements DetailPageViewItemProps {
    public final String LIZ;
    public final int LIZIZ;
    public final Float LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<String> LJFF;
    public final String LJI;
    public final C19684911tE LJII;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19684711tC)) {
            return false;
        }
        C19684711tC c19684711tC = (C19684711tC) obj;
        return Intrinsics.areEqual(this.LIZ, c19684711tC.LIZ) && this.LIZIZ == c19684711tC.LIZIZ && Intrinsics.areEqual((Object) this.LIZJ, (Object) c19684711tC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19684711tC.LIZLLL) && Intrinsics.areEqual(this.LJ, c19684711tC.LJ) && Intrinsics.areEqual(this.LJFF, c19684711tC.LJFF) && Intrinsics.areEqual(this.LJI, c19684711tC.LJI) && Intrinsics.areEqual(this.LJII, c19684711tC.LJII);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 4;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Float f = this.LIZJ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C19684911tE c19684911tE = this.LJII;
        return iHashCode6 + (c19684911tE != null ? c19684911tE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderGameDetailInfoProps(ID=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LIZJ);
        sb.append(", name=");
        sb.append(this.LIZLLL);
        sb.append(", icon=");
        sb.append(this.LJ);
        sb.append(", tags=");
        sb.append(this.LJFF);
        sb.append(", shortAdditionalDesc=");
        sb.append(this.LJI);
        sb.append(", notice=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public static C19684711tC LIZJ(C19684711tC c19684711tC, int i, Float f, int i2) {
        String ID;
        String str;
        String str2;
        List<String> list;
        String str3;
        Float f2 = f;
        int i3 = i;
        C19684911tE c19684911tE = null;
        if ((i2 & 1) != 0) {
            ID = c19684711tC.LIZ;
        } else {
            ID = null;
        }
        if ((i2 & 2) != 0) {
            i3 = c19684711tC.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            f2 = c19684711tC.LIZJ;
        }
        if ((i2 & 8) != 0) {
            str = c19684711tC.LIZLLL;
        } else {
            str = null;
        }
        if ((i2 & 16) != 0) {
            str2 = c19684711tC.LJ;
        } else {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            list = c19684711tC.LJFF;
        } else {
            list = null;
        }
        if ((i2 & 64) != 0) {
            str3 = c19684711tC.LJI;
        } else {
            str3 = null;
        }
        if ((i2 & 128) != 0) {
            c19684911tE = c19684711tC.LJII;
        }
        c19684711tC.getClass();
        Intrinsics.checkNotNullParameter(ID, "ID");
        return new C19684711tC(ID, i3, f2, str, str2, list, str3, c19684911tE);
    }

    public C19684711tC(String ID, int i, Float f, String str, String str2, List<String> list, String str3, C19684911tE c19684911tE) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = list;
        this.LJI = str3;
        this.LJII = c19684911tE;
    }
}
