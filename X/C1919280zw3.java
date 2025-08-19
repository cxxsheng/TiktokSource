package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919280zw3 {

    @SerializedName("is_using")
    public final boolean LIZ;

    @SerializedName("no_click_day")
    public final int LIZIZ;

    @SerializedName("exit_day")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919280zw3) {
            return CheckNpe.checkEqual(((C1919280zw3) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoClickExitFcConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C1919280zw3() {
        this(false, 3, 14);
    }

    public C1919280zw3(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
