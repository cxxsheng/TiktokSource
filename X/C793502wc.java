package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C793502wc {

    @SerializedName("enable_fps")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C793502wc) {
            return CheckNpe.checkEqual(((C793502wc) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2PreviewEntrancePerformanceConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C793502wc() {
        this(false);
    }

    public C793502wc(boolean z) {
        this.LIZ = z;
    }
}
