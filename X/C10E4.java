package X;

import Y.AObjectS503S0100000_24;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10E4, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10E4 {
    public final Function1<Pair<Boolean, C10EA>, Unit> LIZ;
    public final Function1<C10EB, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    public C10E4() {
        this(7, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10E4)) {
            return false;
        }
        C10E4 c10e4 = (C10E4) obj;
        return Intrinsics.areEqual(this.LIZ, c10e4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10e4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10e4.LIZJ);
    }

    public final int hashCode() {
        Function1<Pair<Boolean, C10EA>, Unit> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<C10EB, Unit> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function0<Unit> function0 = this.LIZJ;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentCallBack(closeCallBack=");
        sb.append(this.LIZ);
        sb.append(", fakeDataCallBack=");
        sb.append(this.LIZIZ);
        sb.append(", successCallback=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10E4(int i, AObjectS503S0100000_24 aObjectS503S0100000_24, Function1 function1, Function1 function12) {
        function1 = (i & 1) != 0 ? null : function1;
        function12 = (i & 2) != 0 ? null : function12;
        aObjectS503S0100000_24 = (i & 4) != 0 ? null : aObjectS503S0100000_24;
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = aObjectS503S0100000_24;
    }
}
