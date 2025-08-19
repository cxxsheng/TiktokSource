package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060P, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060P {

    @SerializedName("enable_new_card_layout")
    public final int LIZ;

    @SerializedName("enable_new_poster_cover")
    public final int LIZIZ;

    @SerializedName("enable_show_supplement_title")
    public final int LIZJ;

    @SerializedName("enable_update_right_card_placeholder_opt")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060P) {
            return CheckNpe.checkEqual(((C060P) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPlatformMicroAppExplainCardConfig:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C060P() {
        this(0, 0, 0, true);
    }

    public C060P(int i, int i2, int i3, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
    }
}
