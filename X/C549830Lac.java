package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549830Lac {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("format")
    public final String LIZIZ;

    @SerializedName("image_expire_second")
    public final long LIZJ;

    @SerializedName("tpl")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C549830Lac)) {
            return false;
        }
        C549830Lac c549830Lac = (C549830Lac) obj;
        return Intrinsics.areEqual(this.LIZ, c549830Lac.LIZ) && Intrinsics.areEqual(this.LIZIZ, c549830Lac.LIZIZ) && this.LIZJ == c549830Lac.LIZJ && Intrinsics.areEqual(this.LIZLLL, c549830Lac.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LIZLLL;
        return i + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuildParam(oid=");
        sb.append(this.LIZ);
        sb.append(", format=");
        sb.append(this.LIZIZ);
        sb.append(", validTimeSecond=");
        sb.append(this.LIZJ);
        sb.append(", tpl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public C549830Lac() {
        this(null, null, 0L, "%s://%v/%v~%v");
    }

    public C549830Lac(String str, String str2, long j) {
        this(str, str2, j, "%s://%v/%v~%v");
    }

    public C549830Lac(String str, String str2, long j, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = str3;
    }
}
