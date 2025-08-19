package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVC {

    @SerializedName("image_uri")
    public final String LIZ;

    @SerializedName("image_skey")
    public final String LIZIZ;

    @SerializedName("md5")
    public final String LIZJ;

    @SerializedName("sense_exercise_pic_enum")
    public final Integer LIZLLL;

    @SerializedName("signature")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KVC)) {
            return false;
        }
        C0KVC c0kvc = (C0KVC) obj;
        return Intrinsics.areEqual(this.LIZ, c0kvc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0kvc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0kvc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0kvc.LIZLLL) && Intrinsics.areEqual(this.LJ, c0kvc.LJ);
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
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PicUpLoadStruct(imageUri=");
        sb.append(this.LIZ);
        sb.append(", imageSkey=");
        sb.append(this.LIZIZ);
        sb.append(", md5=");
        sb.append(this.LIZJ);
        sb.append(", senseExercisePicEnum=");
        sb.append(this.LIZLLL);
        sb.append(", signature=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KVC() {
        this("", "", "", null, "");
    }

    public C0KVC(String str, String str2, String str3, Integer num, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
    }
}
