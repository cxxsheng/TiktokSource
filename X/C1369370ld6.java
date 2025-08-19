package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ld6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369370ld6 {
    public final C1369280lcx LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1369370ld6) {
            return CheckNpe.checkEqual(((C1369370ld6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterUIStates$IndicatorParams:%s,%s", LIZ());
    }

    public C1369370ld6(C1369280lcx selectedItem, int i) {
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        this.LIZ = selectedItem;
        this.LIZIZ = i;
    }
}
