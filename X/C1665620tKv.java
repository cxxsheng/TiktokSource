package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665620tKv {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final C1665700tL3 LJ = new Object() { // from class: X.0tL3
    };

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1665620tKv) {
            return CheckNpe.checkEqual(((C1665620tKv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContainerPosition:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0tL3] */
    public C1665620tKv(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
