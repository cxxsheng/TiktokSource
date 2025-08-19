package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.05Tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1401005Tp {
    public final boolean LIZ = false;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1401005Tp) {
            return CheckNpe.checkEqual(((C1401005Tp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniSkipEditBottomBarStates:%s,%s", LIZ());
    }

    public C1401005Tp(boolean z) {
        this.LIZIZ = z;
    }
}
