package X;

import com.bytedance.android.anniex.solutions.card.util.DataTypeAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527720pkV {

    @SerializedName("jsb")
    public final Map<String, C781490UeO> LIZ;

    @SerializedName("actions")
    public final Map<String, C781480UeN> LIZIZ;

    @SerializedName("onShow")
    public final C781480UeN LIZJ;

    @SerializedName("onHide")
    public final C781480UeN LIZLLL;

    @SerializedName("onViewLoad")
    public final C781480UeN LJ;

    @SerializedName("data")
    @JsonAdapter(DataTypeAdapter.class)
    public final Map<String, Object> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1527720pkV)) {
            return false;
        }
        C1527720pkV c1527720pkV = (C1527720pkV) obj;
        return Intrinsics.areEqual(this.LIZ, c1527720pkV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1527720pkV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1527720pkV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1527720pkV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1527720pkV.LJ) && Intrinsics.areEqual(this.LJFF, c1527720pkV.LJFF);
    }

    public final int hashCode() {
        Map<String, C781490UeO> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, C781480UeN> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        C781480UeN c781480UeN = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c781480UeN == null ? 0 : c781480UeN.hashCode())) * 31;
        C781480UeN c781480UeN2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c781480UeN2 == null ? 0 : c781480UeN2.hashCode())) * 31;
        C781480UeN c781480UeN3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c781480UeN3 == null ? 0 : c781480UeN3.hashCode())) * 31;
        Map<String, Object> map3 = this.LJFF;
        return iHashCode5 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MetaContent(jsb=");
        sb.append(this.LIZ);
        sb.append(", actions=");
        sb.append(this.LIZIZ);
        sb.append(", onShow=");
        sb.append(this.LIZJ);
        sb.append(", onHide=");
        sb.append(this.LIZLLL);
        sb.append(", onViewLoad=");
        sb.append(this.LJ);
        sb.append(", data=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C781480UeN> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LJFF;
    }

    public final Map<String, C781490UeO> LIZJ() {
        return this.LIZ;
    }

    public final C781480UeN LIZLLL() {
        return this.LIZLLL;
    }

    public final C781480UeN LJ() {
        return this.LIZJ;
    }

    public final C781480UeN LJFF() {
        return this.LJ;
    }

    public C1527720pkV() {
        this(null, null, null, null, null, null);
    }

    public C1527720pkV(Map<String, C781490UeO> map, Map<String, C781480UeN> map2, C781480UeN c781480UeN, C781480UeN c781480UeN2, C781480UeN c781480UeN3, Map<String, ? extends Object> map3) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = c781480UeN;
        this.LIZLLL = c781480UeN2;
        this.LJ = c781480UeN3;
        this.LJFF = map3;
    }
}
