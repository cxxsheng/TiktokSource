package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703290uJg {
    public final String LIZ;
    public final int LIZIZ;
    public final Function0<Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1703290uJg)) {
            return false;
        }
        C1703290uJg c1703290uJg = (C1703290uJg) obj;
        return Intrinsics.areEqual(this.LIZ, c1703290uJg.LIZ) && this.LIZIZ == c1703290uJg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1703290uJg.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Function0<Unit> function0 = this.LIZJ;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SynthesisMoreOption(optionName=");
        sb.append(this.LIZ);
        sb.append(", iconRes=");
        sb.append(this.LIZIZ);
        sb.append(", optionRunnable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1703290uJg(int i, String optionName, Function0 function0) {
        Intrinsics.checkNotNullParameter(optionName, "optionName");
        this.LIZ = optionName;
        this.LIZIZ = i;
        this.LIZJ = function0;
    }
}
