package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0h7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195890h7I {

    @SerializedName("border_out_padding")
    public final int LIZ;

    @SerializedName("border_int_padding")
    public final int LIZIZ;

    @SerializedName("border_radius")
    public final float LIZJ;

    @SerializedName("border_min_width")
    public final float LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1195890h7I) {
            return CheckNpe.checkEqual(((C1195890h7I) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BorderConfig:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public C1195890h7I() {
        this(100, 10, 24.0f, 88.0f);
    }

    public C1195890h7I(int i, int i2, float f, float f2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
