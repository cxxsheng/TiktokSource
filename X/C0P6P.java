package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6P, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6P {
    public final String LIZ;
    public final String LIZIZ;
    public final C0P7H LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0P6P) {
            return CheckNpe.checkEqual(((C0P6P) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IRTCRemoteStreamInfoParam:%s,%s,%s", LIZ());
    }

    public C0P6P(String roomId, String userId, C0P7H streamIndex) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        this.LIZ = roomId;
        this.LIZIZ = userId;
        this.LIZJ = streamIndex;
    }
}
