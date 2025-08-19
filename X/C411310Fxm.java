package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411310Fxm {

    @SerializedName("rate_id_str")
    public final String LIZ;

    @SerializedName("rate_score")
    public final String LIZIZ;

    @SerializedName("create_time")
    public final long LIZJ;

    @SerializedName("user_info")
    public final User LIZLLL;

    @SerializedName("aweme")
    public final Aweme LJ;

    @SerializedName("spu_info")
    public final C411300Fxl LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411310Fxm)) {
            return false;
        }
        C411310Fxm c411310Fxm = (C411310Fxm) obj;
        return Intrinsics.areEqual(this.LIZ, c411310Fxm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c411310Fxm.LIZIZ) && this.LIZJ == c411310Fxm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c411310Fxm.LIZLLL) && Intrinsics.areEqual(this.LJ, c411310Fxm.LJ) && Intrinsics.areEqual(this.LJFF, c411310Fxm.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31;
        Aweme aweme = this.LJ;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        C411300Fxl c411300Fxl = this.LJFF;
        return iHashCode3 + (c411300Fxl != null ? c411300Fxl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRateStruct(rateId=");
        sb.append(this.LIZ);
        sb.append(", rateScore=");
        sb.append(this.LIZIZ);
        sb.append(", createTime=");
        sb.append(this.LIZJ);
        sb.append(", user=");
        sb.append(this.LIZLLL);
        sb.append(", aweme=");
        sb.append(this.LJ);
        sb.append(", spuInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final C411300Fxl LJ() {
        return this.LJFF;
    }

    public final User LJFF() {
        return this.LIZLLL;
    }

    public C411310Fxm(String rateId, String rateScore, long j, User user, Aweme aweme, C411300Fxl c411300Fxl) {
        Intrinsics.checkNotNullParameter(rateId, "rateId");
        Intrinsics.checkNotNullParameter(rateScore, "rateScore");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = rateId;
        this.LIZIZ = rateScore;
        this.LIZJ = j;
        this.LIZLLL = user;
        this.LJ = aweme;
        this.LJFF = c411300Fxl;
    }
}
