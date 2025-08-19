package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19647911nG implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1758950vlS LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C19647911nG() {
        this(false, 7);
    }

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19647911nG) {
            return CheckNpe.checkEqual(((C19647911nG) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderState:%s,%s,%s", LIZLLL());
    }

    public /* synthetic */ C19647911nG(boolean z, int i) {
        C1758950vlS c1758950vlS;
        if ((i & 1) != 0) {
            c1758950vlS = new C1758950vlS(false, false, 7);
        } else {
            c1758950vlS = null;
        }
        this(c1758950vlS, (i & 2) != 0 ? false : z, false);
    }

    public C19647911nG(C1758950vlS request, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }

    public static C19647911nG LIZJ(C19647911nG c19647911nG, C1758950vlS request, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            request = c19647911nG.LIZ;
        }
        if ((i & 2) != 0) {
            z = c19647911nG.LIZIZ;
        }
        if ((i & 4) != 0) {
            z2 = c19647911nG.LIZJ;
        }
        c19647911nG.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        return new C19647911nG(request, z, z2);
    }
}
