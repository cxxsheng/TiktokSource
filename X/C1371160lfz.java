package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371160lfz implements InterfaceC1371260lg9 {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1371160lfz) {
            return CheckNpe.checkEqual(((C1371160lfz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextMode:%s", LIZ());
    }

    public C1371160lfz(int i) {
        this.LIZ = i;
    }
}
