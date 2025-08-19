package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kuE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341550kuE {
    public static final C1341550kuE LJ = new C1341550kuE(0);
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C1341550kuE() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1341550kuE) {
            return CheckNpe.checkEqual(((C1341550kuE) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectState:%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C1341550kuE(int i) {
        this(false, false, "", "");
    }

    public C1341550kuE(boolean z, boolean z2, String collectText, String accessibilityMessage) {
        Intrinsics.checkNotNullParameter(collectText, "collectText");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = collectText;
        this.LIZLLL = accessibilityMessage;
    }

    public static C1341550kuE LIZ(C1341550kuE c1341550kuE, boolean z, boolean z2, String collectText, String accessibilityMessage, int i) {
        if ((i & 1) != 0) {
            z = c1341550kuE.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c1341550kuE.LIZIZ;
        }
        if ((i & 4) != 0) {
            collectText = c1341550kuE.LIZJ;
        }
        if ((i & 8) != 0) {
            accessibilityMessage = c1341550kuE.LIZLLL;
        }
        c1341550kuE.getClass();
        Intrinsics.checkNotNullParameter(collectText, "collectText");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        return new C1341550kuE(z, z2, collectText, accessibilityMessage);
    }
}
