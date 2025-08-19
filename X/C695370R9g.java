package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695370R9g {
    public final C695360R9f LIZ;
    public final C695360R9f LIZIZ;
    public final C695360R9f LIZJ;
    public final C695360R9f LIZLLL;
    public final C695360R9f LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C695370R9g) {
            return CheckNpe.checkEqual(((C695370R9g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaskViewDataGroup:%s,%s,%s,%s,%s", LIZ());
    }

    public C695370R9g(C695360R9f maskViewData4To3, C695360R9f maskViewData4To3FitScreen, C695360R9f maskViewData16To9, C695360R9f maskViewData1To1FitScreen, C695360R9f duetLeftRightLayout) {
        Intrinsics.checkNotNullParameter(maskViewData4To3, "maskViewData4To3");
        Intrinsics.checkNotNullParameter(maskViewData4To3FitScreen, "maskViewData4To3FitScreen");
        Intrinsics.checkNotNullParameter(maskViewData16To9, "maskViewData16To9");
        Intrinsics.checkNotNullParameter(maskViewData1To1FitScreen, "maskViewData1To1FitScreen");
        Intrinsics.checkNotNullParameter(duetLeftRightLayout, "duetLeftRightLayout");
        this.LIZ = maskViewData4To3;
        this.LIZIZ = maskViewData4To3FitScreen;
        this.LIZJ = maskViewData16To9;
        this.LIZLLL = maskViewData1To1FitScreen;
        this.LJ = duetLeftRightLayout;
    }
}
