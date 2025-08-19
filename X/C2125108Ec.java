package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2125108Ec {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("log_pb")
    public final LogPbBean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2125108Ec)) {
            return false;
        }
        C2125108Ec c2125108Ec = (C2125108Ec) obj;
        return Intrinsics.areEqual(this.LIZ, c2125108Ec.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2125108Ec.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2125108Ec.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2125108Ec.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        return iHashCode3 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeInflowSchemaResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogPbBean LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public C2125108Ec() {
        this(null, null, null, null);
    }

    public C2125108Ec(Integer num, String str, String str2, LogPbBean logPbBean) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = logPbBean;
    }
}
