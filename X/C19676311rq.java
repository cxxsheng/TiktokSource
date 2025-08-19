package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19676311rq implements DetailPageViewItemProps {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final float LJII;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19676311rq)) {
            return false;
        }
        C19676311rq c19676311rq = (C19676311rq) obj;
        return Intrinsics.areEqual(this.LIZ, c19676311rq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19676311rq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19676311rq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19676311rq.LIZLLL) && Intrinsics.areEqual(this.LJ, c19676311rq.LJ) && Intrinsics.areEqual(this.LJFF, c19676311rq.LJFF) && this.LJI == c19676311rq.LJI && Float.compare(this.LJII, c19676311rq.LJII) == 0;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 54;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return ((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJII);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractionPlayEntranceProps(ID=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", mainIcon=");
        sb.append(this.LIZLLL);
        sb.append(", subIcon=");
        sb.append(this.LJ);
        sb.append(", buttonText=");
        sb.append(this.LJFF);
        sb.append(", layerVisible=");
        sb.append(this.LJI);
        sb.append(", dialogOffset=");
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

    public static C19676311rq LIZJ(C19676311rq c19676311rq, boolean z, float f, int i) {
        String ID;
        String str;
        String str2;
        String str3;
        String str4;
        float f2 = f;
        boolean z2 = z;
        String str5 = null;
        if ((i & 1) != 0) {
            ID = c19676311rq.LIZ;
        } else {
            ID = null;
        }
        if ((i & 2) != 0) {
            str = c19676311rq.LIZIZ;
        } else {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = c19676311rq.LIZJ;
        } else {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = c19676311rq.LIZLLL;
        } else {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = c19676311rq.LJ;
        } else {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = c19676311rq.LJFF;
        }
        if ((i & 64) != 0) {
            z2 = c19676311rq.LJI;
        }
        if ((i & 128) != 0) {
            f2 = c19676311rq.LJII;
        }
        c19676311rq.getClass();
        Intrinsics.checkNotNullParameter(ID, "ID");
        return new C19676311rq(ID, str, str2, str3, str4, str5, z2, f2);
    }

    public C19676311rq(String ID, String str, String str2, String str3, String str4, String str5, boolean z, float f) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = z;
        this.LJII = f;
    }
}
