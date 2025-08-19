package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2147308Mq {
    public int LIZ;
    public Function2<? super Boolean, ? super Integer, Unit> LIZIZ;
    public Function0<Boolean> LIZJ;

    public C2147308Mq() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2147308Mq)) {
            return false;
        }
        C2147308Mq c2147308Mq = (C2147308Mq) obj;
        return this.LIZ == c2147308Mq.LIZ && Intrinsics.areEqual(this.LIZIZ, c2147308Mq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2147308Mq.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Function2<? super Boolean, ? super Integer, Unit> function2 = this.LIZIZ;
        int iHashCode = (i + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0<Boolean> function0 = this.LIZJ;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigParams(foldHeight=");
        sb.append(this.LIZ);
        sb.append(", foldParamsCallback=");
        sb.append(this.LIZIZ);
        sb.append(", foldStatusHooker=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2147308Mq(Object obj) {
        this.LIZ = C357840Dtj.LIZIZ(124);
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
