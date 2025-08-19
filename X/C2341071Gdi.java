package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341071Gdi {

    @SerializedName("animation_key")
    public final String LIZ;

    @SerializedName("click_expired_time_stamp")
    public long LIZIZ;

    @SerializedName("skip_expired_time_stamp")
    public long LIZJ;

    @SerializedName("total_played_times")
    public int LIZLLL;

    @SerializedName("temp_total_played_times")
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341071Gdi)) {
            return false;
        }
        C2341071Gdi c2341071Gdi = (C2341071Gdi) obj;
        return Intrinsics.areEqual(this.LIZ, c2341071Gdi.LIZ) && this.LIZIZ == c2341071Gdi.LIZIZ && this.LIZJ == c2341071Gdi.LIZJ && this.LIZLLL == c2341071Gdi.LIZLLL && this.LJ == c2341071Gdi.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalAtmosphereInfo(animationKey=");
        sb.append(this.LIZ);
        sb.append(", clickExpiredTimeStamp=");
        sb.append(this.LIZIZ);
        sb.append(", skipExpiredTimeStamp=");
        sb.append(this.LIZJ);
        sb.append(", totalPlayedTimes=");
        sb.append(this.LIZLLL);
        sb.append(", tempTotalPlayedTimes=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C2341071Gdi() {
        this("", 0L, 0L, 0, 0);
    }

    public final void LJ(long j) {
        this.LIZIZ = j;
    }

    public final void LJFF(long j) {
        this.LIZJ = j;
    }

    public final void LJI(int i) {
        this.LJ = i;
    }

    public final void LJII(int i) {
        this.LIZLLL = i;
    }

    public C2341071Gdi(String str, long j, long j2, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
