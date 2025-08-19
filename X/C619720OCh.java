package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0OCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619720OCh {

    @SerializedName("day")
    public final int LIZ;

    @SerializedName("max_times")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C619720OCh) {
            return CheckNpe.checkEqual(((C619720OCh) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowRuleModel:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C619720OCh() {
        this(14, 1);
    }

    public C619720OCh(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
