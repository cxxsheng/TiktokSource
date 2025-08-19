package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471710IVa {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("poll_interval")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471710IVa) {
            return CheckNpe.checkEqual(((C471710IVa) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameLiveProcessImportancePoll:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C471710IVa() {
        this(false, 10L);
    }

    public C471710IVa(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
