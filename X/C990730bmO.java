package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990730bmO {

    @SerializedName("day_range")
    public final int LIZ;

    @SerializedName("guide_times")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C990730bmO) {
            return CheckNpe.checkEqual(((C990730bmO) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchGuideFrequency:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C990730bmO() {
        this(0, 0);
    }

    public C990730bmO(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
