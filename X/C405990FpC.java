package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405990FpC {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405990FpC) {
            return CheckNpe.checkEqual(((C405990FpC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadMLRecommendUserRequestParams:%s,%s", LIZ());
    }

    public C405990FpC(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
