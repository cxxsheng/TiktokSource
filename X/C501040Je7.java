package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501040Je7 {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final Function2<String, Long, Unit> LIZLLL;
    public final Function2<String, Long, Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C501040Je7)) {
            return false;
        }
        C501040Je7 c501040Je7 = (C501040Je7) obj;
        return Intrinsics.areEqual(this.LIZ, c501040Je7.LIZ) && this.LIZIZ == c501040Je7.LIZIZ && this.LIZJ == c501040Je7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c501040Je7.LIZLLL) && Intrinsics.areEqual(this.LJ, c501040Je7.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        Function2<String, Long, Unit> function2 = this.LIZLLL;
        int iHashCode2 = (i + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2<String, Long, Unit> function22 = this.LJ;
        return iHashCode2 + (function22 != null ? function22.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdPlayerTask(aid=");
        sb.append(this.LIZ);
        sb.append(", targetMilliseconds=");
        sb.append(this.LIZIZ);
        sb.append(", playTimes=");
        sb.append(this.LIZJ);
        sb.append(", foregroundTask=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundTask=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C501040Je7(String str, long j, int i, Function2 function2, Function2 function22, int i2) {
        i = (i2 & 4) != 0 ? 1 : i;
        function2 = (i2 & 8) != 0 ? null : function2;
        function22 = (i2 & 16) != 0 ? null : function22;
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = function2;
        this.LJ = function22;
    }
}
