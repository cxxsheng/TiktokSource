package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08E2, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08E2 {

    @SerializedName("aweme")
    public final Aweme LIZ;

    @SerializedName("status_code")
    public final int LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    @SerializedName("log_pb")
    public final LogPbBean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08E2)) {
            return false;
        }
        C08E2 c08e2 = (C08E2) obj;
        return Intrinsics.areEqual(this.LIZ, c08e2.LIZ) && this.LIZIZ == c08e2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c08e2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c08e2.LIZLLL);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCardDetailResponse(aweme=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C08E2(Aweme aweme, int i, String str, LogPbBean logPbBean) {
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = logPbBean;
    }
}
