package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423120Gbj {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra LIZJ;

    @SerializedName("log_pb")
    public final LogPb LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C423120Gbj)) {
            return false;
        }
        C423120Gbj c423120Gbj = (C423120Gbj) obj;
        return this.LIZ == c423120Gbj.LIZ && Intrinsics.areEqual(this.LIZIZ, c423120Gbj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c423120Gbj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c423120Gbj.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Extra extra = this.LIZJ;
        int iHashCode2 = (iHashCode + (extra == null ? 0 : extra.hashCode())) * 31;
        LogPb logPb = this.LIZLLL;
        return iHashCode2 + (logPb != null ? logPb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectResult(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Extra LIZ() {
        return this.LIZJ;
    }

    public final LogPb LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C423120Gbj() {
        this(0, null, null, null);
    }

    public C423120Gbj(int i, String str, Extra extra, LogPb logPb) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = extra;
        this.LIZLLL = logPb;
    }
}
