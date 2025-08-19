package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0TFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747930TFk {

    @SerializedName("enable_single_report")
    public final boolean LIZ;

    @SerializedName("single_report_operation_max_time_ms")
    public final long LIZIZ;

    @SerializedName("enable_report")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C747930TFk) {
            return CheckNpe.checkEqual(((C747930TFk) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniPackEditorReportConfigData:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public C747930TFk() {
        this(false, 16L, false);
    }

    public final boolean LIZ() {
        if (!this.LIZ && !this.LIZJ) {
            return false;
        }
        return true;
    }

    public C747930TFk(boolean z, long j, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
    }
}
