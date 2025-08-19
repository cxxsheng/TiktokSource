package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.171A, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171A {
    public final long LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public C171A() {
        this(null, null, 0L, 0L, null, null, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C171A) {
            return CheckNpe.checkEqual(((C171A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReserveReplyParms:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C171A(String inviteUserId, String battleAttachedInfo, long j, long j2, String reserveId, String inviteOpenId, int i) {
        String clientAttachedInfo;
        j = (i & 1) != 0 ? 0L : j;
        inviteUserId = (i & 2) != 0 ? "" : inviteUserId;
        j2 = (i & 4) != 0 ? 0L : j2;
        if ((i & 8) != 0) {
            clientAttachedInfo = "";
        } else {
            clientAttachedInfo = null;
        }
        battleAttachedInfo = (i & 16) != 0 ? "" : battleAttachedInfo;
        reserveId = (i & 32) != 0 ? "" : reserveId;
        inviteOpenId = (i & 64) != 0 ? "" : inviteOpenId;
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
        Intrinsics.checkNotNullParameter(battleAttachedInfo, "battleAttachedInfo");
        Intrinsics.checkNotNullParameter(reserveId, "reserveId");
        Intrinsics.checkNotNullParameter(inviteOpenId, "inviteOpenId");
        this.LIZ = j;
        this.LIZIZ = inviteUserId;
        this.LIZJ = j2;
        this.LIZLLL = clientAttachedInfo;
        this.LJ = battleAttachedInfo;
        this.LJFF = reserveId;
        this.LJI = inviteOpenId;
    }
}
