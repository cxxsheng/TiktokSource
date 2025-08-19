package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C372801Qd {

    @SerializedName("enable_register_opt")
    public boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C372801Qd) {
            return CheckNpe.checkEqual(((C372801Qd) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DogLifecycleRegisterData:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C372801Qd() {
        this(false);
    }

    public C372801Qd(boolean z) {
        this.LIZ = z;
    }
}
