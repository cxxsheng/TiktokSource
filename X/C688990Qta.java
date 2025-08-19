package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Qta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C688990Qta {
    public final boolean LIZ;
    public final float LIZIZ;

    public C688990Qta() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C688990Qta) {
            return CheckNpe.checkEqual(((C688990Qta) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlowMotionGuideConfigure:%s,%s", LIZ());
    }

    public /* synthetic */ C688990Qta(int i) {
        this(false, -1.0f);
    }

    public C688990Qta(boolean z, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
    }
}
