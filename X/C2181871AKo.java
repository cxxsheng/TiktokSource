package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1AKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181871AKo {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2181871AKo) {
            return CheckNpe.checkEqual(((C2181871AKo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwapStateWrapper:%s,%s,%s", LIZ());
    }

    public C2181871AKo(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
