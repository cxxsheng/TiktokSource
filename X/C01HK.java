package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01HK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HK {
    public final int LIZ;
    public final float LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01HK) {
            return CheckNpe.checkEqual(((C01HK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabScrollStatus:%s,%s,%s", LIZ());
    }

    public C01HK(int i, float f, int i2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = i2;
    }
}
