package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ukm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720090ukm implements State {
    public final int a;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1720090ukm) {
            return CheckNpe.checkEqual(((C1720090ukm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleTypingState:%s", LIZ());
    }

    public C1720090ukm() {
        this(0);
    }

    public C1720090ukm(int i) {
        this.a = i;
    }
}
