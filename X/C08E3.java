package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08E3, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08E3 {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("result")
    public ArrayList<C08D0> LIZJ;

    @SerializedName("log_pb")
    public LogPbBean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08E3)) {
            return false;
        }
        C08E3 c08e3 = (C08E3) obj;
        return this.LIZ == c08e3.LIZ && Intrinsics.areEqual(this.LIZIZ, c08e3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c08e3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c08e3.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<C08D0> arrayList = this.LIZJ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSafetyCheckResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", result=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogPbBean LIZ() {
        return this.LIZLLL;
    }

    public final ArrayList<C08D0> LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C08E3() {
        this(0, null, null, null);
    }

    public C08E3(int i, String str, ArrayList<C08D0> arrayList, LogPbBean logPbBean) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = arrayList;
        this.LIZLLL = logPbBean;
    }
}
