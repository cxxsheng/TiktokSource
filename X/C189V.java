package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.189V, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189V {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public C189V() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C189V) {
            return CheckNpe.checkEqual(((C189V) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPackageState:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C189V(int i) {
        this("", 8, "", -1);
    }

    public C189V(String orderNo, int i, String hintText, int i2) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        this.LIZ = orderNo;
        this.LIZIZ = i;
        this.LIZJ = hintText;
        this.LIZLLL = i2;
    }
}
