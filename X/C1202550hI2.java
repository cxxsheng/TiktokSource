package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hI2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202550hI2 {

    @SerializedName("image_height")
    public final Integer LIZ;

    @SerializedName("image_width")
    public final Integer LIZIZ;

    @SerializedName("image_uri")
    public final String LIZJ;

    @SerializedName("url_list")
    public final List<String> LIZLLL;

    @SerializedName("video_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1202550hI2)) {
            return false;
        }
        C1202550hI2 c1202550hI2 = (C1202550hI2) obj;
        return Intrinsics.areEqual(this.LIZ, c1202550hI2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1202550hI2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1202550hI2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1202550hI2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1202550hI2.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryImageInfo(imageHeight=");
        sb.append(this.LIZ);
        sb.append(", imageWidth=");
        sb.append(this.LIZIZ);
        sb.append(", imageUri=");
        sb.append(this.LIZJ);
        sb.append(", urlList=");
        sb.append(this.LIZLLL);
        sb.append(", videoId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C1202550hI2() {
        this(null, null, null, null, null);
    }

    public C1202550hI2(Integer num, Integer num2, String str, List<String> list, String str2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = list;
        this.LJ = str2;
    }
}
