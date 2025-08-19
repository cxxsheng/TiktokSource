package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709420uTZ implements State {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public C1709420uTZ() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Boolean.valueOf(this.f)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1709420uTZ) {
            return CheckNpe.checkEqual(((C1709420uTZ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiChooseFuncState:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C1709420uTZ(int i) {
        this(false, true, true, true, false, false);
    }

    public C1709420uTZ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    public static C1709420uTZ LIZ(C1709420uTZ c1709420uTZ, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        boolean z7 = z6;
        boolean z8 = z5;
        boolean z9 = z4;
        boolean z10 = z3;
        boolean z11 = z2;
        boolean z12 = z;
        if ((i & 1) != 0) {
            z12 = c1709420uTZ.a;
        }
        if ((i & 2) != 0) {
            z11 = c1709420uTZ.b;
        }
        if ((i & 4) != 0) {
            z10 = c1709420uTZ.c;
        }
        if ((i & 8) != 0) {
            z9 = c1709420uTZ.d;
        }
        if ((i & 16) != 0) {
            z8 = c1709420uTZ.e;
        }
        if ((i & 32) != 0) {
            z7 = c1709420uTZ.f;
        }
        c1709420uTZ.getClass();
        return new C1709420uTZ(z12, z11, z10, z9, z8, z7);
    }
}
