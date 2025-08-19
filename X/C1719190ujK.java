package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ujK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719190ujK implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1719190ujK) {
            return CheckNpe.checkEqual(((C1719190ujK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendMsgNlSwitchState:%s", LIZ());
    }

    public C1719190ujK() {
        this(false);
    }

    public C1719190ujK(boolean z) {
        this.a = z;
    }
}
