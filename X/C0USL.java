package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USL {

    @SerializedName("max_show_count")
    public final int LIZ;

    @SerializedName("show_interval")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USL) {
            return CheckNpe.checkEqual(((C0USL) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GreetConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C0USL() {
        this(3, 120000L);
    }

    public C0USL(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
