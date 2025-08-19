package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0TLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749550TLq {

    @SerializedName("disable_duration")
    public final int LIZ;

    @SerializedName("long_limit")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C749550TLq) {
            return CheckNpe.checkEqual(((C749550TLq) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumLivePhotoDurationLimit$LivePhotoLimitModel:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C749550TLq() {
        this(UserPublishActiveness.INVALID_VALUE, ReportExperiment.REPORT_RANDOM_MAX);
    }

    public C749550TLq(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
