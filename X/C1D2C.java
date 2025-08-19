package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2C, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2C {
    public final Aweme LIZ;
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
        if (obj instanceof C1D2C) {
            return CheckNpe.checkEqual(((C1D2C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendUserListManager$RecommendUserData:%s,%s,%s,%s", LIZ());
    }

    public C1D2C(Aweme aweme, String enterFrom, String tabName, String previousPage) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ = aweme;
        this.LIZIZ = enterFrom;
        this.LIZJ = tabName;
        this.LIZLLL = previousPage;
    }
}
