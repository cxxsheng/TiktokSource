package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408330Fsy {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("has_more")
    public final int LIZIZ;

    @SerializedName("page_view_count")
    public final String LIZJ;

    @SerializedName("log_pb")
    public final LogPbBean LIZLLL;

    @SerializedName("aweme_list")
    public final List<Aweme> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408330Fsy)) {
            return false;
        }
        C408330Fsy c408330Fsy = (C408330Fsy) obj;
        return this.LIZ == c408330Fsy.LIZ && this.LIZIZ == c408330Fsy.LIZIZ && Intrinsics.areEqual(this.LIZJ, c408330Fsy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408330Fsy.LIZLLL) && Intrinsics.areEqual(this.LJ, c408330Fsy.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        List<Aweme> list = this.LJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiStreetFeedResponse(code=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", pageViewCount=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(", poiAwemeList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final LogPbBean LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final List<Aweme> LJ() {
        return this.LJ;
    }

    public C408330Fsy() {
        this(0, 1, "", null, new ArrayList());
    }

    public C408330Fsy(int i, int i2, String str, LogPbBean logPbBean, List<Aweme> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = logPbBean;
        this.LJ = list;
    }
}
