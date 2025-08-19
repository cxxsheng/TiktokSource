package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407590Frm {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("log_pb")
    public LogPbBean LIZJ;

    @SerializedName("multicast_list")
    public List<C1679440thD> LIZLLL;

    @SerializedName("devices_info")
    public List<C1679500thJ> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407590Frm)) {
            return false;
        }
        C407590Frm c407590Frm = (C407590Frm) obj;
        return this.LIZ == c407590Frm.LIZ && Intrinsics.areEqual(this.LIZIZ, c407590Frm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407590Frm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407590Frm.LIZLLL) && Intrinsics.areEqual(this.LJ, c407590Frm.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        LogPbBean logPbBean = this.LIZJ;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        List<C1679440thD> list = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<C1679500thJ> list2 = this.LJ;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiDeviceResumeHttpResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", logPb=");
        sb.append(this.LIZJ);
        sb.append(", mdrItems=");
        sb.append(this.LIZLLL);
        sb.append(", deviceInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1679500thJ> LIZ() {
        return this.LJ;
    }

    public final LogPbBean LIZIZ() {
        return this.LIZJ;
    }

    public final List<C1679440thD> LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C407590Frm() {
        this(-1, "", null, null, null);
    }

    public C407590Frm(int i, String statusMsg, LogPbBean logPbBean, List<C1679440thD> list, List<C1679500thJ> list2) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        this.LIZ = i;
        this.LIZIZ = statusMsg;
        this.LIZJ = logPbBean;
        this.LIZLLL = list;
        this.LJ = list2;
    }
}
