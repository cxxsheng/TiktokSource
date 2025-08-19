package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8R, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8R {

    @SerializedName("image_uri")
    public final String LIZ;

    @SerializedName("image_skey")
    public final String LIZIZ;

    @SerializedName("md5")
    public final String LIZJ;

    @SerializedName("cover_width")
    public final Integer LIZLLL;

    @SerializedName("cover_height")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L8R)) {
            return false;
        }
        C0L8R c0l8r = (C0L8R) obj;
        return Intrinsics.areEqual(this.LIZ, c0l8r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0l8r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0l8r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0l8r.LIZLLL) && Intrinsics.areEqual(this.LJ, c0l8r.LJ);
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
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherPhoto(imageUri=");
        sb.append(this.LIZ);
        sb.append(", imageSkey=");
        sb.append(this.LIZIZ);
        sb.append(", md5=");
        sb.append(this.LIZJ);
        sb.append(", coverWidth=");
        sb.append(this.LIZLLL);
        sb.append(", coverHeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0L8R(String str, String str2, String str3, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
