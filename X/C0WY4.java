package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WY4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WY4 {

    @SerializedName("entry_id")
    public final String LIZ;

    @SerializedName("main_title")
    public final String LIZIZ;

    @SerializedName("sub_title")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName("covers_url")
    public final List<String> LJ;

    @SerializedName("top_left_label")
    public final C0WY5 LJFF;

    @SerializedName("author_uid")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WY4)) {
            return false;
        }
        C0WY4 c0wy4 = (C0WY4) obj;
        return Intrinsics.areEqual(this.LIZ, c0wy4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wy4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0wy4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0wy4.LIZLLL) && Intrinsics.areEqual(this.LJ, c0wy4.LJ) && Intrinsics.areEqual(this.LJFF, c0wy4.LJFF) && Intrinsics.areEqual(this.LJI, c0wy4.LJI);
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
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        C0WY5 c0wy5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c0wy5 == null ? 0 : c0wy5.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletEntryData(entryId=");
        sb.append(this.LIZ);
        sb.append(", mainTitle=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", covers=");
        sb.append(this.LJ);
        sb.append(", topLeftLabel=");
        sb.append(this.LJFF);
        sb.append(", authorUid=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final C0WY5 LJI() {
        return this.LJFF;
    }

    public C0WY4() {
        this(null, null, null, null, null, null, null);
    }

    public C0WY4(String str, String str2, String str3, String str4, List<String> list, C0WY5 c0wy5, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = list;
        this.LJFF = c0wy5;
        this.LJI = str5;
    }
}
