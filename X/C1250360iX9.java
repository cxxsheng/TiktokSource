package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.performance.brightness.StrategyRule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iX9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250360iX9 {
    public final int LIZ;
    public final String LIZIZ;
    public final StrategyRule LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1250360iX9)) {
            return false;
        }
        C1250360iX9 c1250360iX9 = (C1250360iX9) obj;
        return this.LIZ == c1250360iX9.LIZ && Intrinsics.areEqual(this.LIZIZ, c1250360iX9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1250360iX9.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        StrategyRule strategyRule = this.LIZJ;
        return iHashCode + (strategyRule == null ? 0 : strategyRule.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParseResult(resultCode=");
        sb.append(this.LIZ);
        sb.append(", resultMsg=");
        sb.append(this.LIZIZ);
        sb.append(", targetRule=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1250360iX9(int i, String resultMsg, StrategyRule strategyRule) {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        this.LIZ = i;
        this.LIZIZ = resultMsg;
        this.LIZJ = strategyRule;
    }
}
