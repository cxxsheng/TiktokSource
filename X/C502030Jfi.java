package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502030Jfi {
    public final Function1<C0SDQ, Unit> LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function1<List<C0SDQ>, Unit> LIZJ;
    public final Function1<List<String>, Unit> LIZLLL;
    public final Function2<Integer, C0SDQ, Unit> LJ;
    public final Function2<Integer, String, Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C502030Jfi)) {
            return false;
        }
        C502030Jfi c502030Jfi = (C502030Jfi) obj;
        return Intrinsics.areEqual(this.LIZ, c502030Jfi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c502030Jfi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c502030Jfi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c502030Jfi.LIZLLL) && Intrinsics.areEqual(this.LJ, c502030Jfi.LJ) && Intrinsics.areEqual(this.LJFF, c502030Jfi.LJFF);
    }

    public final int hashCode() {
        Function1<C0SDQ, Unit> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<String, Unit> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<List<C0SDQ>, Unit> function13 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function1<List<String>, Unit> function14 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (function14 == null ? 0 : function14.hashCode())) * 31;
        Function2<Integer, C0SDQ, Unit> function2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2<Integer, String, Unit> function22 = this.LJFF;
        return iHashCode5 + (function22 != null ? function22.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResultCallbackUnion(onFirstImageFinishSynthetic=");
        sb.append(this.LIZ);
        sb.append(", onFirstThumbnailFinishSynthetic=");
        sb.append(this.LIZIZ);
        sb.append(", onAllImageFinishSynthetic=");
        sb.append(this.LIZJ);
        sb.append(", onAllThumbnailFinishSynthetic=");
        sb.append(this.LIZLLL);
        sb.append(", onPerImageFinishSynthetic=");
        sb.append(this.LJ);
        sb.append(", onFail=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C502030Jfi() {
        this(null, null, null, null, null, null);
    }

    public C502030Jfi(Function2 function2, Function2 function22, Function1 function1, Function1 function12, Function1 function13, Function1 function14) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = function13;
        this.LIZLLL = function14;
        this.LJ = function2;
        this.LJFF = function22;
    }
}
