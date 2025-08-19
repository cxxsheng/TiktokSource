package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.095R, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C095R {
    public final int LIZ = 6;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C095R) {
            return CheckNpe.checkEqual(((C095R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmakuUI:%s,%s", LIZ());
    }

    public C095R(int i) {
        this.LIZIZ = i;
    }
}
