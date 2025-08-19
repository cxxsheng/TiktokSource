package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615050Nxc {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("format_tpl")
    public final String LIZIZ;

    @SerializedName("font_size")
    public final Float LIZJ;

    @SerializedName("font_color")
    public final String LIZLLL;

    @SerializedName("bg_url")
    public final String LJ;

    @SerializedName("expire_time")
    public final long LJFF;

    @SerializedName("left_second_countdown")
    public final long LJI;

    @SerializedName("countdown_height")
    public final int LJII;

    @SerializedName("countdown_width")
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C615050Nxc)) {
            return false;
        }
        C615050Nxc c615050Nxc = (C615050Nxc) obj;
        return Intrinsics.areEqual(this.LIZ, c615050Nxc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c615050Nxc.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c615050Nxc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c615050Nxc.LIZLLL) && Intrinsics.areEqual(this.LJ, c615050Nxc.LJ) && this.LJFF == c615050Nxc.LJFF && this.LJI == c615050Nxc.LJI && this.LJII == c615050Nxc.LJII && this.LJIIIIZZ == c615050Nxc.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        long j = this.LJFF;
        int i = (iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        return ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountDown(text=");
        sb.append(this.LIZ);
        sb.append(", formatTpl=");
        sb.append(this.LIZIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZJ);
        sb.append(", fontColor=");
        sb.append(this.LIZLLL);
        sb.append(", bgUrl=");
        sb.append(this.LJ);
        sb.append(", expireTime=");
        sb.append(this.LJFF);
        sb.append(", leftSecondCountDown=");
        sb.append(this.LJI);
        sb.append(", countDownHeight=");
        sb.append(this.LJII);
        sb.append(", countDownWidth=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C615050Nxc() {
        this(null, null, null, null, null, 0L, 0L, 18, 48);
    }

    public C615050Nxc(String str, String str2, Float f, String str3, String str4, long j, long j2, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = i;
        this.LJIIIIZZ = i2;
    }
}
