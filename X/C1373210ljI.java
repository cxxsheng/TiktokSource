package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373210ljI {
    public final Function1<Boolean, Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function0<Boolean> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373210ljI) {
            return CheckNpe.checkEqual(((C1373210ljI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoriesProcessActions:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1373210ljI(Function1<? super Boolean, Unit> onUserTouchProgress, Function1<? super Integer, Unit> onProgressChanged, Function0<Boolean> canProgressTouch) {
        Intrinsics.checkNotNullParameter(onUserTouchProgress, "onUserTouchProgress");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        Intrinsics.checkNotNullParameter(canProgressTouch, "canProgressTouch");
        this.LIZ = onUserTouchProgress;
        this.LIZIZ = onProgressChanged;
        this.LIZJ = canProgressTouch;
    }
}
