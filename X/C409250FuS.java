package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409250FuS {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("interval")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C409250FuS) {
            return CheckNpe.checkEqual(((C409250FuS) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CameraDirtyDetectConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C409250FuS() {
        this(false, 1200L);
    }

    public C409250FuS(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
