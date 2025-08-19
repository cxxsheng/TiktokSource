package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1794806tj {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public String LJI;
    public boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1794806tj) {
            return CheckNpe.checkEqual(((C1794806tj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendToFriendsParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1794806tj() {
        this("0", 0L, "", "", "", "");
    }

    public C1794806tj(String anchorId, long j, String enterFromMerge, String enterMethod, String isFans, String requestId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(isFans, "isFans");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = anchorId;
        this.LIZIZ = j;
        this.LIZJ = enterFromMerge;
        this.LIZLLL = enterMethod;
        this.LJ = isFans;
        this.LJFF = requestId;
        this.LJI = "";
    }
}
