package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17o1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21181417o1 {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21181417o1) {
            return CheckNpe.checkEqual(((C21181417o1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RechargeOtherParams:%s,%s,%s", LIZ());
    }

    public C21181417o1(int i, String enoughCallback, int i2) {
        Intrinsics.checkNotNullParameter(enoughCallback, "enoughCallback");
        this.LIZ = i;
        this.LIZIZ = enoughCallback;
        this.LIZJ = i2;
    }
}
