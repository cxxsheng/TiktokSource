package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785940UlZ extends AbstractC786750Ums {
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785940UlZ) {
            return CheckNpe.checkEqual(((C785940UlZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Event$APPLICATION_BACKGROUND:%s", LIZ());
    }

    public C785940UlZ(boolean z) {
        super(8);
        this.LIZJ = z;
    }
}
