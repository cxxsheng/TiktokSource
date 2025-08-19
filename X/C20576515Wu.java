package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15Wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20576515Wu {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20576515Wu) {
            return CheckNpe.checkEqual(((C20576515Wu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoStateViewModel$ProgressData:%s,%s", LIZ());
    }

    public C20576515Wu(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
