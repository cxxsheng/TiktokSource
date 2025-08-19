package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679880thv {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final C1680000ti7 LJ;
    public final C1679930ti0 LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1679880thv) {
            return CheckNpe.checkEqual(((C1679880thv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DescUIV2:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1679880thv(int i, int i2, int i3, int i4, C1680000ti7 headSpan, C1679930ti0 innerTag, int i5) {
        Intrinsics.checkNotNullParameter(headSpan, "headSpan");
        Intrinsics.checkNotNullParameter(innerTag, "innerTag");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = headSpan;
        this.LJFF = innerTag;
        this.LJI = i5;
    }
}
