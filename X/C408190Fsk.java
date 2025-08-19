package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408190Fsk {

    @SerializedName("msg_id")
    public final long LIZ;

    @SerializedName("conv_id")
    public final String LIZIZ;

    @SerializedName("conv_short_id")
    public final long LIZJ;

    @SerializedName("create_time")
    public final long LIZLLL;

    @SerializedName("conv_type")
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408190Fsk) {
            return CheckNpe.checkEqual(((C408190Fsk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgIdReqModel:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C408190Fsk(long j, String convId, long j2, long j3, int i) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        this.LIZ = j;
        this.LIZIZ = convId;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = i;
    }
}
