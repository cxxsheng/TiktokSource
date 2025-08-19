package X;

import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19249110Cg<T> {
    public BreakPointClass LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final Function1<BreakPointClass, T> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19249110Cg)) {
            return false;
        }
        C19249110Cg c19249110Cg = (C19249110Cg) obj;
        return Intrinsics.areEqual(this.LIZ, c19249110Cg.LIZ) && Float.compare(this.LIZIZ, c19249110Cg.LIZIZ) == 0 && this.LIZJ == c19249110Cg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19249110Cg.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31;
        Function1<BreakPointClass, T> function1 = this.LIZLLL;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakGridInfo(windowSizeClass=");
        sb.append(this.LIZ);
        sb.append(", rowHeightAspect=");
        sb.append(this.LIZIZ);
        sb.append(", verticalGutter=");
        sb.append(this.LIZJ);
        sb.append(", getCardInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19249110Cg(BreakPointClass windowSizeClass, int i, Function1 function1) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        this.LIZ = windowSizeClass;
        this.LIZIZ = 0.5625f;
        this.LIZJ = i;
        this.LIZLLL = function1;
    }
}
