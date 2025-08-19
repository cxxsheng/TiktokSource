package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZ4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZ4 {

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("desc")
    public String LIZJ;

    @SerializedName("credit")
    public String LIZLLL;

    @SerializedName("countdown_time")
    public long LJ;

    @SerializedName("icon_url")
    public String LJFF;

    @SerializedName("schema")
    public String LJI;

    @SerializedName("show_details")
    public int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AZ4)) {
            return false;
        }
        C0AZ4 c0az4 = (C0AZ4) obj;
        return Intrinsics.areEqual(this.LIZ, c0az4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0az4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0az4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0az4.LIZLLL) && this.LJ == c0az4.LJ && Intrinsics.areEqual(this.LJFF, c0az4.LJFF) && Intrinsics.areEqual(this.LJI, c0az4.LJI) && this.LJII == c0az4.LJII;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        long j = this.LJ;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        return ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BenefitInfo(type=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", credit=");
        sb.append(this.LIZLLL);
        sb.append(", countDownTime=");
        sb.append(this.LJ);
        sb.append(", iconUrl=");
        sb.append(this.LJFF);
        sb.append(", schema=");
        sb.append(this.LJI);
        sb.append(", showDetails=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C0AZ4() {
        this(0, "", "", "", 0L, "", "", 0);
    }

    public C0AZ4(Integer num, String str, String str2, String str3, long j, String str4, String str5, int i) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = j;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = i;
    }
}
