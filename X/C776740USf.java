package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776740USf {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("post_cost_limit")
    public final long LIZIZ;

    @SerializedName("method_call_cost_limit")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776740USf) {
            return CheckNpe.checkEqual(((C776740USf) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventBusPostMonitorConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C776740USf() {
        this(false, 50L, 5L);
    }

    public C776740USf(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
