package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20283014Hx {

    @SerializedName("enter_from")
    public final String LIZ;

    @SerializedName("mission_id")
    public final String LIZIZ;

    @SerializedName("item_id")
    public final String LIZJ;

    @SerializedName("author_id")
    public final String LIZLLL;

    @SerializedName("task_name")
    public final String LJ;

    @SerializedName("sponsor_name")
    public final String LJFF;

    @SerializedName("requirements")
    public final List<C399890FfM> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20283014Hx)) {
            return false;
        }
        C20283014Hx c20283014Hx = (C20283014Hx) obj;
        return Intrinsics.areEqual(this.LIZ, c20283014Hx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20283014Hx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20283014Hx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20283014Hx.LIZLLL) && Intrinsics.areEqual(this.LJ, c20283014Hx.LJ) && Intrinsics.areEqual(this.LJFF, c20283014Hx.LJFF) && Intrinsics.areEqual(this.LJI, c20283014Hx.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<C399890FfM> list = this.LJI;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NationalCommerceExtraData(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", missionId=");
        sb.append(this.LIZIZ);
        sb.append(", itemId=");
        sb.append(this.LIZJ);
        sb.append(", authorId=");
        sb.append(this.LIZLLL);
        sb.append(", taskName=");
        sb.append(this.LJ);
        sb.append(", sponsorName=");
        sb.append(this.LJFF);
        sb.append(", requirements=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final List<C399890FfM> LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C20283014Hx() {
        this(null, null, null, null, null, null, null);
    }

    public C20283014Hx(String str, String str2, String str3, String str4, String str5, String str6, List<C399890FfM> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = list;
    }
}
