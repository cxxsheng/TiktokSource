package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g0M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153150g0M {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final Function2<String, String, Unit> LJFF;
    public final Function1<Boolean, Unit> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1153150g0M)) {
            return false;
        }
        C1153150g0M c1153150g0M = (C1153150g0M) obj;
        return Intrinsics.areEqual(this.LIZ, c1153150g0M.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1153150g0M.LIZIZ) && this.LIZJ == c1153150g0M.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1153150g0M.LIZLLL) && Intrinsics.areEqual(this.LJ, c1153150g0M.LJ) && Intrinsics.areEqual(this.LJFF, c1153150g0M.LJFF) && Intrinsics.areEqual(this.LJI, c1153150g0M.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerifyEntranceParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", fromBlock=");
        sb.append(this.LIZJ);
        sb.append(", relationTag=");
        sb.append(this.LIZLLL);
        sb.append(", btnText=");
        sb.append(this.LJ);
        sb.append(", onSuccess=");
        sb.append(this.LJFF);
        sb.append(", onFailed=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1153150g0M() {
        this("", "", false, null, "", AFLambdaS438S0000000_25.get$arr$(17), AFLambdaS383S0000000_25.get$arr$(518));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1153150g0M(String enterFrom, String enterMethod, boolean z, Integer num, String btnText, Function2<? super String, ? super String, Unit> onSuccess, Function1<? super Boolean, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = z;
        this.LIZLLL = num;
        this.LJ = btnText;
        this.LJFF = onSuccess;
        this.LJI = onFailed;
    }
}
