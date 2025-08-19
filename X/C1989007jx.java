package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1989007jx {

    @SerializedName("enable")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1989007jx) {
            return CheckNpe.checkEqual(((C1989007jx) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiPlatformSafeConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C1989007jx() {
        this(false);
    }

    public C1989007jx(boolean z) {
        this.LIZ = z;
    }
}
