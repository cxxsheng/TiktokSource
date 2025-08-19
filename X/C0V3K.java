package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V3K, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V3K {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V3K) {
            return CheckNpe.checkEqual(((C0V3K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestValidateSMSCodeTransformer$Params:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0V3K(String code, int i, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = code;
        this.LIZIZ = i;
        this.LIZJ = true;
        this.LIZLLL = 1;
        this.LJ = "";
        this.LJFF = enterFrom;
        this.LJI = z;
        this.LJII = true;
    }
}
