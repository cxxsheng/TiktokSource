package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409790FvK {
    public final float LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C409790FvK) {
            return CheckNpe.checkEqual(((C409790FvK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlphaChangeEvent:%s,%s", LIZ());
    }

    public C409790FvK(float f, boolean z) {
        this.LIZ = f;
        this.LIZIZ = z;
    }
}
