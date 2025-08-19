package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404570Fmu {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("mix_height")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404570Fmu) {
            return CheckNpe.checkEqual(((C404570Fmu) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewEntryFoldConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C404570Fmu() {
        this(0, 1762);
    }

    public C404570Fmu(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
