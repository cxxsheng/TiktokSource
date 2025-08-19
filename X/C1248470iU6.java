package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iU6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248470iU6 {

    @SerializedName("event_timeout_mills")
    public final long LIZ;

    @SerializedName("report_delayed_mills")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248470iU6) {
            return CheckNpe.checkEqual(((C1248470iU6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CrpConfig:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C1248470iU6() {
        this(100L, 50L);
    }

    public C1248470iU6(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
