package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iP0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245310iP0 implements C0ITF {
    public final boolean a;
    public final boolean b;
    public final int c;

    public C1245310iP0() {
        this(false, false, 0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b), Integer.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1245310iP0) {
            return CheckNpe.checkEqual(((C1245310iP0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShieldInfo:%s,%s,%s", LIZ());
    }

    public C1245310iP0(boolean z, boolean z2, int i, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        z2 = (i2 & 2) != 0 ? false : z2;
        i = (i2 & 4) != 0 ? 0 : i;
        this.a = z;
        this.b = z2;
        this.c = i;
    }
}
