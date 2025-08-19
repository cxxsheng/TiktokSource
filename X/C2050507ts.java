package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2050507ts {

    @SerializedName("enable_sif_page_remained")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2050507ts) {
            return CheckNpe.checkEqual(((C2050507ts) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SifPageRemainedAbConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C2050507ts() {
        this(false);
    }

    public C2050507ts(boolean z) {
        this.LIZ = z;
    }
}
