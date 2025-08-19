package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903140ZOj {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Map<Integer, C0ZPH> LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C903140ZOj) {
            return CheckNpe.checkEqual(((C903140ZOj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerMultiDisplay:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C903140ZOj(int i, int i2, int i3, int i4, int i5, Map<Integer, C0ZPH> outputs) {
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = outputs;
    }
}
