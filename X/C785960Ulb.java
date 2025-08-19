package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ulb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785960Ulb extends AbstractC786750Ums {
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785960Ulb) {
            return CheckNpe.checkEqual(((C785960Ulb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Event$MAIN_HEAVY:%s", LIZ());
    }

    public C785960Ulb(boolean z) {
        super(4);
        this.LIZJ = z;
    }
}
