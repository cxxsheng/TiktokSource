package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126860fJx {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("icon_width")
    public final int LIZIZ;

    @SerializedName("icon_height")
    public final int LIZJ;

    @SerializedName("icon_margin_left")
    public final int LIZLLL;

    @SerializedName("icon_gravity")
    public final String LJ;

    @SerializedName("default_icon")
    public Integer LJFF;

    @SerializedName("default_icon_color")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126860fJx)) {
            return false;
        }
        C1126860fJx c1126860fJx = (C1126860fJx) obj;
        return Intrinsics.areEqual(this.LIZ, c1126860fJx.LIZ) && this.LIZIZ == c1126860fJx.LIZIZ && this.LIZJ == c1126860fJx.LIZJ && this.LIZLLL == c1126860fJx.LIZLLL && Intrinsics.areEqual(this.LJ, c1126860fJx.LJ) && Intrinsics.areEqual(this.LJFF, c1126860fJx.LJFF) && Intrinsics.areEqual(this.LJI, c1126860fJx.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public C1126860fJx() {
        this(null, 0, 0, 0, null, null, null);
    }

    public final boolean LJI() {
        String str = this.LIZ;
        if ((str == null || str.length() == 0) && this.LJFF == null) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantIcon(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", iconWidth=");
        sb.append(this.LIZIZ);
        sb.append(", iconHeight=");
        sb.append(this.LIZJ);
        sb.append(", iconMarginLeft=");
        sb.append(this.LIZLLL);
        sb.append(", iconGravity=");
        sb.append(this.LJ);
        sb.append(", defaultIcon=");
        sb.append(this.LJFF);
        sb.append(", defaultIconColor=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1126860fJx(String str, int i, int i2, int i3, String str2, Integer num, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = str3;
    }
}
