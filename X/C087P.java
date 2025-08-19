package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087P, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087P {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("template")
    public final ArrayList<C423220Gbt> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra LIZLLL;

    @SerializedName("log_pb")
    public final LogPb LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087P)) {
            return false;
        }
        C087P c087p = (C087P) obj;
        return Intrinsics.areEqual(this.LIZ, c087p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c087p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c087p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c087p.LIZLLL) && Intrinsics.areEqual(this.LJ, c087p.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<C423220Gbt> arrayList = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Extra extra = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (extra == null ? 0 : extra.hashCode())) * 31;
        LogPb logPb = this.LJ;
        return iHashCode4 + (logPb != null ? logPb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergedTemplateDetailResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", template=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", logPb=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogPb LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final ArrayList<C423220Gbt> LIZLLL() {
        return this.LIZJ;
    }

    public C087P() {
        this(null, null, new ArrayList(), null, null);
    }

    public C087P(Integer num, String str, ArrayList<C423220Gbt> arrayList, Extra extra, LogPb logPb) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = arrayList;
        this.LIZLLL = extra;
        this.LJ = logPb;
    }
}
