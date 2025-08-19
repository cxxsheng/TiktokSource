package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UC8, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UC8 {

    @SerializedName("algorithm")
    public final String LIZ;

    @SerializedName("mask_area")
    public final Integer LIZIZ;

    @SerializedName("mask_ratio")
    public final Integer LIZJ;

    @SerializedName("pic")
    public final String LIZLLL;

    @SerializedName("pic_conf")
    public final String LJ;

    @SerializedName("pic_url")
    public final C0ERR LJFF;

    @SerializedName("pics")
    public final Object LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UC8)) {
            return false;
        }
        C0UC8 c0uc8 = (C0UC8) obj;
        return Intrinsics.areEqual(this.LIZ, c0uc8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uc8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uc8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uc8.LIZLLL) && Intrinsics.areEqual(this.LJ, c0uc8.LJ) && Intrinsics.areEqual(this.LJFF, c0uc8.LJFF) && Intrinsics.areEqual(this.LJI, c0uc8.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C0ERR c0err = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c0err == null ? 0 : c0err.hashCode())) * 31;
        Object obj = this.LJI;
        return iHashCode6 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AfrData(algorithm=");
        sb.append((Object) this.LIZ);
        sb.append(", mask_area=");
        sb.append(this.LIZIZ);
        sb.append(", mask_ratio=");
        sb.append(this.LIZJ);
        sb.append(", pic=");
        sb.append((Object) this.LIZLLL);
        sb.append(", pic_conf=");
        sb.append((Object) this.LJ);
        sb.append(", pic_url=");
        sb.append(this.LJFF);
        sb.append(", pics=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public C0UC8(String str, Integer num, Integer num2, String str2, String str3, C0ERR c0err, Object obj) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = c0err;
        this.LJI = obj;
    }
}
