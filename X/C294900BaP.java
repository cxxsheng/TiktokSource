package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294900BaP {
    public static final /* synthetic */ int LJII = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;

    @JvmStatic
    public static final C294900BaP LIZIZ() {
        return C294920BaR.LJII();
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C294900BaP) {
            return CheckNpe.checkEqual(((C294900BaP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaidLinkConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C294900BaP(boolean z, boolean z2, int i, int i2) {
        this("", z, "", z2, true, i, i2);
    }

    public C294900BaP(String manualReason, boolean z, String defaultReason, boolean z2, boolean z3, int i, int i2) {
        Intrinsics.checkNotNullParameter(manualReason, "manualReason");
        Intrinsics.checkNotNullParameter(defaultReason, "defaultReason");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = manualReason;
        this.LJI = defaultReason;
    }
}
