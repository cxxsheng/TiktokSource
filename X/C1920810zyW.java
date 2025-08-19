package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920810zyW {

    @SerializedName("banner_url")
    public final String LIZ;

    @SerializedName("schema_url")
    public final String LIZIZ;

    @SerializedName("rotation_time")
    public final long LIZJ;

    @SerializedName("exit_time")
    public final int LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("banner_id")
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920810zyW)) {
            return false;
        }
        C1920810zyW c1920810zyW = (C1920810zyW) obj;
        return Intrinsics.areEqual(this.LIZ, c1920810zyW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1920810zyW.LIZIZ) && this.LIZJ == c1920810zyW.LIZJ && this.LIZLLL == c1920810zyW.LIZLLL && Intrinsics.areEqual(this.LJ, c1920810zyW.LJ) && this.LJFF == c1920810zyW.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        int iHashCode3 = str3 != null ? str3.hashCode() : 0;
        long j2 = this.LJFF;
        return ((i + iHashCode3) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyLightBanner(bannerUrl=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", rotationTime=");
        sb.append(this.LIZJ);
        sb.append(", exitTime=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", bannerId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1920810zyW() {
        this(null, null, 0L, 0, null, 0L);
    }

    public C1920810zyW(String str, String str2, long j, int i, String str3, long j2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = str3;
        this.LJFF = j2;
    }
}
