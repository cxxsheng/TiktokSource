package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UU9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UU9 implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UU9) {
            return CheckNpe.checkEqual(((C0UU9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveInputState:%s", LIZ());
    }

    public C0UU9() {
        this(false);
    }

    public C0UU9(boolean z) {
        this.a = z;
    }
}
