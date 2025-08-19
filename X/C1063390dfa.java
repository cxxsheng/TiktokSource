package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063390dfa {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1063390dfa) {
            return CheckNpe.checkEqual(((C1063390dfa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateAtSpaceHeightParam:%s,%s", LIZ());
    }

    public C1063390dfa(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
