package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17X1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17X1 {
    public final String LIZ;
    public final int LIZIZ;
    public final C21086617Wz LIZJ;
    public final C296130BcO LIZLLL;
    public final C17X0 LJ;
    public final boolean LJFF;
    public final C21086517Wy LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17X1)) {
            return false;
        }
        C17X1 c17x1 = (C17X1) obj;
        return Intrinsics.areEqual(this.LIZ, c17x1.LIZ) && this.LIZIZ == c17x1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c17x1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c17x1.LIZLLL) && Intrinsics.areEqual(this.LJ, c17x1.LJ) && this.LJFF == c17x1.LJFF && Intrinsics.areEqual(this.LJI, c17x1.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        C296130BcO c296130BcO = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c296130BcO == null ? 0 : c296130BcO.hashCode())) * 31;
        C17X0 c17x0 = this.LJ;
        int iHashCode3 = (((iHashCode2 + (c17x0 == null ? 0 : c17x0.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C21086517Wy c21086517Wy = this.LJI;
        return iHashCode3 + (c21086517Wy != null ? c21086517Wy.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansClubData(clubName=");
        sb.append(this.LIZ);
        sb.append(", level=");
        sb.append(this.LIZIZ);
        sb.append(", fansClubStatus=");
        sb.append(this.LIZJ);
        sb.append(", badge=");
        sb.append(this.LIZLLL);
        sb.append(", guardInfo=");
        sb.append(this.LJ);
        sb.append(", isGroupLive=");
        sb.append(this.LJFF);
        sb.append(", groupLiveInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IImageModel LIZIZ() {
        IImageModel iImageModel;
        List<String> urls;
        C296130BcO c296130BcO = this.LIZLLL;
        if (c296130BcO != null && (iImageModel = c296130BcO.LIZIZ) != null && (urls = iImageModel.getUrls()) != null && (!urls.isEmpty())) {
            return this.LIZLLL.LIZIZ;
        }
        return null;
    }

    public static C17X1 LIZ(C17X1 c17x1, C296130BcO c296130BcO) {
        String clubName = c17x1.LIZ;
        int i = c17x1.LIZIZ;
        C21086617Wz fansClubStatus = c17x1.LIZJ;
        C17X0 c17x0 = c17x1.LJ;
        boolean z = c17x1.LJFF;
        C21086517Wy c21086517Wy = c17x1.LJI;
        Intrinsics.checkNotNullParameter(clubName, "clubName");
        Intrinsics.checkNotNullParameter(fansClubStatus, "fansClubStatus");
        return new C17X1(clubName, i, fansClubStatus, c296130BcO, c17x0, z, c21086517Wy);
    }

    public C17X1(String clubName, int i, C21086617Wz fansClubStatus, C296130BcO c296130BcO, C17X0 c17x0, boolean z, C21086517Wy c21086517Wy) {
        Intrinsics.checkNotNullParameter(clubName, "clubName");
        Intrinsics.checkNotNullParameter(fansClubStatus, "fansClubStatus");
        this.LIZ = clubName;
        this.LIZIZ = i;
        this.LIZJ = fansClubStatus;
        this.LIZLLL = c296130BcO;
        this.LJ = c17x0;
        this.LJFF = z;
        this.LJI = c21086517Wy;
    }
}
