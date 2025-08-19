package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C439101gY {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("items")
    public final List<Aweme> LIZIZ;

    @SerializedName("log_pb")
    public final LogPbBean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C439101gY)) {
            return false;
        }
        C439101gY c439101gY = (C439101gY) obj;
        return this.LIZ == c439101gY.LIZ && Intrinsics.areEqual(this.LIZIZ, c439101gY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c439101gY.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<Aweme> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZJ;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSearchAlienCardData(statusCode=");
        sb.append(this.LIZ);
        sb.append(", items=");
        sb.append(this.LIZIZ);
        sb.append(", logPb=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> LIZ() {
        return this.LIZIZ;
    }

    public final LogPbBean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C439101gY() {
        this(0, null, null);
    }

    public C439101gY(int i, List<Aweme> list, LogPbBean logPbBean) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = logPbBean;
    }
}
