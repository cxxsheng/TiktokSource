package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967110bAI {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_time")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C967110bAI) {
            return CheckNpe.checkEqual(((C967110bAI) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMReadStateDisplayPvExp$Config:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C967110bAI() {
        this(true, 1000L);
    }

    public C967110bAI(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
