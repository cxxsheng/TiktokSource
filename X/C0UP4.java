package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UP4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UP4 {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UP4) {
            return CheckNpe.checkEqual(((C0UP4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvCertHolder$CertTokenInfo:%s,%s", LIZ());
    }

    public C0UP4(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
