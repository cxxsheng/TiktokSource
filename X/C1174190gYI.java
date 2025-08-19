package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174190gYI {

    @SerializedName("frame_style")
    public final C964430b5y LIZ;

    @SerializedName("arrow_icon_style")
    public final C369601Ox LIZIZ;

    @SerializedName("search_icon_style")
    public final C432001fP LIZJ;

    @SerializedName("action_style")
    public final C964390b5u LIZLLL;

    @SerializedName("clear_style")
    public final C431901fO LJ;

    @SerializedName("scan_style")
    public final C2048307tW LJFF;

    @SerializedName("action_extra")
    public C1174670gZ4 LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1174190gYI)) {
            return false;
        }
        C1174190gYI c1174190gYI = (C1174190gYI) obj;
        return Intrinsics.areEqual(this.LIZ, c1174190gYI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1174190gYI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1174190gYI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1174190gYI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1174190gYI.LJ) && Intrinsics.areEqual(this.LJFF, c1174190gYI.LJFF) && Intrinsics.areEqual(this.LJI, c1174190gYI.LJI);
    }

    public final int hashCode() {
        C964430b5y c964430b5y = this.LIZ;
        int iHashCode = (c964430b5y == null ? 0 : c964430b5y.hashCode()) * 31;
        C369601Ox c369601Ox = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c369601Ox == null ? 0 : c369601Ox.hashCode())) * 31;
        C432001fP c432001fP = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c432001fP == null ? 0 : c432001fP.hashCode())) * 31;
        C964390b5u c964390b5u = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c964390b5u == null ? 0 : c964390b5u.hashCode())) * 31;
        C431901fO c431901fO = this.LJ;
        int iHashCode5 = (iHashCode4 + (c431901fO == null ? 0 : c431901fO.hashCode())) * 31;
        C2048307tW c2048307tW = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c2048307tW == null ? 0 : c2048307tW.hashCode())) * 31;
        C1174670gZ4 c1174670gZ4 = this.LJI;
        return iHashCode6 + (c1174670gZ4 != null ? c1174670gZ4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchStyleConfig(frameStyle=");
        sb.append(this.LIZ);
        sb.append(", arrowIconStyle=");
        sb.append(this.LIZIZ);
        sb.append(", searchIconStyle=");
        sb.append(this.LIZJ);
        sb.append(", actionStyle=");
        sb.append(this.LIZLLL);
        sb.append(", clearStyle=");
        sb.append(this.LJ);
        sb.append(", scanStyle=");
        sb.append(this.LJFF);
        sb.append(", actionExtra=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1174670gZ4 LIZ() {
        return this.LJI;
    }

    public final C964390b5u LIZIZ() {
        return this.LIZLLL;
    }

    public final C964430b5y LIZJ() {
        return this.LIZ;
    }

    public final C2048307tW LIZLLL() {
        return this.LJFF;
    }

    public C1174190gYI() {
        this(null, null, null, null, null, null, null);
    }

    public final void LJ(C1174670gZ4 c1174670gZ4) {
        this.LJI = c1174670gZ4;
    }

    public C1174190gYI(C964430b5y c964430b5y, C369601Ox c369601Ox, C432001fP c432001fP, C964390b5u c964390b5u, C431901fO c431901fO, C2048307tW c2048307tW, C1174670gZ4 c1174670gZ4) {
        this.LIZ = c964430b5y;
        this.LIZIZ = c369601Ox;
        this.LIZJ = c432001fP;
        this.LIZLLL = c964390b5u;
        this.LJ = c431901fO;
        this.LJFF = c2048307tW;
        this.LJI = c1174670gZ4;
    }
}
