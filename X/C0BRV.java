package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0BRV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BRV {
    public final int LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0BRV) {
            return CheckNpe.checkEqual(((C0BRV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollInfo:%s,%s", LIZ());
    }

    public C0BRV() {
        this(0, 0.0f);
    }

    public C0BRV(int i, float f) {
        this.LIZ = i;
        this.LIZIZ = f;
    }
}
