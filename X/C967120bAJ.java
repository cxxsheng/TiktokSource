package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bAJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967120bAJ {

    @SerializedName("delay_time")
    public final int LIZ;

    @SerializedName("delay_type")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C967120bAJ) {
            return CheckNpe.checkEqual(((C967120bAJ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DelayRequestBubbleData:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C967120bAJ() {
        this(0, 0);
    }

    public C967120bAJ(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
