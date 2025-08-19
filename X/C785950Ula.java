package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ula, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785950Ula extends AbstractC786750Ums {
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785950Ula) {
            return CheckNpe.checkEqual(((C785950Ula) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Event$DEVICE_IDLE:%s", LIZ());
    }

    public C785950Ula(boolean z) {
        super(7);
        this.LIZJ = z;
    }
}
