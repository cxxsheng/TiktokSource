package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854500XXh {

    @SerializedName("homepage_remote_click_show_enable")
    public final boolean LIZ;

    @SerializedName("homepage_remote_double_click_show_enable")
    public final boolean LIZIZ;

    @SerializedName("homepage_remote_long_click_show_enable")
    public final boolean LIZJ;

    @SerializedName("homepage_remote_panel_auto_dismiss")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C854500XXh) {
            return CheckNpe.checkEqual(((C854500XXh) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomePageControllerExpr$ABConfig:%s,%s,%s,%s", LJ());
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

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C854500XXh() {
        this(false, false, false, false);
    }

    public C854500XXh(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
