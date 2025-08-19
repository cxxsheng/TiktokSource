package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969810bEe implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969810bEe) {
            return CheckNpe.checkEqual(((C969810bEe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandingDsUIState:%s", LIZ());
    }

    public C969810bEe() {
        this(false);
    }

    public C969810bEe(boolean z) {
        this.a = z;
    }
}
