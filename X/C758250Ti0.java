package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ti0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758250Ti0 {

    @SerializedName("black_threshold")
    public final int LIZ;

    @SerializedName("capture_frame_max_count")
    public final int LIZIZ;

    @SerializedName("capture_frame_duration")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C758250Ti0) {
            return CheckNpe.checkEqual(((C758250Ti0) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlackFrameCheckConfigExperiment$Config:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C758250Ti0() {
        this(20, 3, 3000);
    }

    public C758250Ti0(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
