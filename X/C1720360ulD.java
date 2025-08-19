package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ulD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720360ulD extends C1709290uTM {
    public final boolean a;
    public final long b;
    public final boolean c;

    public C1720360ulD() {
        this(7);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1720360ulD) {
            return CheckNpe.checkEqual(((C1720360ulD) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnreadTipsState:%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C1720360ulD(int i) {
        this(false, 0L, false);
    }

    public C1720360ulD(boolean z, long j, boolean z2) {
        super(0);
        this.a = z;
        this.b = j;
        this.c = z2;
    }

    public static C1720360ulD LIZ(C1720360ulD c1720360ulD, boolean z, long j, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c1720360ulD.a;
        }
        if ((i & 2) != 0) {
            j = c1720360ulD.b;
        }
        if ((i & 4) != 0) {
            z2 = c1720360ulD.c;
        }
        c1720360ulD.getClass();
        return new C1720360ulD(z, j, z2);
    }
}
