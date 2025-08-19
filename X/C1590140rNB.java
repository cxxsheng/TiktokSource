package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rNB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590140rNB {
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
        if (obj instanceof C1590140rNB) {
            return CheckNpe.checkEqual(((C1590140rNB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageUpdateInfo:%s,%s,%s", LIZ());
    }

    public C1590140rNB(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
