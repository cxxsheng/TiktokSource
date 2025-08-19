package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04nL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1245604nL implements InterfaceC1245804nN {
    public static volatile String LIZLLL;
    public final boolean LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1245604nL) {
            return CheckNpe.checkEqual(((C1245604nL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShieldRecommendModel:%s,%s,%s", LIZ());
    }

    public C1245604nL(boolean z, Function0 ignoreAction, Function1 blockAction) {
        Intrinsics.checkNotNullParameter(blockAction, "blockAction");
        Intrinsics.checkNotNullParameter(ignoreAction, "ignoreAction");
        this.LIZ = z;
        this.LIZIZ = blockAction;
        this.LIZJ = ignoreAction;
    }
}
