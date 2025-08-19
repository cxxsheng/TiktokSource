package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Mp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2147208Mp {
    public boolean LIZ;
    public int LIZIZ;
    public Function2<? super Boolean, ? super Integer, Unit> LIZJ;
    public Function0<Boolean> LIZLLL;

    public C2147208Mp() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2147208Mp)) {
            return false;
        }
        C2147208Mp c2147208Mp = (C2147208Mp) obj;
        return this.LIZ == c2147208Mp.LIZ && this.LIZIZ == c2147208Mp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2147208Mp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2147208Mp.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        Function2<? super Boolean, ? super Integer, Unit> function2 = this.LIZJ;
        int iHashCode = (i + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0<Boolean> function0 = this.LIZLLL;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigParams(isTagRevisionPlus=");
        sb.append(this.LIZ);
        sb.append(", foldHeight=");
        sb.append(this.LIZIZ);
        sb.append(", foldParamsCallback=");
        sb.append(this.LIZJ);
        sb.append(", foldStatusHooker=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2147208Mp(Object obj) {
        int iLIZIZ = C357840Dtj.LIZIZ(124);
        this.LIZ = false;
        this.LIZIZ = iLIZIZ;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
