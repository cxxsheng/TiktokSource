package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687330ttw {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C1687370tu0 LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1687330ttw) {
            return CheckNpe.checkEqual(((C1687330ttw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiggConfig:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1687330ttw(boolean z, boolean z2, int i) {
        C1687370tu0 c1687370tu0;
        int i2;
        z2 = (i & 2) != 0 ? false : z2;
        boolean z3 = (i & 4) != 0;
        if ((i & 8) != 0) {
            if (JXHomePageC2UIExp.LIZ()) {
                i2 = R.drawable.__res_0x7f082d04;
            } else {
                i2 = R.drawable.__res_0x7f0848d2;
            }
            c1687370tu0 = new C1687370tu0(i2);
        } else {
            c1687370tu0 = null;
        }
        this(z, z2, z3, c1687370tu0);
    }

    public C1687330ttw(boolean z, boolean z2, boolean z3, C1687370tu0 uiconfig) {
        Intrinsics.checkNotNullParameter(uiconfig, "uiconfig");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = uiconfig;
    }
}
