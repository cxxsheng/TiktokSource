package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695380R9h {
    public final C695360R9f LIZ;
    public final C695360R9f LIZIZ;
    public final C695360R9f LIZJ;
    public final C695360R9f LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C695380R9h) {
            return CheckNpe.checkEqual(((C695380R9h) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaskViewAnimData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C695380R9h(C695360R9f maskViewData4To3, C695360R9f maskViewData4To3FitScreen, C695360R9f maskViewData16To9, C695360R9f maskViewData1To1FitScreen, int i, int i2) {
        Intrinsics.checkNotNullParameter(maskViewData4To3, "maskViewData4To3");
        Intrinsics.checkNotNullParameter(maskViewData4To3FitScreen, "maskViewData4To3FitScreen");
        Intrinsics.checkNotNullParameter(maskViewData16To9, "maskViewData16To9");
        Intrinsics.checkNotNullParameter(maskViewData1To1FitScreen, "maskViewData1To1FitScreen");
        this.LIZ = maskViewData4To3;
        this.LIZIZ = maskViewData4To3FitScreen;
        this.LIZJ = maskViewData16To9;
        this.LIZLLL = maskViewData1To1FitScreen;
        this.LJ = i;
        this.LJFF = i2;
    }
}
