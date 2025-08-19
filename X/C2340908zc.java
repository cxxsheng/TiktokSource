package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2340908zc {

    @SerializedName("success")
    public final Boolean LIZ;

    @SerializedName("log_pb")
    public LogPbBean LIZIZ;

    @SerializedName("data")
    public final C1211450hWO LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2340908zc)) {
            return false;
        }
        C2340908zc c2340908zc = (C2340908zc) obj;
        return Intrinsics.areEqual(this.LIZ, c2340908zc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2340908zc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2340908zc.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        LogPbBean logPbBean = this.LIZIZ;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        C1211450hWO c1211450hWO = this.LIZJ;
        return iHashCode2 + (c1211450hWO != null ? c1211450hWO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiShareInfoResponse(success=");
        sb.append(this.LIZ);
        sb.append(", logPb=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1211450hWO LIZ() {
        return this.LIZJ;
    }

    public C2340908zc() {
        this(null, null, null);
    }

    public C2340908zc(Boolean bool, LogPbBean logPbBean, C1211450hWO c1211450hWO) {
        this.LIZ = bool;
        this.LIZIZ = logPbBean;
        this.LIZJ = c1211450hWO;
    }
}
