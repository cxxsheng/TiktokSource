package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627470sLO extends AbstractC1627460sLN {
    public final C1627370sLE LIZ;
    public final Rect LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1627470sLO) {
            return CheckNpe.checkEqual(((C1627470sLO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShortTermIndicatorEvent$InsertionStarted:%s,%s", LIZIZ());
    }

    @Override // X.AbstractC1627460sLN
    public final C1627370sLE LIZ() {
        return this.LIZ;
    }

    public C1627470sLO(C1627370sLE icon, Rect finalPositionOnScreen) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(finalPositionOnScreen, "finalPositionOnScreen");
        this.LIZ = icon;
        this.LIZIZ = finalPositionOnScreen;
    }
}
