package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589350MxG {
    public final String LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C589350MxG)) {
            return false;
        }
        C589350MxG c589350MxG = (C589350MxG) obj;
        return Intrinsics.areEqual(this.LIZ, c589350MxG.LIZ) && this.LIZIZ == c589350MxG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c589350MxG.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallSaasPreloadViewParams(schema=");
        sb.append(this.LIZ);
        sb.append(", preloadNum=");
        sb.append(this.LIZIZ);
        sb.append(", presetWidth=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C589350MxG(int i, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LIZIZ = i;
        this.LIZJ = null;
    }
}
