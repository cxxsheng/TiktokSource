package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17JN, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17JN {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17JN) {
            return CheckNpe.checkEqual(((C17JN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnInvitedListenerWrapper$InvitingStatus:%s,%s,%s", LIZ());
    }

    public C17JN(String inviteUserId, long j, long j2) {
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        this.LIZ = inviteUserId;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
