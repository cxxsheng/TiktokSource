package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.17CN, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CN {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17CN) {
            return CheckNpe.checkEqual(((C17CN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StatusBarOption:%s,%s", LIZ());
    }

    public C17CN(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
