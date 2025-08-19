package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020E {

    @SerializedName("has_more")
    public final boolean LIZ;

    @SerializedName("status_code")
    public final int LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    @SerializedName("video_list")
    public final List<C410180Fvx> LIZLLL;

    @SerializedName("water_mark")
    public final long LJ;

    @SerializedName("whole_item_id_list")
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C020E) {
            return CheckNpe.checkEqual(((C020E) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLFeedPreloadResponse:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final List<C410180Fvx> LIZIZ() {
        return this.LIZLLL;
    }

    public C020E(boolean z, int i, String statusMsg, List<C410180Fvx> videoList, long j, String wholeItemIdList) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        Intrinsics.checkNotNullParameter(wholeItemIdList, "wholeItemIdList");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = statusMsg;
        this.LIZLLL = videoList;
        this.LJ = j;
        this.LJFF = wholeItemIdList;
    }
}
