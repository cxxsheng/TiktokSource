package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v13, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730180v13 {

    @SerializedName("user_info")
    public final C968800bD1 LIZ;

    @SerializedName("other_user_info")
    public final C968800bD1 LIZIZ;

    @SerializedName("from_user_info")
    public final C968800bD1 LIZJ;

    @SerializedName("member_user_info")
    public final C968800bD1 LIZLLL;

    @SerializedName("conversation_info")
    public final C1730170v12 LJ;

    @SerializedName("message_info")
    public final C1730190v14 LJFF;

    @SerializedName("conversation_ab_params")
    public final Map<String, Object> LJI;

    @SerializedName("ext")
    public final C263440ADz LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1730180v13)) {
            return false;
        }
        C1730180v13 c1730180v13 = (C1730180v13) obj;
        return Intrinsics.areEqual(this.LIZ, c1730180v13.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1730180v13.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1730180v13.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1730180v13.LIZLLL) && Intrinsics.areEqual(this.LJ, c1730180v13.LJ) && Intrinsics.areEqual(this.LJFF, c1730180v13.LJFF) && Intrinsics.areEqual(this.LJI, c1730180v13.LJI) && Intrinsics.areEqual(this.LJII, c1730180v13.LJII);
    }

    public final int hashCode() {
        C968800bD1 c968800bD1 = this.LIZ;
        int iHashCode = (c968800bD1 == null ? 0 : c968800bD1.hashCode()) * 31;
        C968800bD1 c968800bD12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c968800bD12 == null ? 0 : c968800bD12.hashCode())) * 31;
        C968800bD1 c968800bD13 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c968800bD13 == null ? 0 : c968800bD13.hashCode())) * 31;
        C968800bD1 c968800bD14 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c968800bD14 == null ? 0 : c968800bD14.hashCode())) * 31;
        C1730170v12 c1730170v12 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1730170v12 == null ? 0 : c1730170v12.hashCode())) * 31;
        C1730190v14 c1730190v14 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1730190v14 == null ? 0 : c1730190v14.hashCode())) * 31;
        Map<String, Object> map = this.LJI;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        C263440ADz c263440ADz = this.LJII;
        return iHashCode7 + (c263440ADz != null ? c263440ADz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMHunterClientData(user=");
        sb.append(this.LIZ);
        sb.append(", otherUser=");
        sb.append(this.LIZIZ);
        sb.append(", fromUser=");
        sb.append(this.LIZJ);
        sb.append(", memberUser=");
        sb.append(this.LIZLLL);
        sb.append(", conversation=");
        sb.append(this.LJ);
        sb.append(", message=");
        sb.append(this.LJFF);
        sb.append(", abParams=");
        sb.append(this.LJI);
        sb.append(", ext=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1730180v13() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1730180v13(C968800bD1 c968800bD1, C968800bD1 c968800bD12, C968800bD1 c968800bD13, C968800bD1 c968800bD14, C1730170v12 c1730170v12, C1730190v14 c1730190v14, Map<String, ? extends Object> map, C263440ADz c263440ADz) {
        this.LIZ = c968800bD1;
        this.LIZIZ = c968800bD12;
        this.LIZJ = c968800bD13;
        this.LIZLLL = c968800bD14;
        this.LJ = c1730170v12;
        this.LJFF = c1730190v14;
        this.LJI = map;
        this.LJII = c263440ADz;
    }
}
