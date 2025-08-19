package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.DislikeStructOpt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08E4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08E4 {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("dislike_dimension_list")
    public List<DislikeStructOpt> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, ? extends Object> LIZJ;

    @SerializedName("log_pb")
    public Map<String, ? extends Object> LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08E4) {
            return CheckNpe.checkEqual(((C08E4) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedDislikeApi$GetDislikePanelKeywordResponse:%s,%s,%s,%s", LIZIZ());
    }

    public final List<DislikeStructOpt> LIZ() {
        return this.LIZIZ;
    }

    public C08E4(int i, List<DislikeStructOpt> dislikeDimensionList, Map<String, ? extends Object> extra, Map<String, ? extends Object> logPb) {
        Intrinsics.checkNotNullParameter(dislikeDimensionList, "dislikeDimensionList");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        this.LIZ = i;
        this.LIZIZ = dislikeDimensionList;
        this.LIZJ = extra;
        this.LIZLLL = logPb;
    }
}
