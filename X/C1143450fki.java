package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143450fki {

    @SerializedName("android_allow_list")
    public final List<String> LIZ;

    @SerializedName("ios_allow_list")
    public final List<String> LIZIZ;

    @SerializedName("lynx_schema")
    public final String LIZJ;

    @SerializedName("popup_id")
    public final Long LIZLLL;

    @SerializedName("popup_key")
    public final String LJ;

    @SerializedName("pos_url")
    public final List<String> LJFF;

    @SerializedName("ts_expire_ms")
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1143450fki)) {
            return false;
        }
        C1143450fki c1143450fki = (C1143450fki) obj;
        return Intrinsics.areEqual(this.LIZ, c1143450fki.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1143450fki.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1143450fki.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1143450fki.LIZLLL) && Intrinsics.areEqual(this.LJ, c1143450fki.LJ) && Intrinsics.areEqual(this.LJFF, c1143450fki.LJFF) && Intrinsics.areEqual(this.LJI, c1143450fki.LJI);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Long l2 = this.LJI;
        return iHashCode6 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackPopup(android_allow_list=");
        sb.append(this.LIZ);
        sb.append(", ios_allow_list=");
        sb.append(this.LIZIZ);
        sb.append(", lynx_schema=");
        sb.append(this.LIZJ);
        sb.append(", popup_id=");
        sb.append(this.LIZLLL);
        sb.append(", popup_key=");
        sb.append(this.LJ);
        sb.append(", pos_url=");
        sb.append(this.LJFF);
        sb.append(", ts_expire_ms=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1143450fki() {
        this(null, null, null, null, null, null, null);
    }

    public C1143450fki(List<String> list, List<String> list2, String str, Long l, String str2, List<String> list3, Long l2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = str;
        this.LIZLLL = l;
        this.LJ = str2;
        this.LJFF = list3;
        this.LJI = l2;
    }
}
