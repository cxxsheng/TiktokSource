package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476450IfY {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C476450IfY) {
            return CheckNpe.checkEqual(((C476450IfY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiamondPaySettingRequester$UserDiamondPayData:%s,%s", LIZ());
    }

    public C476450IfY(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
