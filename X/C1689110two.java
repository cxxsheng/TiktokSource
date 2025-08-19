package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0two, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689110two {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1689110two) {
            return CheckNpe.checkEqual(((C1689110two) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandScapeFeedContextInfo:%s,%s,%s,%s", LIZ());
    }

    public C1689110two(String enterFrom, String previousPage, String fromGroupId, String playVideoMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(fromGroupId, "fromGroupId");
        Intrinsics.checkNotNullParameter(playVideoMethod, "playVideoMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = previousPage;
        this.LIZJ = fromGroupId;
        this.LIZLLL = playVideoMethod;
    }
}
