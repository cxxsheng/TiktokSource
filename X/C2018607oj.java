package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018607oj {
    public final Function2<String, Function2<? super String, ? super String, Unit>, Unit> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2018607oj) && Intrinsics.areEqual(this.LIZ, ((C2018607oj) obj).LIZ);
    }

    public final int hashCode() {
        Function2<String, Function2<? super String, ? super String, Unit>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            return 0;
        }
        return function2.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRouteConfig(appendCommonLog=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2018607oj() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2018607oj(Function2<? super String, ? super Function2<? super String, ? super String, Unit>, Unit> function2) {
        this.LIZ = function2;
    }
}
