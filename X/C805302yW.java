package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C805302yW {

    @SerializedName("max_count_oneday")
    public final int LIZ;

    @SerializedName("max_count_in_conv")
    public final int LIZIZ;

    @SerializedName("exit_day")
    public final float LIZJ;

    @SerializedName("dismiss_times")
    public final int LIZLLL;

    @SerializedName("intimacy_topx")
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C805302yW) {
            return CheckNpe.checkEqual(((C805302yW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Reminder:%s,%s,%s,%s,%s", LIZ());
    }

    public C805302yW() {
        this(1, 3, 6.0f, 3, 10);
    }

    public C805302yW(int i, int i2, float f, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
