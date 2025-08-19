package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Axb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200521Axb {
    public boolean LIZ = false;
    public boolean LIZIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2200521Axb) {
            return CheckNpe.checkEqual(((C2200521Axb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NotificationController$NotificationContext:%s,%s", LIZ());
    }
}
