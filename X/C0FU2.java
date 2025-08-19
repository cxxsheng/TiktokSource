package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FU2, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FU2 {

    @SerializedName("max_depth")
    public int LIZ;

    @SerializedName("timeout")
    public long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FU2) {
            return CheckNpe.checkEqual(((C0FU2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BackgroundMaskConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C0FU2() {
        this(0, 0L);
    }

    public final void LIZLLL() {
        this.LIZ = 8;
    }

    public final void LJ() {
        this.LIZIZ = 300L;
    }

    public C0FU2(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
