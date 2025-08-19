package X;

import com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969560bEF {
    public final String LIZ;
    public final List<NunkiStrategyRule> LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969560bEF)) {
            return false;
        }
        C969560bEF c969560bEF = (C969560bEF) obj;
        return Intrinsics.areEqual(this.LIZ, c969560bEF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969560bEF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969560bEF.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<NunkiStrategyRule> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NunkiStrategy(key=");
        sb.append(this.LIZ);
        sb.append(", conditions=");
        sb.append(this.LIZIZ);
        sb.append(", conditionsId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C969560bEF(String key, List<NunkiStrategyRule> list, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = list;
        this.LIZJ = str;
    }
}
