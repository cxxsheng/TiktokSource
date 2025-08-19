package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0y4I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847510y4I implements State {
    public final boolean a;
    public final int b;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a), Integer.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1847510y4I) {
            return CheckNpe.checkEqual(((C1847510y4I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IncentiveMessageTabTopState:%s,%s", LIZ());
    }

    public C1847510y4I() {
        this(false, 0);
    }

    public C1847510y4I(boolean z, int i) {
        this.a = z;
        this.b = i;
    }
}
