package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964300b5l {

    @SerializedName("md5")
    public String LIZ;

    @SerializedName("url")
    public String LIZIZ;

    @SerializedName("diff_sdk_version")
    public Integer LIZJ;

    @SerializedName("old_package_md5")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964300b5l)) {
            return false;
        }
        C964300b5l c964300b5l = (C964300b5l) obj;
        return Intrinsics.areEqual(this.LIZ, c964300b5l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964300b5l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964300b5l.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964300b5l.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiffPackageInfoModel(md5=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", diffSdkVersion=");
        sb.append(this.LIZJ);
        sb.append(", oldPackageMd5=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C964300b5l() {
        this(null, null, null, null);
    }

    public C964300b5l(String str, String str2, Integer num, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
    }
}
