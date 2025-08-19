package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0X3O, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X3O {
    public final int LIZ = R.drawable.__res_0x7f086766;
    public final int LIZIZ = R.drawable.__res_0x7f086765;
    public final int LIZJ = R.string.__res_0x7f1195d1;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0X3O) {
            return CheckNpe.checkEqual(((C0X3O) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabIconData:%s,%s,%s", LIZ());
    }
}
