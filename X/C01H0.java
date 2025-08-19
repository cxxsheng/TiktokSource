package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01H0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01H0 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C01H0() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01H0) {
            return CheckNpe.checkEqual(((C01H0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterPanelViewConfig:%s,%s,%s", LIZ());
    }

    public C01H0(int i) {
        this.LIZ = R.drawable.__res_0x7f081bcf;
        this.LIZIZ = R.drawable.__res_0x7f081bc8;
        this.LIZJ = R.drawable.__res_0x7f081bd2;
    }
}
