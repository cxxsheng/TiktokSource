package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438901gW {

    @SerializedName("related_query_list")
    public final List<C0ADN> LIZ;

    @SerializedName("log_pb")
    public final LogPbBean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438901gW)) {
            return false;
        }
        C438901gW c438901gW = (C438901gW) obj;
        return Intrinsics.areEqual(this.LIZ, c438901gW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c438901gW.LIZIZ);
    }

    public final int hashCode() {
        List<C0ADN> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        LogPbBean logPbBean = this.LIZIZ;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiVideoRSResponse(relatedQueryList=");
        sb.append(this.LIZ);
        sb.append(", logPb=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogPbBean LIZ() {
        return this.LIZIZ;
    }

    public final List<C0ADN> LIZIZ() {
        return this.LIZ;
    }

    public C438901gW() {
        this(null, null);
    }

    public C438901gW(List<C0ADN> list, LogPbBean logPbBean) {
        this.LIZ = list;
        this.LIZIZ = logPbBean;
    }
}
