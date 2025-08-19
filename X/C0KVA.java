package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVA {

    @SerializedName("image_url")
    public final String LIZ;

    @SerializedName("image_uri")
    public final String LIZIZ;

    @SerializedName("image_skey")
    public final String LIZJ;

    @SerializedName("md5")
    public final String LIZLLL;
    public final transient String LJ;
    public transient String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KVA)) {
            return false;
        }
        C0KVA c0kva = (C0KVA) obj;
        return Intrinsics.areEqual(this.LIZ, c0kva.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0kva.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0kva.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0kva.LIZLLL) && Intrinsics.areEqual(this.LJ, c0kva.LJ) && Intrinsics.areEqual(this.LJFF, c0kva.LJFF);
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
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PicStruct(imageUrl=");
        sb.append(this.LIZ);
        sb.append(", imageUri=");
        sb.append(this.LIZIZ);
        sb.append(", imageSkey=");
        sb.append(this.LIZJ);
        sb.append(", md5=");
        sb.append(this.LIZLLL);
        sb.append(", decryptedImageUrl=");
        sb.append(this.LJ);
        sb.append(", imagePath=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C0KVA() {
        this("", "", "", "", "", "");
    }

    public C0KVA(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
