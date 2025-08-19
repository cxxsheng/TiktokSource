package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fmx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404600Fmx {
    public final boolean LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404600Fmx) {
            return CheckNpe.checkEqual(((C404600Fmx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IESGurdUpdateChannelInfo:%s,%s,%s", LIZ());
    }

    public C404600Fmx(boolean z, long j, String str) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = str;
    }
}
