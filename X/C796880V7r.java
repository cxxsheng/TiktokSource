package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0V7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796880V7r implements C0V3H {
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C796880V7r) {
            return CheckNpe.checkEqual(((C796880V7r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatingWithKeyboardViewState:%s", LIZ());
    }

    public C796880V7r() {
        this(0.0f);
    }

    public C796880V7r(float f) {
        this.LIZ = f;
    }
}
