package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04qB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1263204qB {
    public final int LIZ;
    public final int LIZIZ = R.drawable.__res_0x7f082852;
    public final String LIZJ = "删除";

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1263204qB) {
            return CheckNpe.checkEqual(((C1263204qB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatPopupItemData:%s,%s,%s", LIZ());
    }

    public C1263204qB(int i) {
        this.LIZ = i;
    }
}
