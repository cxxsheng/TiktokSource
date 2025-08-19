package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958620awb {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("number")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958620awb) {
            return CheckNpe.checkEqual(((C958620awb) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ParallelViewBuildConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C958620awb() {
        this(0, 1);
    }

    public C958620awb(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
