package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373110lj8 {
    public final Function1<Boolean, Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Boolean> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373110lj8) {
            return CheckNpe.checkEqual(((C1373110lj8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniPlayControlActions:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1373110lj8(Function1<? super Boolean, Unit> onUserTouchProgress, Function1<? super Integer, Unit> onProgressChanged, Function0<Unit> onClickPlayBtn, Function0<Boolean> canShowPlayBtnOrigin) {
        Intrinsics.checkNotNullParameter(onUserTouchProgress, "onUserTouchProgress");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        Intrinsics.checkNotNullParameter(onClickPlayBtn, "onClickPlayBtn");
        Intrinsics.checkNotNullParameter(canShowPlayBtnOrigin, "canShowPlayBtnOrigin");
        this.LIZ = onUserTouchProgress;
        this.LIZIZ = onProgressChanged;
        this.LIZJ = onClickPlayBtn;
        this.LIZLLL = canShowPlayBtnOrigin;
    }
}
