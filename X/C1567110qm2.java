package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qm2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567110qm2 {

    @SerializedName("rit")
    public final int LIZ;

    @SerializedName("cid")
    public final Long LIZIZ;

    @SerializedName(Constants.PACKAGE_NAME)
    public final String LIZJ;

    @SerializedName("download_url")
    public final String LIZLLL;

    @SerializedName("log_extra")
    public final String LJ;

    @SerializedName("convert_source")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1567110qm2)) {
            return false;
        }
        C1567110qm2 c1567110qm2 = (C1567110qm2) obj;
        return this.LIZ == c1567110qm2.LIZ && Intrinsics.areEqual(this.LIZIZ, c1567110qm2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1567110qm2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1567110qm2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1567110qm2.LJ) && Intrinsics.areEqual(this.LJFF, c1567110qm2.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Long l = this.LIZIZ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddDownloadOrderParam(rit=");
        sb.append(this.LIZ);
        sb.append(", cid=");
        sb.append(this.LIZIZ);
        sb.append(", packageName=");
        sb.append(this.LIZJ);
        sb.append(", downloadUrl=");
        sb.append(this.LIZLLL);
        sb.append(", logExtra=");
        sb.append(this.LJ);
        sb.append(", convertSource=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public C1567110qm2(int i, Long l, String str, String str2, String str3, Integer num) {
        this.LIZ = i;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = num;
    }
}
