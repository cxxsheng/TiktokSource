package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1044, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1044 {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("cover_color")
    public final String LIZIZ;

    @SerializedName("cover_color_type")
    public final Integer LIZJ;

    @SerializedName("shoot_video_schema")
    public final String LIZLLL;

    @SerializedName("cover_color_a")
    public final String LJ;

    @SerializedName("cover_color_b")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1044)) {
            return false;
        }
        AnonymousClass1044 anonymousClass1044 = (AnonymousClass1044) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1044.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1044.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1044.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1044.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1044.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1044.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookModel(bookId=");
        sb.append(this.LIZ);
        sb.append(", coverColor=");
        sb.append(this.LIZIZ);
        sb.append(", colorType=");
        sb.append(this.LIZJ);
        sb.append(", shootVideoSchema=");
        sb.append(this.LIZLLL);
        sb.append(", coverColorA=");
        sb.append(this.LJ);
        sb.append(", coverColorB=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public AnonymousClass1044() {
        this(null, null, null, null, null, null);
    }

    public AnonymousClass1044(String str, String str2, Integer num, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
