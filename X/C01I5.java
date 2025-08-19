package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01I5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01I5 {

    @SerializedName("pattern")
    public final String LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01I5) {
            return CheckNpe.checkEqual(((C01I5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdIntentSchemeInterceptConfig:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C01I5() {
        this("", -1);
    }

    public C01I5(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
