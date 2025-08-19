package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mlq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582270Mlq {
    public final String LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;

    public C582270Mlq() {
        this(null, null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C582270Mlq)) {
            return false;
        }
        C582270Mlq c582270Mlq = (C582270Mlq) obj;
        return Intrinsics.areEqual(this.LIZ, c582270Mlq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c582270Mlq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c582270Mlq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c582270Mlq.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Throwable th = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (th == null ? 0 : th.hashCode())) * 31;
        Function1<Boolean, Unit> function1 = this.LIZLLL;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstScreenPendingData(apiKey=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(", error=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C582270Mlq(String str, String str2, Throwable th, Function1 function1, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        th = (i & 4) != 0 ? null : th;
        function1 = (i & 8) != 0 ? null : function1;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = th;
        this.LIZLLL = function1;
    }
}
