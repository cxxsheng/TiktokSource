package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C105H {
    public final C192304105b LIZ;
    public final C104P LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C105H) {
            return CheckNpe.checkEqual(((C105H) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserHorizontalListModuleConfig:%s,%s", LIZ());
    }

    public C105H(C192304105b recUserHorizontalListViewConfig, C104P recUserConfig) {
        Intrinsics.checkNotNullParameter(recUserHorizontalListViewConfig, "recUserHorizontalListViewConfig");
        Intrinsics.checkNotNullParameter(recUserConfig, "recUserConfig");
        this.LIZ = recUserHorizontalListViewConfig;
        this.LIZIZ = recUserConfig;
    }
}
