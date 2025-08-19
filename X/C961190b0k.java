package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961190b0k {

    @SerializedName("profile_gradient_height_opt")
    public int LIZ;

    @SerializedName("profile_mask_color_opt")
    public int LIZIZ;

    @SerializedName("profile_dark_color_opt")
    public int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961190b0k) {
            return CheckNpe.checkEqual(((C961190b0k) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaskOptConfig:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C961190b0k() {
        this(0, 0, 0);
    }

    public C961190b0k(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
