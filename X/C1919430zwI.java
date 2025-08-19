package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919430zwI {

    @SerializedName("interval_days")
    public final int LIZ;

    @SerializedName("max_shown")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919430zwI) {
            return CheckNpe.checkEqual(((C1919430zwI) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnableImGuideConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1919430zwI() {
        this(7, 3);
    }

    public C1919430zwI(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
