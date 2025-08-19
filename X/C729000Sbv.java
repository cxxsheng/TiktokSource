package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sbv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729000Sbv {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C729000Sbv) {
            return CheckNpe.checkEqual(((C729000Sbv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralPostLoadingAction:%s,%s", LIZ());
    }

    public C729000Sbv(Function0<Unit> clickBackView, Function0<Unit> retry) {
        Intrinsics.checkNotNullParameter(clickBackView, "clickBackView");
        Intrinsics.checkNotNullParameter(retry, "retry");
        this.LIZ = clickBackView;
        this.LIZIZ = retry;
    }
}
