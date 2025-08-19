package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZP2, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZP2 {
    public final View LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function1<Integer, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZP2) {
            return CheckNpe.checkEqual(((C0ZP2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewAction:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0ZP2(View view, Function1<? super Integer, Unit> action, Function1<? super Integer, Unit> reset) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reset, "reset");
        this.LIZ = view;
        this.LIZIZ = action;
        this.LIZJ = reset;
    }
}
