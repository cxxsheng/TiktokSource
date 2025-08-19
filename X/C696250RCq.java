package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696250RCq {
    public static final C696250RCq LIZJ = new C696250RCq(R.drawable.__res_0x7f08266d, 0);
    public static final C696250RCq LIZLLL = new C696250RCq(R.drawable.__res_0x7f08266b, 2);
    public static final C696250RCq LJ = new C696250RCq(R.drawable.__res_0x7f08266c, 1);
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C696250RCq) {
            return CheckNpe.checkEqual(((C696250RCq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AspectRatioAdapterModel:%s,%s", LIZ());
    }

    public C696250RCq() {
        this(R.drawable.__res_0x7f08266d, 0);
    }

    public C696250RCq(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
