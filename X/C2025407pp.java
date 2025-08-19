package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2025407pp {

    @SerializedName("pendant_v2_off")
    public boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2025407pp) {
            return CheckNpe.checkEqual(((C2025407pp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnhanceMainSwitchData:%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2025407pp() {
        this(false);
    }

    public C2025407pp(boolean z) {
        this.LIZ = z;
    }
}
