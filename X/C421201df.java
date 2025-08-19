package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421201df {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C420901dc LIZ;

    @SerializedName("item")
    public final C421801dl LIZIZ;

    @SerializedName("log_pb")
    public final C01ZK LIZJ;

    @SerializedName("status_code")
    public final int LIZLLL;

    @SerializedName("status_msg")
    public final String LJ;

    @SerializedName("settings")
    public final C421301dg LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421201df)) {
            return false;
        }
        C421201df c421201df = (C421201df) obj;
        return Intrinsics.areEqual(this.LIZ, c421201df.LIZ) && Intrinsics.areEqual(this.LIZIZ, c421201df.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c421201df.LIZJ) && this.LIZLLL == c421201df.LIZLLL && Intrinsics.areEqual(this.LJ, c421201df.LJ) && Intrinsics.areEqual(this.LJFF, c421201df.LJFF);
    }

    public final int hashCode() {
        C420901dc c420901dc = this.LIZ;
        int iHashCode = (c420901dc == null ? 0 : c420901dc.hashCode()) * 31;
        C421801dl c421801dl = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c421801dl == null ? 0 : c421801dl.hashCode())) * 31;
        C01ZK c01zk = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c01zk == null ? 0 : c01zk.hashCode())) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        C421301dg c421301dg = this.LJFF;
        return iHashCode4 + (c421301dg != null ? c421301dg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JxReeditAnchorResponse(extraInfo=");
        sb.append(this.LIZ);
        sb.append(", itemInfo=");
        sb.append(this.LIZIZ);
        sb.append(", logProtobuf=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", statusMessage=");
        sb.append(this.LJ);
        sb.append(", settings=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C421801dl LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public C421201df(C420901dc c420901dc, C421801dl c421801dl, C01ZK c01zk, int i, String str, C421301dg c421301dg) {
        this.LIZ = c420901dc;
        this.LIZIZ = c421801dl;
        this.LIZJ = c01zk;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = c421301dg;
    }
}
