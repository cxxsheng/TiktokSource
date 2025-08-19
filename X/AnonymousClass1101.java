package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1101, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1101 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1101) {
            return CheckNpe.checkEqual(((AnonymousClass1101) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CountCheckParam:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public AnonymousClass1101(int i, int i2, String enterFrom, int i3, String type, String logPb, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        this.LIZ = enterFrom;
        this.LIZIZ = type;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = logPb;
    }
}
