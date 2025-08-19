package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906550zbW {

    @SerializedName("node_tag")
    public final String LIZ;

    @SerializedName("card_type")
    public final String LIZIZ;

    @SerializedName("size_change_info")
    public final C1906540zbV LIZJ;

    @SerializedName("is_after_fmp")
    public boolean LIZLLL;

    @SerializedName("card_inner_detail_info")
    public Map<String, Object> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1906550zbW)) {
            return false;
        }
        C1906550zbW c1906550zbW = (C1906550zbW) obj;
        return Intrinsics.areEqual(this.LIZ, c1906550zbW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1906550zbW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1906550zbW.LIZJ) && this.LIZLLL == c1906550zbW.LIZLLL && Intrinsics.areEqual(this.LJ, c1906550zbW.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.LJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCardSizeChangeRecord(nodeTag=");
        sb.append(this.LIZ);
        sb.append(", subType=");
        sb.append(this.LIZIZ);
        sb.append(", sizeChangeInfo=");
        sb.append(this.LIZJ);
        sb.append(", isAfterFmp=");
        sb.append(this.LIZLLL);
        sb.append(", cardInnerDetailInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZIZ() {
        return this.LJ;
    }

    public final C1906540zbV LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final void LJFF(Map<String, Object> map) {
        this.LJ = map;
    }

    public final void LIZ(Long l) {
        Long lPrevious;
        if (l != null) {
            l.longValue();
            C1906540zbV c1906540zbV = this.LIZJ;
            Long lLIZLLL = c1906540zbV.LIZLLL();
            if (lLIZLLL != null) {
                long jLongValue = lLIZLLL.longValue();
                Long lLIZ = c1906540zbV.LIZ();
                if (lLIZ != null) {
                    if (lLIZ.longValue() < l.longValue()) {
                        c1906540zbV.LJIIIZ(Long.valueOf(l.longValue() - jLongValue));
                        List<Long> list = c1906540zbV.LIZLLL;
                        ListIterator<Long> listIterator = list.listIterator(list.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                lPrevious = listIterator.previous();
                                if (lPrevious.longValue() < l.longValue()) {
                                    break;
                                }
                            } else {
                                lPrevious = null;
                                break;
                            }
                        }
                        Long l2 = lPrevious;
                        if (l2 != null) {
                            c1906540zbV.LJIIIIZZ(Long.valueOf(l.longValue() - l2.longValue()));
                            return;
                        }
                        return;
                    }
                    this.LIZLLL = true;
                }
            }
        }
    }

    public C1906550zbW(String nodeTag, String str, C1906540zbV sizeChangeInfo, boolean z, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(sizeChangeInfo, "sizeChangeInfo");
        this.LIZ = nodeTag;
        this.LIZIZ = str;
        this.LIZJ = sizeChangeInfo;
        this.LIZLLL = z;
        this.LJ = map;
    }
}
