package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Kg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527760Kg7 {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C527760Kg7) {
            return CheckNpe.checkEqual(((C527760Kg7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HeaderViewUploadStatus:%s,%s", LIZ());
    }

    public C527760Kg7(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
