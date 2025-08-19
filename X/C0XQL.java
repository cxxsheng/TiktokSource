package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQL {

    @SerializedName("version")
    public final long LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("start_time")
    public final long LIZJ;

    @SerializedName("end_time")
    public final long LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("need_login")
    public final boolean LJFF;

    @SerializedName("business_id")
    public final String LJI;

    @SerializedName("necessary_open_sidebar")
    public final boolean LJII;

    @SerializedName("enter_from")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XQL)) {
            return false;
        }
        C0XQL c0xql = (C0XQL) obj;
        return this.LIZ == c0xql.LIZ && Intrinsics.areEqual(this.LIZIZ, c0xql.LIZIZ) && this.LIZJ == c0xql.LIZJ && this.LIZLLL == c0xql.LIZLLL && Intrinsics.areEqual(this.LJ, c0xql.LJ) && this.LJFF == c0xql.LJFF && Intrinsics.areEqual(this.LJI, c0xql.LJI) && this.LJII == c0xql.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0xql.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.LIZJ;
        long j3 = this.LIZLLL;
        int i2 = (((((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (((i2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str3 = this.LJI;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntryBubbleConfig(version=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", endTime=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", needLogin=");
        sb.append(this.LJFF);
        sb.append(", businessId=");
        sb.append(this.LJI);
        sb.append(", necessaryOpenSidebar=");
        sb.append(this.LJII);
        sb.append(", enterFrom=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZLLL() {
        return this.LJII;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final long LJIIIIZZ() {
        return this.LIZ;
    }

    public C0XQL() {
        this(0L, "", 0L, 0L, null, false, null, false, "");
    }

    public C0XQL(long j, String str, long j2, long j3, String str2, boolean z, String str3, boolean z2, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = str2;
        this.LJFF = z;
        this.LJI = str3;
        this.LJII = z2;
        this.LJIIIIZZ = enterFrom;
    }
}
