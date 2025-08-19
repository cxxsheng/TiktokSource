package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gTI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171090gTI {

    @SerializedName("enable_pull_down_close")
    public boolean LIZ;

    @SerializedName("enable_pull_up_expand")
    public boolean LIZIZ;

    @SerializedName("enable_skip_collapsed")
    public boolean LIZJ;

    @SerializedName("top_slide_label_hide")
    public boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1171090gTI) {
            return CheckNpe.checkEqual(((C1171090gTI) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NonFullSearchSlideConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C1171090gTI() {
        this(false, false, false, false);
    }

    public C1171090gTI(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
