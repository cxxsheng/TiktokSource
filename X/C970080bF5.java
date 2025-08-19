package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970080bF5 implements State {
    public static final /* synthetic */ int c = 0;
    public final boolean a;
    public final int b = 17;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a), Integer.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C970080bF5) {
            return CheckNpe.checkEqual(((C970080bF5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdReportState:%s,%s", LIZ());
    }

    public C970080bF5(boolean z) {
        this.a = z;
    }
}
