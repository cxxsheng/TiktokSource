package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588310rKE {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1588310rKE) {
            return CheckNpe.checkEqual(((C1588310rKE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublicScreenStatisticsPlugin$MessageInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C1588310rKE(String id, String type, String userId, String username, String serverSendTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(serverSendTime, "serverSendTime");
        this.LIZ = id;
        this.LIZIZ = type;
        this.LIZJ = userId;
        this.LIZLLL = username;
        this.LJ = serverSendTime;
    }
}
