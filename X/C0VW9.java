package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VW9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VW9 {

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
        if (obj instanceof C0VW9) {
            return CheckNpe.checkEqual(((C0VW9) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FailRemitStrategy:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C0VW9() {
        this(0, 0);
    }

    public C0VW9(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
