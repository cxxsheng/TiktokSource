package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627560sLX extends AbstractC1627620sLd {
    public final C1627370sLE LIZ;
    public final Rect LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1627560sLX) {
            return CheckNpe.checkEqual(((C1627560sLX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$Scale:%s,%s", LIZ());
    }

    public C1627560sLX(C1627370sLE icon, Rect rect) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = icon;
        this.LIZIZ = rect;
    }
}
