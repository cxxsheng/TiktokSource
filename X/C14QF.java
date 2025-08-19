package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14QF, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14QF {

    @SerializedName("device_crash_fix")
    public final boolean LIZ;

    @SerializedName("sink_crash_fix")
    public final boolean LIZIZ;

    @SerializedName("release_order_fix")
    public final boolean LIZJ;

    @SerializedName("stop_file_writer_order_fix")
    public final boolean LIZLLL;

    @SerializedName("enable_safe_release_input_stream")
    public final boolean LJ;

    @SerializedName("info_crash_fix")
    public final boolean LJFF;

    @SerializedName("discard_frame_count")
    public final int LJI;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14QF) {
            return CheckNpe.checkEqual(((C14QF) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudioKitCrashConfig:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LIZLLL;
    }

    public C14QF() {
        this(true, true, true, true, true, true, 2);
    }

    public C14QF(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = i;
    }
}
