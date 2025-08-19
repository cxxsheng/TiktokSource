package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C362801Mh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("app_exit_threshold")
    public final int LIZIZ;

    @SerializedName("reward_per_session")
    public final int LIZJ;

    @SerializedName("show_guide_per_day")
    public final int LIZLLL;

    @SerializedName("timer_cache_size")
    public final int LJ;

    @SerializedName("avoid_aweme_types")
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C362801Mh)) {
            return false;
        }
        C362801Mh c362801Mh = (C362801Mh) obj;
        return this.LIZ == c362801Mh.LIZ && this.LIZIZ == c362801Mh.LIZIZ && this.LIZJ == c362801Mh.LIZJ && this.LIZLLL == c362801Mh.LIZLLL && this.LJ == c362801Mh.LJ && Intrinsics.areEqual(this.LJFF, c362801Mh.LJFF);
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        List<String> list = this.LJFF;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRewardVideoConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", appExitThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", rewardPerSession=");
        sb.append(this.LIZJ);
        sb.append(", showGuidePerDay=");
        sb.append(this.LIZLLL);
        sb.append(", timerCacheSize=");
        sb.append(this.LJ);
        sb.append(", avoidAwemeTypes=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public C362801Mh() {
        this(false, 1000, 1, 5, 5, null);
    }

    public C362801Mh(boolean z, int i, int i2, int i3, int i4, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = list;
    }
}
