package X;

import com.ss.android.ugc.aweme.lvideo.filter.ResultType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2398509Lg {
    public final ResultType LIZ;
    public final List<InterfaceC2398009Lb> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2398509Lg) {
            return CheckNpe.checkEqual(((C2398509Lg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterResult:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2398509Lg(ResultType type, List<? extends InterfaceC2398009Lb> result) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = type;
        this.LIZIZ = result;
    }
}
