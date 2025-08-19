package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1257704pI {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1257704pI) {
            return CheckNpe.checkEqual(((C1257704pI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoviceGuideActions:%s,%s,%s", LIZ());
    }

    public C1257704pI(Function0<Unit> closePanel, Function0<Unit> cancelPanel, Function0<Unit> goOn) {
        Intrinsics.checkNotNullParameter(closePanel, "closePanel");
        Intrinsics.checkNotNullParameter(cancelPanel, "cancelPanel");
        Intrinsics.checkNotNullParameter(goOn, "goOn");
        this.LIZ = closePanel;
        this.LIZIZ = cancelPanel;
        this.LIZJ = goOn;
    }
}
