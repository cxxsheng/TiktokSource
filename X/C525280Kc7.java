package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525280Kc7 {

    @SerializedName("file_status")
    public final int LIZ;

    @SerializedName("uri")
    public final String LIZIZ;

    @SerializedName("url_list")
    public final List<String> LIZJ;

    @SerializedName("url_expire_time")
    public final long LIZLLL;

    @SerializedName("file_expire_time")
    public final long LJ;

    @SerializedName("fetched_time")
    public long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C525280Kc7)) {
            return false;
        }
        C525280Kc7 c525280Kc7 = (C525280Kc7) obj;
        return this.LIZ == c525280Kc7.LIZ && Intrinsics.areEqual(this.LIZIZ, c525280Kc7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c525280Kc7.LIZJ) && this.LIZLLL == c525280Kc7.LIZLLL && this.LJ == c525280Kc7.LJ && this.LJFF == c525280Kc7.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        int i2 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        return i3 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileMeta(status=");
        sb.append(this.LIZ);
        sb.append(", uri=");
        sb.append(this.LIZIZ);
        sb.append(", urlList=");
        sb.append(this.LIZJ);
        sb.append(", urlExpiredAt=");
        sb.append(this.LIZLLL);
        sb.append(", fileExpiredAt=");
        sb.append(this.LJ);
        sb.append(", fetchedTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C525280Kc7() {
        this(0, null, null, 0L, 0L, 0L);
    }

    public final boolean LIZLLL() {
        if (Math.abs(System.currentTimeMillis() - this.LJFF) < SettingsFileMessageConfig.LIZ().LIZ() && this.LIZLLL * 1000 > C539460Kyz.LIZ()) {
            return true;
        }
        return false;
    }

    public final void LJ(long j) {
        this.LJFF = j;
    }

    public C525280Kc7(int i, String str, List<String> list, long j, long j2, long j3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = j3;
    }
}
