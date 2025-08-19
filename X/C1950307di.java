package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1950307di {

    @SerializedName("is_mid_video_plan")
    public int LIZ;

    @SerializedName("mid_video_plan_cover")
    public String LIZIZ;

    @SerializedName("mid_video_plan_title")
    public String LIZJ;

    @SerializedName("is_original_release")
    public int LIZLLL;

    @SerializedName("is_exclusive_release")
    public int LJ;

    @SerializedName("log_params")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1950307di)) {
            return false;
        }
        C1950307di c1950307di = (C1950307di) obj;
        return this.LIZ == c1950307di.LIZ && Intrinsics.areEqual(this.LIZIZ, c1950307di.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1950307di.LIZJ) && this.LIZLLL == c1950307di.LIZLLL && this.LJ == c1950307di.LJ && Intrinsics.areEqual(this.LJFF, c1950307di.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str3 = this.LJFF;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MidVideoPlanStruct(isMidVideoPlan=");
        sb.append(this.LIZ);
        sb.append(", midVideoPlanCover=");
        sb.append(this.LIZIZ);
        sb.append(", midVideoPlanTitle=");
        sb.append(this.LIZJ);
        sb.append(", isOriginalRelease=");
        sb.append(this.LIZLLL);
        sb.append(", isExclusiveRelease=");
        sb.append(this.LJ);
        sb.append(", logParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1950307di() {
        this(0, null, null, 0, 0, null);
    }

    public C1950307di(int i, String str, String str2, int i2, int i3, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = str3;
    }
}
