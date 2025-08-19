package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14PT, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PT {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("threshold")
    public final float LIZIZ;

    @SerializedName("max_preload_nums")
    public final int LIZJ;

    @SerializedName("get_msg_to_request")
    public final boolean LIZLLL;

    @SerializedName("expire_internal")
    public final long LJ;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14PT) {
            return CheckNpe.checkEqual(((C14PT) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConvCellSmartPredictExp$SmartPredictConfig:%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final float LJFF() {
        return this.LIZIZ;
    }

    public C14PT() {
        this(false, 0.0f, 0, false, 0L);
    }

    public C14PT(boolean z, float f, int i, boolean z2, long j) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = i;
        this.LIZLLL = z2;
        this.LJ = j;
    }
}
