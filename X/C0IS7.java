package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IS7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IS7 {

    @SerializedName("enable_render_opt")
    public final boolean LIZ;

    @SerializedName("delay_time")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IS7) {
            return CheckNpe.checkEqual(((C0IS7) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmukuRenderOptConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0IS7() {
        this(false, 60000L);
    }

    public C0IS7(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
