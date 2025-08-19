package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064190dgs {
    public Boolean LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public Function0<Unit> LJ;

    public C1064190dgs() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064190dgs)) {
            return false;
        }
        C1064190dgs c1064190dgs = (C1064190dgs) obj;
        return Intrinsics.areEqual(this.LIZ, c1064190dgs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1064190dgs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1064190dgs.LIZJ) && this.LIZLLL == c1064190dgs.LIZLLL && Intrinsics.areEqual(this.LJ, c1064190dgs.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return ((((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongTextState(needFold=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", truncateText=");
        sb.append(this.LIZJ);
        sb.append(", isFolded=");
        sb.append(this.LIZLLL);
        sb.append(", spanClick=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1064190dgs(Object obj) {
        AFLambdaS322S0000000_24 spanClick = AFLambdaS322S0000000_24.get$arr$(221);
        Intrinsics.checkNotNullParameter(spanClick, "spanClick");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = "";
        this.LIZLLL = true;
        this.LJ = spanClick;
    }
}
