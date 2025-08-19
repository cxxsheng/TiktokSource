package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17JL, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17JL {
    public final InterfaceC21050617Jd LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17JL) {
            return CheckNpe.checkEqual(((C17JL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaSpecificationParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C17JL(InterfaceC21050617Jd windowFrame, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(windowFrame, "windowFrame");
        this.LIZ = windowFrame;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
