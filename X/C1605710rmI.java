package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605710rmI {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1605710rmI) {
            return CheckNpe.checkEqual(((C1605710rmI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Mp4ProbeInfo$Size:%s,%s", LIZ());
    }

    public C1605710rmI(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
