package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067900dmr {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1067900dmr() {
        int i = 0;
        this(i, i, i, 15, i);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1067900dmr) {
            return CheckNpe.checkEqual(((C1067900dmr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockParams:%s,%s,%s,%s", LIZ());
    }

    public C1067900dmr(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1067900dmr(int i, int i2, int i3, int i4, int i5) {
        int i6;
        i = (i4 & 1) != 0 ? -1 : i;
        if ((i4 & 2) != 0) {
            i6 = -1;
        } else {
            i6 = 0;
        }
        this(i, i6, (i4 & 4) != 0 ? -1 : i2, (i4 & 8) != 0 ? -1 : i3);
    }
}
