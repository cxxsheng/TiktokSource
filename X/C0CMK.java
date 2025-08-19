package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CMK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CMK {
    public final InterfaceC639450Ovs LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0CMK) {
            return CheckNpe.checkEqual(((C0CMK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextureSource:%s,%s,%s,%s,%s", LIZ());
    }

    public C0CMK(InterfaceC639450Ovs liveStream, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.LIZ = liveStream;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = j;
    }
}
