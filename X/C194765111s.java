package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194765111s {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194765111s) {
            return CheckNpe.checkEqual(((C194765111s) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VMParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C194765111s(String userId, String secUserId, boolean z, String enterFrom, String insertUnreadUids, String previousPage, int i) {
        insertUnreadUids = (i & 16) != 0 ? "" : insertUnreadUids;
        previousPage = (i & 32) != 0 ? "" : previousPage;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(insertUnreadUids, "insertUnreadUids");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ = userId;
        this.LIZIZ = secUserId;
        this.LIZJ = z;
        this.LIZLLL = enterFrom;
        this.LJ = insertUnreadUids;
        this.LJFF = previousPage;
    }
}
