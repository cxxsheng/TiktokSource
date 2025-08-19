package X;

import com.ss.android.ugc.aweme.visionsearch.model.data.Room;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271641Dp1 extends AbstractC2271651Dp2 {
    public final Room LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2271641Dp1) {
            return CheckNpe.checkEqual(((C2271641Dp1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2271641Dp1(Room commonData, int i, int i2, String queryId, String searchId, String sessionId) {
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(queryId, "queryId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZIZ = commonData;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = queryId;
        this.LJFF = searchId;
        this.LJI = sessionId;
    }
}
