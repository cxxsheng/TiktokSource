package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01tD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C517601tD {

    @SerializedName("monitor")
    public final boolean LIZ;

    @SerializedName("preload")
    public final boolean LIZIZ;

    @SerializedName("report_main_only")
    public final boolean LIZJ;

    @SerializedName("sample_rate")
    public final float LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C517601tD) {
            return CheckNpe.checkEqual(((C517601tD) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewInflateConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public C517601tD() {
        this(true, false, false, 0.05f);
    }

    public C517601tD(boolean z, boolean z2, boolean z3, float f) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = f;
    }
}
