package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554550qRm {
    public String LIZ;
    public boolean LIZIZ;
    public final int LIZJ;

    public C1554550qRm() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1554550qRm) {
            return CheckNpe.checkEqual(((C1554550qRm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdRouterParams$LightPageData:%s,%s,%s", LIZ());
    }

    public C1554550qRm(int i) {
        this.LIZ = "";
        this.LIZIZ = false;
        this.LIZJ = R.id._0d_res_0x7f0a0474;
    }
}
