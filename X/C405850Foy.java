package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Foy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405850Foy {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405850Foy) {
            return CheckNpe.checkEqual(((C405850Foy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TarotFlowConfig:%s", LIZ());
    }

    public C405850Foy() {
        this(false);
    }

    public C405850Foy(boolean z) {
        this.LIZ = z;
    }
}
