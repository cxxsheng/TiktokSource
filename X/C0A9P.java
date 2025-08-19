package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0A9P, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A9P {

    @SerializedName("pattern")
    public final String LIZ;

    @SerializedName("match_type")
    public final int LIZIZ;

    @SerializedName("rules")
    public final List<C1249840iWJ> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0A9P) {
            return CheckNpe.checkEqual(((C0A9P) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BridgeInterceptEntry:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<C1249840iWJ> LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C0A9P() {
        this(null, -1, null);
    }

    public C0A9P(String str, int i, List<C1249840iWJ> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
