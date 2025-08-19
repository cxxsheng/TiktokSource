package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yWD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864820yWD implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1864820yWD) {
            return CheckNpe.checkEqual(((C1864820yWD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetWorkStatusState:%s", LIZ());
    }

    public C1864820yWD() {
        this(false);
    }

    public C1864820yWD(boolean z) {
        this.a = z;
    }
}
