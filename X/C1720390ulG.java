package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ulG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720390ulG extends C1709290uTM {
    public final boolean a;
    public final int b;
    public final int c;
    public final boolean d;

    public C1720390ulG() {
        this(15);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1720390ulG) {
            return CheckNpe.checkEqual(((C1720390ulG) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadMsgAnchorState:%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1720390ulG(int i) {
        int i2;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(false, i2, 0, false);
    }

    public C1720390ulG(boolean z, int i, int i2, boolean z2) {
        super(0);
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = z2;
    }

    public static C1720390ulG LIZ(C1720390ulG c1720390ulG, boolean z, int i, int i2, boolean z2, int i3) {
        if ((i3 & 1) != 0) {
            z = c1720390ulG.a;
        }
        if ((i3 & 2) != 0) {
            i = c1720390ulG.b;
        }
        if ((i3 & 4) != 0) {
            i2 = c1720390ulG.c;
        }
        if ((i3 & 8) != 0) {
            z2 = c1720390ulG.d;
        }
        c1720390ulG.getClass();
        return new C1720390ulG(z, i, i2, z2);
    }
}
