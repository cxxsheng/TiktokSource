package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0P9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644590P9y {
    public String LIZ;
    public String LIZIZ;

    public C644590P9y() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C644590P9y) {
            return CheckNpe.checkEqual(((C644590P9y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayPodRTCInfo:%s,%s", LIZ());
    }

    public C644590P9y(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
    }
}
