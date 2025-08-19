package X;

import android.util.Size;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C105K {
    public final Size LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C105K() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C105K) {
            return CheckNpe.checkEqual(((C105K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnFollowCardStyleParam:%s,%s,%s,%s", LIZ());
    }

    public C105K(int i) {
        this(C2196308cI.LIZ, R.layout.__res_0x7f0d1e77, R.layout.__res_0x7f0d1e77, R.drawable.__res_0x7f085209);
    }

    public C105K(Size size, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = size;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
