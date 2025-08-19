package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961880b1r {
    public final int LIZ;
    public boolean LIZIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961880b1r) {
            return CheckNpe.checkEqual(((C961880b1r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AsyncFeedPhotoSubLokiController$ImageShowStatusCheck:%s,%s", LIZ());
    }

    public C961880b1r(int i) {
        this.LIZ = i;
    }
}
