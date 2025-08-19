package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yZ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866550yZ0 implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1866550yZ0) {
            return CheckNpe.checkEqual(((C1866550yZ0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DBMigrateLoadState:%s", LIZ());
    }

    public C1866550yZ0() {
        this(false);
    }

    public C1866550yZ0(boolean z) {
        this.a = z;
    }
}
