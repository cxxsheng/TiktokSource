package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UW9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UW9 {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("sampleRate")
    public float LIZIZ;

    @SerializedName("needPostCheckBusinessDraw")
    public boolean LIZJ;

    @SerializedName("onlyPostCheckBusinessDraw")
    public boolean LIZLLL;

    @SerializedName("timeOutMills")
    public long LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UW9) {
            return CheckNpe.checkEqual(((C0UW9) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeMonitorConfig:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final float LJ() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public C0UW9() {
        this(true, 1.0f, false, false, 60000L);
    }

    public C0UW9(boolean z, float f, boolean z2, boolean z3, long j) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = j;
    }
}
