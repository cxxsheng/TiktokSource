package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14P2, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14P2 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_vertical_pre_render")
    public final boolean LIZIZ;

    @SerializedName("enable_horizon_pre_render")
    public final boolean LIZJ;

    @SerializedName("wait_surface_to_play")
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14P2) {
            return CheckNpe.checkEqual(((C14P2) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlidesPreRenderConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C14P2() {
        this(false, false, false, false);
    }

    public C14P2(boolean z) {
        this(z, false, false, false);
    }

    public C14P2(boolean z, boolean z2) {
        this(z, z2, false, false);
    }

    public C14P2(boolean z, boolean z2, boolean z3) {
        this(z, z2, z3, false);
    }

    public C14P2(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
