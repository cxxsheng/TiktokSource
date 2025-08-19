package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8S, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8S implements InterfaceC1245804nN {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0X8S) {
            return CheckNpe.checkEqual(((C0X8S) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShieldSwitchModel:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0X8S(boolean z, boolean z2, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "switch");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = function1;
    }
}
