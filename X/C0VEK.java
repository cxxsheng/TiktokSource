package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VEK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VEK {
    public final int LIZ;
    public final boolean LIZIZ;
    public final Function1<C0VE7, Unit> LIZJ;

    public C0VEK() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VEK) {
            return CheckNpe.checkEqual(((C0VEK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountReadParams:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0VEK(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, int i) {
        int i2;
        if ((i & 1) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(i2, (i & 4) != 0 ? AFLambdaS377S0000000_19.get$arr$(262) : aFLambdaS377S0000000_19, (i & 2) != 0);
    }

    public C0VEK(int i, Function1 listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = listener;
    }
}
