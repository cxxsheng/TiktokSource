package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GYV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GYV {

    @SerializedName("threshold")
    public final int LIZ;

    @SerializedName("rate")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GYV) {
            return CheckNpe.checkEqual(((C0GYV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VSearchRequestOptExpStrategy:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C0GYV() {
        this(0, 0);
    }

    public C0GYV(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
