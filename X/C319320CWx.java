package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319320CWx {
    public final boolean LIZ;
    public final Function0<Unit> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319320CWx)) {
            return false;
        }
        C319320CWx c319320CWx = (C319320CWx) obj;
        return this.LIZ == c319320CWx.LIZ && Intrinsics.areEqual(this.LIZIZ, c319320CWx.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Function0<Unit> function0 = this.LIZIZ;
        return i + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinFlowsConfig(isLoraReJoin=");
        sb.append(this.LIZ);
        sb.append(", joinSucceedCallback=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319320CWx() {
        this(false, null);
    }

    public C319320CWx(boolean z, Function0<Unit> function0) {
        this.LIZ = z;
        this.LIZIZ = function0;
    }
}
