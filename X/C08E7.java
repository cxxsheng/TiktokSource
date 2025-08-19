package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08E7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08E7 {

    @SerializedName("can_enter")
    public final boolean LIZ;

    @SerializedName("hot_series_id")
    public final String LIZIZ;

    @SerializedName("status_code")
    public final int LIZJ;

    @SerializedName("status_msg")
    public final String LIZLLL;

    @SerializedName("log_pb")
    public LogPbBean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08E7)) {
            return false;
        }
        C08E7 c08e7 = (C08E7) obj;
        return this.LIZ == c08e7.LIZ && Intrinsics.areEqual(this.LIZIZ, c08e7.LIZIZ) && this.LIZJ == c08e7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c08e7.LIZLLL) && Intrinsics.areEqual(this.LJ, c08e7.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LogPbBean logPbBean = this.LJ;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        Map mapLogPbToMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeriesAvailable(canEnter=");
        sb.append(this.LIZ);
        sb.append(", hotSeriesId=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(", statusMsg=");
        sb.append(this.LIZLLL);
        sb.append(", logPb=");
        LogPbBean logPbBean = this.LJ;
        if (logPbBean != null) {
            mapLogPbToMap = logPbBean.logPbToMap();
        } else {
            mapLogPbToMap = null;
        }
        sb.append(mapLogPbToMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C08E7(boolean z, String str, int i, String str2, LogPbBean logPbBean) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = str2;
        this.LJ = logPbBean;
    }
}
