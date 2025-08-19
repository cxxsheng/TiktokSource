package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19900212mr extends AbstractC19900512mu {
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19900212mr) {
            return CheckNpe.checkEqual(((C19900212mr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPreviewPageView$GestureEvent$AlphaChange:%s", LIZ());
    }

    public C19900212mr(float f) {
        this.LIZ = f;
    }
}
