package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627550sLW extends AbstractC1627620sLd {
    public final List<C1627370sLE> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1627550sLW) {
            return CheckNpe.checkEqual(((C1627550sLW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$Shift:%s,%s", LIZ());
    }

    public C1627550sLW(List<C1627370sLE> icons, int i) {
        Intrinsics.checkNotNullParameter(icons, "icons");
        this.LIZ = icons;
        this.LIZIZ = i;
    }
}
