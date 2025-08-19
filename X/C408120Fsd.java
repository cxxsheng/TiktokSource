package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408120Fsd {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("aweme_list")
    public final List<Aweme> LIZJ;

    @SerializedName("next_cursor")
    public long LIZLLL;

    @SerializedName("has_more")
    public boolean LJ;

    @SerializedName("item_total_count")
    public final int LJFF;

    @SerializedName("log_pb")
    public LogPbBean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408120Fsd)) {
            return false;
        }
        C408120Fsd c408120Fsd = (C408120Fsd) obj;
        return this.LIZ == c408120Fsd.LIZ && Intrinsics.areEqual(this.LIZIZ, c408120Fsd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408120Fsd.LIZJ) && this.LIZLLL == c408120Fsd.LIZLLL && this.LJ == c408120Fsd.LJ && this.LJFF == c408120Fsd.LJFF && Intrinsics.areEqual(this.LJI, c408120Fsd.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<Aweme> list = this.LIZJ;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.LIZLLL;
        int i2 = (((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31;
        LogPbBean logPbBean = this.LJI;
        return i2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeV1PoiApiAmwayFeedResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", awemeList=");
        sb.append(this.LIZJ);
        sb.append(", nextCursor=");
        sb.append(this.LIZLLL);
        sb.append(", hasMore=");
        sb.append(this.LJ);
        sb.append(", itemTotalCount=");
        sb.append(this.LJFF);
        sb.append(", logPb=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final LogPbBean LIZJ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C408120Fsd() {
        this(-1, "", new ArrayList(), 0L, true, 0, new LogPbBean());
    }

    public final void LJFF(boolean z) {
        this.LJ = z;
    }

    public final void LJI(LogPbBean logPbBean) {
        this.LJI = logPbBean;
    }

    public final void LJII(long j) {
        this.LIZLLL = j;
    }

    public C408120Fsd(int i, String str, List<Aweme> list, long j, boolean z, int i2, LogPbBean logPbBean) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = i2;
        this.LJI = logPbBean;
    }
}
