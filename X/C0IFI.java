package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IFI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IFI {
    public final String LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IFI) {
            return CheckNpe.checkEqual(((C0IFI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverAutoCutParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C0IFI() {
        this("", -1.0f, false, false, false);
    }

    public C0IFI(String filePath, float f, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
        this.LIZIZ = f;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
