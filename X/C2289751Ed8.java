package X;

import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ed8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289751Ed8 {
    public final InterfaceC2289701Ed3 LIZ;
    public final FlexboxHelper LIZIZ;
    public final C20303814Px LIZJ;
    public final C19912812ot LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2289751Ed8) {
            return CheckNpe.checkEqual(((C2289751Ed8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlexboxHelperExt$MeasureContext:%s,%s,%s,%s,%s", LIZ());
    }

    public C2289751Ed8(InterfaceC2289701Ed3 interfaceC2289701Ed3, FlexboxHelper flexboxHelper, C20303814Px initState, C19912812ot flexboxPaddingSpec) {
        boolean zIsMainAxisDirectionHorizontal = interfaceC2289701Ed3.isMainAxisDirectionHorizontal();
        Intrinsics.checkNotNullParameter(flexboxHelper, "flexboxHelper");
        Intrinsics.checkNotNullParameter(initState, "initState");
        Intrinsics.checkNotNullParameter(flexboxPaddingSpec, "flexboxPaddingSpec");
        this.LIZ = interfaceC2289701Ed3;
        this.LIZIZ = flexboxHelper;
        this.LIZJ = initState;
        this.LIZLLL = flexboxPaddingSpec;
        this.LJ = zIsMainAxisDirectionHorizontal;
    }
}
