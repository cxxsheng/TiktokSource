package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627610sLc extends AbstractC1627620sLd {
    public final View LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1627610sLc) {
            return CheckNpe.checkEqual(((C1627610sLc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$PreserveWidth:%s,%s", LIZ());
    }

    public C1627610sLc(View rightmostView, int i) {
        Intrinsics.checkNotNullParameter(rightmostView, "rightmostView");
        this.LIZ = rightmostView;
        this.LIZIZ = i;
    }
}
