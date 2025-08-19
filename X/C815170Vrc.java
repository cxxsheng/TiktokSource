package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vrc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815170Vrc {
    public final int LIZIZ;
    public final int LIZ = 16;
    public final int LIZJ = 12;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C815170Vrc) {
            return CheckNpe.checkEqual(((C815170Vrc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WarnRiskUIV2:%s,%s,%s", LIZ());
    }

    public C815170Vrc(int i) {
        this.LIZIZ = i;
    }
}
