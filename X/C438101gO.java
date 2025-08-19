package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438101gO {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("item_list")
    public List<? extends Aweme> LIZJ;

    @SerializedName("log_pb")
    public final LogPbBean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438101gO)) {
            return false;
        }
        C438101gO c438101gO = (C438101gO) obj;
        return this.LIZ == c438101gO.LIZ && Intrinsics.areEqual(this.LIZIZ, c438101gO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c438101gO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c438101gO.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<? extends Aweme> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeUnreadListResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", awemeList=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> LIZ() {
        return this.LIZJ;
    }

    public final LogPbBean LIZIZ() {
        return this.LIZLLL;
    }

    public C438101gO() {
        this(0, "", null, null);
    }

    public C438101gO(int i, String str, List<? extends Aweme> list, LogPbBean logPbBean) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = logPbBean;
    }
}
