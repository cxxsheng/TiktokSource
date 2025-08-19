package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919330zw8 {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("inactive_days")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919330zw8) {
            return CheckNpe.checkEqual(((C1919330zw8) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompilationCreationTipV2:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1919330zw8() {
        this(0, 365);
    }

    public C1919330zw8(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
