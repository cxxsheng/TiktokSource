package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2008907nA {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2008907nA) {
            return CheckNpe.checkEqual(((C2008907nA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterChatFirstFrameEvent:%s", LIZ());
    }

    public C2008907nA(long j) {
        this.LIZ = j;
    }
}
