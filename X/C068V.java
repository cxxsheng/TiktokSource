package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.068V, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C068V {
    public final float LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C068V) {
            return CheckNpe.checkEqual(((C068V) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ZoomRange:%s,%s", LIZ());
    }

    public C068V(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
