package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250870iXy {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1250870iXy) {
            return CheckNpe.checkEqual(((C1250870iXy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScenePageContainerNew$FragmentMsgEntry:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1250870iXy(boolean z, String fragmentName, String fragmentCode, boolean z2, boolean z3, int i) {
        String nextFragmentCode;
        if ((i & 4) != 0) {
            nextFragmentCode = "";
        } else {
            nextFragmentCode = null;
        }
        z = (i & 8) != 0 ? true : z;
        z2 = (i & 16) != 0 ? true : z2;
        z3 = (i & 32) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(fragmentCode, "fragmentCode");
        Intrinsics.checkNotNullParameter(nextFragmentCode, "nextFragmentCode");
        this.LIZ = fragmentName;
        this.LIZIZ = fragmentCode;
        this.LIZJ = nextFragmentCode;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
