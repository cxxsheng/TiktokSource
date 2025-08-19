package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hBZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198540hBZ {
    public final AbstractC1198350hBG LIZ;
    public final C1171280gTb LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1198540hBZ) {
            return CheckNpe.checkEqual(((C1198540hBZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoSearchFragmentTabModel:%s,%s", LIZ());
    }

    public C1198540hBZ(AbstractC1198350hBG fragment, C1171280gTb tab) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.LIZ = fragment;
        this.LIZIZ = tab;
    }
}
