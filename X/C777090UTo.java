package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777090UTo {
    public final int LIZ;
    public final Function0<Unit> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777090UTo)) {
            return false;
        }
        C777090UTo c777090UTo = (C777090UTo) obj;
        return this.LIZ == c777090UTo.LIZ && Intrinsics.areEqual(this.LIZIZ, c777090UTo.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Function0<Unit> function0 = this.LIZIZ;
        return i + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownGradeMethodWithPriority(priority=");
        sb.append(this.LIZ);
        sb.append(", downGradeMethod=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777090UTo(int i, Function0<Unit> function0) {
        this.LIZ = i;
        this.LIZIZ = function0;
    }
}
