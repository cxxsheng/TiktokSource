package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407520Frf {

    @SerializedName("max_cursor")
    public final long LIZ;

    @SerializedName("has_more")
    public final int LIZIZ;

    @SerializedName("aweme_list")
    public final ArrayList<Aweme> LIZJ;

    @SerializedName("aweme_date")
    public final Map<String, Long> LIZLLL;

    @SerializedName("log_pb")
    public final LogPbBean LJ;

    @SerializedName("status_code")
    public final int LJFF;

    @SerializedName("status_msg")
    public final String LJI;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C407520Frf) {
            return CheckNpe.checkEqual(((C407520Frf) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecentlyAwemeHistoryResponse:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final ArrayList<Aweme> LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public C407520Frf(long j, int i, ArrayList<Aweme> awemeList, Map<String, Long> awemeDate, LogPbBean logPb, int i2, String statusMsg) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(awemeDate, "awemeDate");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = awemeList;
        this.LIZLLL = awemeDate;
        this.LJ = logPb;
        this.LJFF = i2;
        this.LJI = statusMsg;
    }
}
