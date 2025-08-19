package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iNZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244420iNZ {

    @SerializedName("enable_cert_content_break")
    public final boolean LIZ;

    @SerializedName("enable_cert_rule_break")
    public final boolean LIZIZ;

    @SerializedName("enable_cert_content_validation")
    public final boolean LIZJ;

    @SerializedName("context_cleaning_timeinterval")
    public final long LIZLLL;

    @SerializedName("context_cleaning_threshold")
    public final long LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244420iNZ) {
            return CheckNpe.checkEqual(((C1244420iNZ) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BPEAHybridConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public C1244420iNZ() {
        this(false, false, false, 300L, 60L);
    }

    public C1244420iNZ(boolean z, boolean z2, boolean z3, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = j2;
    }
}
