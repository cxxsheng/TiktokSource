package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970230bFK {

    @SerializedName("image_id")
    public final Long LIZ;

    @SerializedName("level_num")
    public final Long LIZIZ;

    @SerializedName("pet_elf_name")
    public final String LIZJ;

    @SerializedName("avatar")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970230bFK)) {
            return false;
        }
        C970230bFK c970230bFK = (C970230bFK) obj;
        return Intrinsics.areEqual(this.LIZ, c970230bFK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970230bFK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970230bFK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c970230bFK.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetElfImage(imageId=");
        sb.append(this.LIZ);
        sb.append(", levelNum=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", aiAvatar=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C970230bFK() {
        this(null, null, null, null);
    }

    public C970230bFK(Long l, Long l2, String str, String str2) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
