package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PW, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PW {

    @SerializedName("hint")
    public final String LIZ;

    @SerializedName("gecko_channel_name")
    public final String LIZIZ;

    @SerializedName("android_res_cdn_url")
    public final String LIZJ;

    @SerializedName("lock_time_threshold")
    public final int LIZLLL;

    @SerializedName("lock_time_countdown")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14PW)) {
            return false;
        }
        C14PW c14pw = (C14PW) obj;
        return Intrinsics.areEqual(this.LIZ, c14pw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14pw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14pw.LIZJ) && this.LIZLLL == c14pw.LIZLLL && this.LJ == c14pw.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnslidableHintResStruct(hintText=");
        sb.append(this.LIZ);
        sb.append(", resChannel=");
        sb.append(this.LIZIZ);
        sb.append(", cdnUrl=");
        sb.append(this.LIZJ);
        sb.append(", lockVideoThreshold=");
        sb.append(this.LIZLLL);
        sb.append(", lockTimeCountdown=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C14PW() {
        this("", "", "", 0, 0);
    }

    public C14PW(String str, String str2, String str3, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
