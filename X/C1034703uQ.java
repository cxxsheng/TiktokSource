package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03uQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1034703uQ {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("data")
    public final C032F LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1034703uQ) {
            return CheckNpe.checkEqual(((C1034703uQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArithmeticsBean:%s,%s", LIZIZ());
    }

    public final C032F LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1034703uQ() {
        this(0, null);
    }

    public C1034703uQ(int i, C032F c032f) {
        this.LIZ = i;
        this.LIZIZ = c032f;
    }
}
