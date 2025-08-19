package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mR8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400390mR8 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("default_on")
    public final boolean LIZIZ;

    @SerializedName("button_style")
    public final int LIZJ;

    @SerializedName("ui_style")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1400390mR8) {
            return CheckNpe.checkEqual(((C1400390mR8) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ManualRadioModeExperiment$Config:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public C1400390mR8() {
        this(false, false, 0, 0);
    }

    public C1400390mR8(boolean z, boolean z2, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
