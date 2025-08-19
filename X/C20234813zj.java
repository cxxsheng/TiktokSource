package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20234813zj {

    @SerializedName("mode")
    public final int LIZ;

    @SerializedName("start_times")
    public final Integer[] LIZIZ;

    @SerializedName("end_times")
    public final Integer[] LIZJ;

    @SerializedName("fake_loading_time_in_ms")
    public final int LIZLLL;

    @SerializedName("min_unread_count")
    public final int LJ;

    @SerializedName("def_time")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20234813zj)) {
            return false;
        }
        C20234813zj c20234813zj = (C20234813zj) obj;
        return this.LIZ == c20234813zj.LIZ && Intrinsics.areEqual(this.LIZIZ, c20234813zj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20234813zj.LIZJ) && this.LIZLLL == c20234813zj.LIZLLL && this.LJ == c20234813zj.LJ && this.LJFF == c20234813zj.LJFF;
    }

    public final int hashCode() {
        return (((((((((this.LIZ * 31) + Arrays.hashCode(this.LIZIZ)) * 31) + Arrays.hashCode(this.LIZJ)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRefreshNoRequestConfig(mode=");
        sb.append(this.LIZ);
        sb.append(", startTimes=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", endTimes=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", fakeLoadingTime=");
        sb.append(this.LIZLLL);
        sb.append(", minUnreadCount=");
        sb.append(this.LJ);
        sb.append(", defaultTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final Integer[] LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final Integer[] LJFF() {
        return this.LIZIZ;
    }

    public C20234813zj() {
        this(0, new Integer[]{0}, new Integer[]{2400}, 300, 0, 2400);
    }

    public C20234813zj(int i, Integer[] startTimes, Integer[] endTimes, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(startTimes, "startTimes");
        Intrinsics.checkNotNullParameter(endTimes, "endTimes");
        this.LIZ = i;
        this.LIZIZ = startTimes;
        this.LIZJ = endTimes;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
