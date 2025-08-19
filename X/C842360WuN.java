package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842360WuN {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C842360WuN) {
            return CheckNpe.checkEqual(((C842360WuN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayCtrlVisibleState:%s,%s,%s", LIZIZ());
    }

    public C842360WuN() {
        this(false, false, false);
    }

    public C842360WuN(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }

    public static C842360WuN LIZ(C842360WuN c842360WuN, boolean z, boolean z2, int i) {
        boolean z3;
        if ((i & 1) != 0) {
            z3 = c842360WuN.LIZ;
        } else {
            z3 = false;
        }
        if ((i & 2) != 0) {
            z = c842360WuN.LIZIZ;
        }
        if ((i & 4) != 0) {
            z2 = c842360WuN.LIZJ;
        }
        c842360WuN.getClass();
        return new C842360WuN(z3, z, z2);
    }
}
