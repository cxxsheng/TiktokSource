package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02y3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C802402y3 {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C802402y3) {
            return CheckNpe.checkEqual(((C802402y3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CameraFpsRange:%s,%s", LIZ());
    }

    public C802402y3(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
