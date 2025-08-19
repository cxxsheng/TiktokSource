package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VWA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWA {

    @SerializedName("counts")
    public int LIZ;

    @SerializedName("days")
    public int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VWA) {
            return CheckNpe.checkEqual(((C0VWA) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkipRemitStrategy:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C0VWA() {
        this(0, 0);
    }

    public C0VWA(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
