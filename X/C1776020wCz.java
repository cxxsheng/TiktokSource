package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776020wCz {
    public final Function0<Unit> LIZ;
    public final Function1<Exception, Unit> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1776020wCz)) {
            return false;
        }
        C1776020wCz c1776020wCz = (C1776020wCz) obj;
        return Intrinsics.areEqual(this.LIZ, c1776020wCz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1776020wCz.LIZIZ);
    }

    public final int hashCode() {
        Function0<Unit> function0 = this.LIZ;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        Function1<Exception, Unit> function1 = this.LIZIZ;
        return iHashCode + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CallbackWrapper(success=");
        sb.append(this.LIZ);
        sb.append(", failed=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1776020wCz() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1776020wCz(Function0<Unit> function0, Function1<? super Exception, Unit> function1) {
        this.LIZ = function0;
        this.LIZIZ = function1;
    }
}
