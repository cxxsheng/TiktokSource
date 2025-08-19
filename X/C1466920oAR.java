package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466920oAR extends AbstractC1466910oAQ {
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1466920oAR) {
            return CheckNpe.checkEqual(((C1466920oAR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IXplayPanelService$PanelState$Loading:%s", LIZ());
    }

    public C1466920oAR(float f) {
        this.LIZ = f;
    }
}
