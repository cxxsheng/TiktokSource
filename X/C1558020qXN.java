package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qXN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558020qXN {
    public String LIZ;
    public final String LIZIZ;

    public C1558020qXN() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1558020qXN) {
            return CheckNpe.checkEqual(((C1558020qXN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdRouterParams$LogData:%s,%s", LIZ());
    }

    public C1558020qXN(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
    }
}
