package X;

import android.widget.FrameLayout;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2031007qj {
    public final FrameLayout.LayoutParams LIZ = null;
    public final int LIZIZ = -1;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2031007qj) {
            return CheckNpe.checkEqual(((C2031007qj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActivationPendantModel:%s,%s", LIZ());
    }
}
