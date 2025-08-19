package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20977416wD {
    public final AbstractC20975316vs LIZ;
    public final C20978016wJ LIZIZ;
    public final Map<String, C14P6> LIZJ;
    public final List<Long> LIZLLL;
    public final Map<String, Integer> LJ;
    public final Map<String, C776970UTc> LJFF;
    public final C967820bBR LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20977416wD)) {
            return false;
        }
        C20977416wD c20977416wD = (C20977416wD) obj;
        return Intrinsics.areEqual(this.LIZ, c20977416wD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20977416wD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20977416wD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20977416wD.LIZLLL) && Intrinsics.areEqual(this.LJ, c20977416wD.LJ) && Intrinsics.areEqual(this.LJFF, c20977416wD.LJFF) && Intrinsics.areEqual(this.LJI, c20977416wD.LJI);
    }

    public final int hashCode() {
        AbstractC20975316vs abstractC20975316vs = this.LIZ;
        int iHashCode = (abstractC20975316vs == null ? 0 : abstractC20975316vs.hashCode()) * 31;
        C20978016wJ c20978016wJ = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c20978016wJ == null ? 0 : c20978016wJ.hashCode())) * 31;
        Map<String, C14P6> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        List<Long> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Integer> map2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, C776970UTc> map3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (map3 == null ? 0 : map3.hashCode())) * 31;
        C967820bBR c967820bBR = this.LJI;
        return iHashCode6 + (c967820bBR != null ? c967820bBR.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestLayoutSnapShot(uiLayout=");
        sb.append(this.LIZ);
        sb.append(", layoutConfig=");
        sb.append(this.LIZIZ);
        sb.append(", validStream=");
        sb.append(this.LIZJ);
        sb.append(", forwardControl=");
        sb.append(this.LIZLLL);
        sb.append(", anchorPosition=");
        sb.append(this.LJ);
        sb.append(", mainBackupStreamStatus=");
        sb.append(this.LJFF);
        sb.append(", minFrames=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20977416wD(AbstractC20975316vs abstractC20975316vs, C20978016wJ c20978016wJ, Map<String, C14P6> map, List<Long> list, Map<String, Integer> map2, Map<String, C776970UTc> map3, C967820bBR c967820bBR) {
        this.LIZ = abstractC20975316vs;
        this.LIZIZ = c20978016wJ;
        this.LIZJ = map;
        this.LIZLLL = list;
        this.LJ = map2;
        this.LJFF = map3;
        this.LJI = c967820bBR;
    }
}
