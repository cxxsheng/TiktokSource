package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748170vU4 {

    @SerializedName("bubble_id")
    public String LIZ;

    @SerializedName("bubble_id_str")
    public String LIZIZ;

    @SerializedName("bubble_name")
    public String LIZJ;

    @SerializedName("bubble_type")
    public Integer LIZLLL;

    @SerializedName("source")
    public Integer LJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LJFF;

    @SerializedName("resource")
    public C964890b6i LJI;

    @SerializedName("user_possession_info")
    public C01QF LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748170vU4)) {
            return false;
        }
        C1748170vU4 c1748170vU4 = (C1748170vU4) obj;
        return Intrinsics.areEqual(this.LIZ, c1748170vU4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1748170vU4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1748170vU4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1748170vU4.LIZLLL) && Intrinsics.areEqual(this.LJ, c1748170vU4.LJ) && Intrinsics.areEqual(this.LJFF, c1748170vU4.LJFF) && Intrinsics.areEqual(this.LJI, c1748170vU4.LJI) && Intrinsics.areEqual(this.LJII, c1748170vU4.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C964890b6i c964890b6i = this.LJI;
        int iHashCode7 = (iHashCode6 + (c964890b6i == null ? 0 : c964890b6i.hashCode())) * 31;
        C01QF c01qf = this.LJII;
        return iHashCode7 + (c01qf != null ? c01qf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleModel(bubbleId=");
        sb.append(this.LIZ);
        sb.append(", bubbleIdString=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleName=");
        sb.append(this.LIZJ);
        sb.append(", bubbleType=");
        sb.append(this.LIZLLL);
        sb.append(", source=");
        sb.append(this.LJ);
        sb.append(", description=");
        sb.append(this.LJFF);
        sb.append(", bubbleResource=");
        sb.append(this.LJI);
        sb.append(", userPossessionInfo=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C964890b6i LIZIZ() {
        return this.LJI;
    }

    public final C01QF LIZJ() {
        return this.LJII;
    }

    public C1748170vU4() {
        this("", "", "", null, null, null, null, null);
    }

    public C1748170vU4(String str, String str2, String str3, Integer num, Integer num2, String str4, C964890b6i c964890b6i, C01QF c01qf) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = str4;
        this.LJI = c964890b6i;
        this.LJII = c01qf;
    }
}
