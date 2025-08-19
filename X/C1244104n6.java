package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1244104n6 {
    public final Function0<Unit> LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function1<String, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244104n6) {
            return CheckNpe.checkEqual(((C1244104n6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoraMultiPortraitSwitchPanelAction:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1244104n6(Function0<Unit> clickBack, Function1<? super String, Unit> clickNext, Function1<? super String, Unit> onClickModel) {
        Intrinsics.checkNotNullParameter(clickBack, "clickBack");
        Intrinsics.checkNotNullParameter(clickNext, "clickNext");
        Intrinsics.checkNotNullParameter(onClickModel, "onClickModel");
        this.LIZ = clickBack;
        this.LIZIZ = clickNext;
        this.LIZJ = onClickModel;
    }
}
