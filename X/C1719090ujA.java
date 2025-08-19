package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ujA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719090ujA {

    @SerializedName("jump_check")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1719090ujA) {
            return CheckNpe.checkEqual(((C1719090ujA) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMMsgPublishConfigSetting$TestConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C1719090ujA() {
        this(false);
    }

    public C1719090ujA(boolean z) {
        this.LIZ = z;
    }
}
