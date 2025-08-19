package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0eaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098510eaE {

    @SerializedName("x")
    public final int LIZ;

    @SerializedName("y")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1098510eaE) {
            return CheckNpe.checkEqual(((C1098510eaE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedBottomBtnFreqItemConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1098510eaE() {
        this(0, 0);
    }

    public C1098510eaE(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
