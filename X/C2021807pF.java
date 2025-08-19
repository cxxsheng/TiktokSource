package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2021807pF {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2021807pF) {
            return CheckNpe.checkEqual(((C2021807pF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemVIPConfig:%s,%s", LIZ());
    }

    public C2021807pF() {
        this(0, false);
    }

    public C2021807pF(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
