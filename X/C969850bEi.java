package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969850bEi implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969850bEi) {
            return CheckNpe.checkEqual(((C969850bEi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActivateGuideState:%s", LIZ());
    }

    public C969850bEi() {
        this(false);
    }

    public C969850bEi(boolean z) {
        this.a = z;
    }
}
