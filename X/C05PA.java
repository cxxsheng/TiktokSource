package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05PA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05PA {
    public final int LIZ;
    public final Function0<Unit> LIZIZ;

    public C05PA() {
        this(0, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C05PA) {
            return CheckNpe.checkEqual(((C05PA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCollectListBottomViewHolder$BottomState:%s,%s", LIZ());
    }

    public C05PA(int i, Function0<Unit> loadMore) {
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        this.LIZ = i;
        this.LIZIZ = loadMore;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C05PA(int i, int i2) {
        AFLambdaS298S0000000_2 aFLambdaS298S0000000_2;
        i = (i2 & 1) != 0 ? 0 : i;
        if ((i2 & 2) != 0) {
            aFLambdaS298S0000000_2 = AFLambdaS298S0000000_2.get$arr$(115);
        } else {
            aFLambdaS298S0000000_2 = null;
        }
        this(i, aFLambdaS298S0000000_2);
    }
}
