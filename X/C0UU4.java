package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UU4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UU4 implements State {
    public final int a;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UU4) {
            return CheckNpe.checkEqual(((C0UU4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnreadCountState:%s", LIZ());
    }

    public C0UU4() {
        this(0);
    }

    public C0UU4(int i) {
        this.a = i;
    }
}
