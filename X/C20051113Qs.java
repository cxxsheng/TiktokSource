package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13Qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20051113Qs {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20051113Qs) {
            return CheckNpe.checkEqual(((C20051113Qs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CallbackOpt:%s,%s", LIZ());
    }

    public C20051113Qs(int i) {
        boolean zLIZ = C20051213Qt.LIZ(i, 0);
        boolean zLIZ2 = C20051213Qt.LIZ(i, 1);
        this.LIZ = zLIZ;
        this.LIZIZ = zLIZ2;
    }
}
