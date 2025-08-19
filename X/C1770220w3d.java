package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770220w3d {
    public final List<String> LIZ;
    public final List<Integer> LIZIZ;
    public final List<Integer> LIZJ;
    public final List<String> LIZLLL;
    public final List<Integer> LJ;
    public final List<Integer> LJFF;
    public final List<Float> LJI;
    public final List<C965030b6w> LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1770220w3d)) {
            return false;
        }
        C1770220w3d c1770220w3d = (C1770220w3d) obj;
        return Intrinsics.areEqual(this.LIZ, c1770220w3d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1770220w3d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1770220w3d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1770220w3d.LIZLLL) && Intrinsics.areEqual(this.LJ, c1770220w3d.LJ) && Intrinsics.areEqual(this.LJFF, c1770220w3d.LJFF) && Intrinsics.areEqual(this.LJI, c1770220w3d.LJI) && Intrinsics.areEqual(this.LJII, c1770220w3d.LJII) && this.LJIIIIZZ == c1770220w3d.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Float> list4 = this.LJI;
        return ((((iHashCode4 + (list4 != null ? list4.hashCode() : 0)) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEInitData(videoFilePaths=");
        sb.append(this.LIZ);
        sb.append(", vTrimIns=");
        sb.append(this.LIZIZ);
        sb.append(", vTrimOuts=");
        sb.append(this.LIZJ);
        sb.append(", audioFilePaths=");
        sb.append(this.LIZLLL);
        sb.append(", aTrimIns=");
        sb.append(this.LJ);
        sb.append(", aTrimOuts=");
        sb.append(this.LJFF);
        sb.append(", speed=");
        sb.append(this.LJI);
        sb.append(", canvasList=");
        sb.append(this.LJII);
        sb.append(", fitCenter=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1770220w3d(List videoFilePaths, List vTrimIns, List vTrimOuts, List list, List list2, List list3, List list4, List canvasList) {
        Intrinsics.checkNotNullParameter(videoFilePaths, "videoFilePaths");
        Intrinsics.checkNotNullParameter(vTrimIns, "vTrimIns");
        Intrinsics.checkNotNullParameter(vTrimOuts, "vTrimOuts");
        Intrinsics.checkNotNullParameter(canvasList, "canvasList");
        this.LIZ = videoFilePaths;
        this.LIZIZ = vTrimIns;
        this.LIZJ = vTrimOuts;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = list4;
        this.LJII = canvasList;
        this.LJIIIIZZ = true;
    }
}
