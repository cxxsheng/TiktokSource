package X;

import android.util.Size;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105J, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C105J {
    public final Size LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C105J() {
        this(null, 0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C105J) {
            return CheckNpe.checkEqual(((C105J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MateCardStyleParam:%s,%s,%s", LIZ());
    }

    public C105J(Size size, int i, int i2) {
        int i3;
        size = (i2 & 1) != 0 ? new Size(-1, C2196308cI.LIZ.getHeight()) : size;
        if ((i2 & 2) != 0) {
            i3 = R.layout.__res_0x7f0d2cc8;
        } else {
            i3 = 0;
        }
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = size;
        this.LIZIZ = i3;
        this.LIZJ = i;
    }
}
