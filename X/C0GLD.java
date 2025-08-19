package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLD {
    public final String LIZ;
    public final Function1<Boolean, Unit> LIZIZ;

    public C0GLD() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GLD)) {
            return false;
        }
        C0GLD c0gld = (C0GLD) obj;
        return Intrinsics.areEqual(this.LIZ, c0gld.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gld.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCLoraOldJumperBizData(originalPropId=");
        sb.append(this.LIZ);
        sb.append(", jumpCallback=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GLD(Object obj) {
        AFLambdaS362S0000000_9 jumpCallback = AFLambdaS362S0000000_9.get$arr$(339);
        Intrinsics.checkNotNullParameter(jumpCallback, "jumpCallback");
        this.LIZ = null;
        this.LIZIZ = jumpCallback;
    }
}
