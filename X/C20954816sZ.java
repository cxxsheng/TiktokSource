package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16sZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20954816sZ {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20954816sZ) {
            return CheckNpe.checkEqual(((C20954816sZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayoutState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20954816sZ(boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, String streamID) {
        Intrinsics.checkNotNullParameter(streamID, "streamID");
        this.LIZ = streamID;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
    }
}
