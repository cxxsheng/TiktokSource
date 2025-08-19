package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0OV8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OV8 {
    public final int LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OV8) {
            return CheckNpe.checkEqual(((C0OV8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECLiveClearScreenHelper$ClearScreenAction:%s,%s", LIZ());
    }

    public C0OV8(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
