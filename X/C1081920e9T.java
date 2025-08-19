package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081920e9T {
    public final Function0<Integer> LIZ;
    public final Function0<Integer> LIZIZ;

    public C1081920e9T() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1081920e9T)) {
            return false;
        }
        C1081920e9T c1081920e9T = (C1081920e9T) obj;
        return Intrinsics.areEqual(this.LIZ, c1081920e9T.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1081920e9T.LIZIZ);
    }

    public final int hashCode() {
        Function0<Integer> function0 = this.LIZ;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        Function0<Integer> function02 = this.LIZIZ;
        return iHashCode + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopoverViewConfig(xOffset=");
        sb.append(this.LIZ);
        sb.append(", yOffset=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1081920e9T(Function0 function0, int i) {
        function0 = (i & 2) != 0 ? null : function0;
        this.LIZ = null;
        this.LIZIZ = function0;
    }
}
