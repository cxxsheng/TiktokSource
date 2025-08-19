package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136920faB {

    @SerializedName("activity_name")
    public final String LIZ;

    @SerializedName("start_time")
    public final long LIZIZ;

    @SerializedName("end_time")
    public final long LIZJ;

    @SerializedName("resource_type")
    public final int LIZLLL;

    @SerializedName("resource_url")
    public final String LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("click_close_times")
    public final int LJI;

    @SerializedName("click_type")
    public final String LJII;

    @SerializedName("log_extra")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136920faB)) {
            return false;
        }
        C1136920faB c1136920faB = (C1136920faB) obj;
        return Intrinsics.areEqual(this.LIZ, c1136920faB.LIZ) && this.LIZIZ == c1136920faB.LIZIZ && this.LIZJ == c1136920faB.LIZJ && this.LIZLLL == c1136920faB.LIZLLL && Intrinsics.areEqual(this.LJ, c1136920faB.LJ) && Intrinsics.areEqual(this.LJFF, c1136920faB.LJFF) && this.LJI == c1136920faB.LJI && Intrinsics.areEqual(this.LJII, c1136920faB.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1136920faB.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        String str4 = this.LJIIIIZZ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final long LJII() {
        return this.LIZIZ;
    }

    public C1136920faB() {
        this(null, 0L, 0L, 1, null, null, 3, "", null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubFlamePendant(name=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", resourceType=");
        sb.append(this.LIZLLL);
        sb.append(", resourceUrl=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", closeTimes=");
        sb.append(this.LJI);
        sb.append(", clickType='");
        sb.append(this.LJII);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C1136920faB(String str, long j, long j2, int i, String str2, String str3, int i2, String clickType, String str4) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = i2;
        this.LJII = clickType;
        this.LJIIIIZZ = str4;
    }
}
