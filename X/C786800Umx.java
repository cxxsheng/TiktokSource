package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Umx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786800Umx extends AbstractC786750Ums {
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C786800Umx) {
            return CheckNpe.checkEqual(((C786800Umx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Event$NETWORK_LEVEL_CHANGE:%s", LIZ());
    }

    public C786800Umx(int i) {
        super(9);
        this.LIZJ = i;
    }
}
