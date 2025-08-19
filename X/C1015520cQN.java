package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0cQN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015520cQN extends AbstractC1015550cQQ {
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1015520cQN) {
            return CheckNpe.checkEqual(((C1015520cQN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverValue$IntType:%s", LIZ());
    }

    public C1015520cQN(int i) {
        this.LIZIZ = i;
    }
}
