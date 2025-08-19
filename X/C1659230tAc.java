package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659230tAc {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1659230tAc) {
            return CheckNpe.checkEqual(((C1659230tAc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoColorData:%s,%s", LIZ());
    }

    public C1659230tAc(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
