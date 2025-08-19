package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801730VQi {
    public final int LIZ;
    public final C801810VQq LIZIZ;
    public final Function2<Boolean, String, Unit> LIZJ;

    public C801730VQi() {
        this(0, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C801730VQi)) {
            return false;
        }
        C801730VQi c801730VQi = (C801730VQi) obj;
        return this.LIZ == c801730VQi.LIZ && Intrinsics.areEqual(this.LIZIZ, c801730VQi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c801730VQi.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C801810VQq c801810VQq = this.LIZIZ;
        int iHashCode = (i + (c801810VQq == null ? 0 : c801810VQq.hashCode())) * 31;
        Function2<Boolean, String, Unit> function2 = this.LIZJ;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountWriteParams(writerType=");
        sb.append(this.LIZ);
        sb.append(", dataModel=");
        sb.append(this.LIZIZ);
        sb.append(", listener=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C801730VQi(int i, C801810VQq c801810VQq, Function2 function2, int i2) {
        i = (i2 & 1) != 0 ? -1 : i;
        c801810VQq = (i2 & 2) != 0 ? null : c801810VQq;
        function2 = (i2 & 4) != 0 ? null : function2;
        this.LIZ = i;
        this.LIZIZ = c801810VQq;
        this.LIZJ = function2;
    }
}
