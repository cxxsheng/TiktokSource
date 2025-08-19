package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384230EvC {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C384230EvC) {
            return CheckNpe.checkEqual(((C384230EvC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServerFoldControlInfo:%s,%s,%s", LIZ());
    }

    public C384230EvC() {
        this(0, false, 0);
    }

    public C384230EvC(int i, boolean z, int i2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
    }
}
