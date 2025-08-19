package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21465018sf {

    @SerializedName("enable_main_template_use_forest")
    public final boolean LIZ;

    @SerializedName("enable_component_template_use_forest")
    public final boolean LIZIZ;

    @SerializedName("enable_external_js_use_forest")
    public final boolean LIZJ;

    @SerializedName("enable_preload_main_template")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21465018sf) {
            return CheckNpe.checkEqual(((C21465018sf) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForestConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C21465018sf() {
        this(false, false, false, false);
    }

    public C21465018sf(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
