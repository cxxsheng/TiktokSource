package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bAH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967100bAH {

    @SerializedName("enable_check")
    public final boolean LIZ;

    @SerializedName("delay_time")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C967100bAH) {
            return CheckNpe.checkEqual(((C967100bAH) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoAnchorCheckConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C967100bAH() {
        this(false, 0);
    }

    public C967100bAH(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
