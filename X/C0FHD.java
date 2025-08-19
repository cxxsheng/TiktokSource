package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FHD, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHD {
    public final C0FPR LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FHD) {
            return CheckNpe.checkEqual(((C0FHD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageVectorCache$ImageVectorEntry:%s,%s", LIZ());
    }

    public C0FHD(C0FPR c0fpr, int i) {
        this.LIZ = c0fpr;
        this.LIZIZ = i;
    }
}
