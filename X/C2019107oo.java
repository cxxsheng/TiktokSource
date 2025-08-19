package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2019107oo {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("update_timing")
    public int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2019107oo) {
            return CheckNpe.checkEqual(((C2019107oo) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudioOnlyABRTransmissionConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C2019107oo() {
        this(false, 0);
    }

    public C2019107oo(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
