package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.026Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C026Z {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("cel")
    public final String LIZIZ;

    @SerializedName("value")
    public final String LIZJ;

    @SerializedName("valueCel")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C026Z) {
            return CheckNpe.checkEqual(((C026Z) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NormalizePolicyDetail:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public C026Z() {
        this("", null, null, null);
    }

    public C026Z(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
