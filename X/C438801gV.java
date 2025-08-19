package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438801gV {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_message")
    public final String LIZIZ;

    @SerializedName("data")
    public final List<C1204680hLT> LIZJ;

    @SerializedName("log_pb")
    public LogPbBean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438801gV)) {
            return false;
        }
        C438801gV c438801gV = (C438801gV) obj;
        return Intrinsics.areEqual(this.LIZ, c438801gV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c438801gV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c438801gV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c438801gV.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<C1204680hLT> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        return iHashCode3 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiLastHistoryItemInfo(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1204680hLT> LIZ() {
        return this.LIZJ;
    }

    public final LogPbBean LIZIZ() {
        return this.LIZLLL;
    }

    public C438801gV() {
        this(null, null, null, null);
    }

    public C438801gV(Integer num, String str, List<C1204680hLT> list, LogPbBean logPbBean) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = logPbBean;
    }
}
