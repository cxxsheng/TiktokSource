package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLE {
    public final Integer LIZ;
    public final Function1<Boolean, Unit> LIZIZ;

    public C0GLE() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GLE)) {
            return false;
        }
        C0GLE c0gle = (C0GLE) obj;
        return Intrinsics.areEqual(this.LIZ, c0gle.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gle.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCLoraUnifyJumperBizData(topMargin=");
        sb.append(this.LIZ);
        sb.append(", jumpCallback=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GLE(Integer num, Function1 jumpCallback, int i) {
        num = (i & 1) != 0 ? null : num;
        jumpCallback = (i & 2) != 0 ? AFLambdaS362S0000000_9.get$arr$(342) : jumpCallback;
        Intrinsics.checkNotNullParameter(jumpCallback, "jumpCallback");
        this.LIZ = num;
        this.LIZIZ = jumpCallback;
    }
}
