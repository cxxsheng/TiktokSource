package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378080lr9 {
    public final int LIZ;
    public final int LIZIZ = R.string.__res_0x7f112195;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1378080lr9) {
            return CheckNpe.checkEqual(((C1378080lr9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogIntSet:%s,%s,%s", LIZ());
    }

    public C1378080lr9(int i, int i2) {
        this.LIZ = i;
        this.LIZJ = i2;
    }
}
