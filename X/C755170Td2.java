package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Td2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755170Td2 {

    @SerializedName("is_from_end")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C755170Td2) {
            return CheckNpe.checkEqual(((C755170Td2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NLENormalEffectAndroidExtra:%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C755170Td2() {
        this(false);
    }

    public C755170Td2(boolean z) {
        this.LIZ = z;
    }
}
