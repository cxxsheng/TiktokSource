package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BXS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BXS {
    public final C20299214Od LIZ;
    public final C1758810vlE LIZIZ;
    public final C20299214Od LIZJ;
    public final C1758810vlE LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BXS) {
            return CheckNpe.checkEqual(((C1BXS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeTabTitleViewConfig:%s,%s,%s,%s", LIZ());
    }

    public C1BXS(C20299214Od topTabTitleTextColor, C1758810vlE topTabTitleViewAlpha, C20299214Od bottomTabTitleTextColor, C1758810vlE bottomTabTitleViewAlpha) {
        Intrinsics.checkNotNullParameter(topTabTitleTextColor, "topTabTitleTextColor");
        Intrinsics.checkNotNullParameter(topTabTitleViewAlpha, "topTabTitleViewAlpha");
        Intrinsics.checkNotNullParameter(bottomTabTitleTextColor, "bottomTabTitleTextColor");
        Intrinsics.checkNotNullParameter(bottomTabTitleViewAlpha, "bottomTabTitleViewAlpha");
        this.LIZ = topTabTitleTextColor;
        this.LIZIZ = topTabTitleViewAlpha;
        this.LIZJ = bottomTabTitleTextColor;
        this.LIZLLL = bottomTabTitleViewAlpha;
    }
}
