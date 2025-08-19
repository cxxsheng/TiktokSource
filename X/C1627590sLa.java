package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627590sLa extends AbstractC1627620sLd {
    public final List<C1627370sLE> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$Place:%s", this.LIZ);
    }

    public C1627590sLa(List<C1627370sLE> icons) {
        Intrinsics.checkNotNullParameter(icons, "icons");
        this.LIZ = icons;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1627590sLa)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1627590sLa) obj).LIZ}, new Object[]{this.LIZ});
    }
}
