package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683440tnf {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1683440tnf) {
            return CheckNpe.checkEqual(((C1683440tnf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoSize:%s,%s", LIZ());
    }

    public C1683440tnf(int i, int i2) {
        float fIntValue;
        this.LIZ = i;
        this.LIZIZ = i2;
        if (Integer.valueOf(i2).intValue() > 0) {
            fIntValue = i / r1.intValue();
        } else {
            fIntValue = 0.0f;
        }
        this.LIZJ = fIntValue;
    }
}
