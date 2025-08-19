package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192307105e {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Function0<Unit> LIZJ;

    public C192307105e() {
        this(false, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C192307105e) {
            return CheckNpe.checkEqual(((C192307105e) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserHorizontalListRemoveConfig:%s,%s,%s", LIZ());
    }

    public C192307105e(boolean z, Function0 removeListener, int i) {
        z = (i & 1) != 0 ? false : z;
        removeListener = (i & 4) != 0 ? AFLambdaS336S0000000_38.get$arr$(620) : removeListener;
        Intrinsics.checkNotNullParameter(removeListener, "removeListener");
        this.LIZ = z;
        this.LIZIZ = false;
        this.LIZJ = removeListener;
    }
}
