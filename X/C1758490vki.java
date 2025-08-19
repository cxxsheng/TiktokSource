package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0vki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758490vki {
    public final int LIZ;
    public final List<C2297411EpU> LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758490vki) {
            return CheckNpe.checkEqual(((C1758490vki) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TablePlugin2$Row:%s,%s,%s", LIZ());
    }

    public C1758490vki(int i, List<C2297411EpU> list, boolean z) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = z;
    }
}
