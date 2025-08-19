package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C344001Fb {

    @SerializedName("time_limit")
    public final long LIZ;

    @SerializedName("speed_limit")
    public final int LIZIZ;

    @SerializedName("enable_limit_opt")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C344001Fb) {
            return CheckNpe.checkEqual(((C344001Fb) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BandWidthColdStartOptV2$BandWidthData:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C344001Fb() {
        this(ImSdkSlowDbOpCostLimitSettings.DEFAULT, LivePhotoEditExperiments.DEFAULT, false);
    }

    public C344001Fb(long j, int i, boolean z) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
