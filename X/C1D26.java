package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D26, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D26 {
    public final C2253121D0p LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final int LJI;
    public final InterfaceC1477705jg LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Float.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1D26) {
            return CheckNpe.checkEqual(((C1D26) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileStoryTabHolderCreateParam:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1D26(C2253121D0p socialTabContext, String eventLabel, String enterFrom, List componentList, boolean z, C2253041D0h clickListener) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(componentList, "componentList");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.LIZ = socialTabContext;
        this.LIZIZ = eventLabel;
        this.LIZJ = enterFrom;
        this.LIZLLL = componentList;
        this.LJ = 1.0f;
        this.LJFF = z;
        this.LJI = 38;
        this.LJII = clickListener;
    }
}
