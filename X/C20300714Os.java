package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20300714Os {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20300714Os) {
            return CheckNpe.checkEqual(((C20300714Os) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RenderSize:%s,%s", LIZ());
    }

    public C20300714Os() {
        this(-1, -1);
    }

    public C20300714Os(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
