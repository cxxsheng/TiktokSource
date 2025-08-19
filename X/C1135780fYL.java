package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.delegate.UPDATE_TYPE;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135780fYL {
    public C1135960fYd LIZ;
    public final List<C01QK> LIZIZ;
    public final List<Object> LIZJ;
    public final C1134720fWd LIZLLL;
    public final C962390b2g LJ;
    public final Map<String, Object> LJFF;
    public UPDATE_TYPE LJI;
    public float LJII;

    public C1135780fYL() {
        this(null, null, null, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135780fYL)) {
            return false;
        }
        C1135780fYL c1135780fYL = (C1135780fYL) obj;
        return Intrinsics.areEqual(this.LIZ, c1135780fYL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1135780fYL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1135780fYL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1135780fYL.LIZLLL) && Intrinsics.areEqual(this.LJ, c1135780fYL.LJ) && Intrinsics.areEqual(this.LJFF, c1135780fYL.LJFF) && this.LJI == c1135780fYL.LJI && Float.compare(this.LJII, c1135780fYL.LJII) == 0;
    }

    public final int hashCode() {
        C1135960fYd c1135960fYd = this.LIZ;
        int iHashCode = (c1135960fYd == null ? 0 : c1135960fYd.hashCode()) * 31;
        List<C01QK> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C1134720fWd c1134720fWd = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1134720fWd == null ? 0 : c1134720fWd.hashCode())) * 31;
        C962390b2g c962390b2g = this.LJ;
        int iHashCode5 = (iHashCode4 + (c962390b2g == null ? 0 : c962390b2g.hashCode())) * 31;
        Map<String, Object> map = this.LJFF;
        return ((((iHashCode5 + (map != null ? map.hashCode() : 0)) * 31) + this.LJI.hashCode()) * 31) + Float.floatToIntBits(this.LJII);
    }

    public final int LIZ() {
        C1136010fYi c1136010fYi;
        C1135960fYd c1135960fYd = this.LIZ;
        if (c1135960fYd != null && (c1136010fYi = c1135960fYd.LIZIZ) != null) {
            return c1136010fYi.LIZ;
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonPendantData(triggerRule=");
        sb.append(this.LIZ);
        sb.append(", pageDataList=");
        sb.append(this.LIZIZ);
        sb.append(", triggerScene=");
        sb.append(this.LIZJ);
        sb.append(", uiData=");
        sb.append(this.LIZLLL);
        sb.append(", pendantCommonConfig=");
        sb.append(this.LJ);
        sb.append(", extraData=");
        sb.append(this.LJFF);
        sb.append(", updateType=");
        sb.append(this.LJI);
        sb.append(", currentProgress=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1135780fYL(C1135960fYd c1135960fYd, List list, C1134720fWd c1134720fWd, C962390b2g c962390b2g, Map map, int i) {
        UPDATE_TYPE updateType;
        c1135960fYd = (i & 1) != 0 ? null : c1135960fYd;
        list = (i & 2) != 0 ? null : list;
        c1134720fWd = (i & 8) != 0 ? null : c1134720fWd;
        c962390b2g = (i & 16) != 0 ? null : c962390b2g;
        map = (i & 32) != 0 ? null : map;
        if ((i & 64) != 0) {
            updateType = UPDATE_TYPE.UPDATE_TYPE_PENDANT_DONE_READ;
        } else {
            updateType = null;
        }
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        this.LIZ = c1135960fYd;
        this.LIZIZ = list;
        this.LIZJ = null;
        this.LIZLLL = c1134720fWd;
        this.LJ = c962390b2g;
        this.LJFF = map;
        this.LJI = updateType;
        this.LJII = 0.0f;
    }
}
