package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04n5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1244004n5 {
    public final Function0<Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244004n5) {
            return CheckNpe.checkEqual(((C1244004n5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiLoraDuetPanelAction:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1244004n5(Function0<Unit> clickBack, Function1<? super Integer, Unit> clickNext) {
        Intrinsics.checkNotNullParameter(clickBack, "clickBack");
        Intrinsics.checkNotNullParameter(clickNext, "clickNext");
        this.LIZ = clickBack;
        this.LIZIZ = clickNext;
    }
}
