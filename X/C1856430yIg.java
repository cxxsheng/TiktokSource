package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856430yIg implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1856430yIg) {
            return CheckNpe.checkEqual(((C1856430yIg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnableImGuideState:%s", LIZ());
    }

    public C1856430yIg() {
        this(false);
    }

    public C1856430yIg(boolean z) {
        this.a = z;
    }
}
