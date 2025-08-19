package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXB extends AbstractC547520LSp {
    public final long LIZIZ;

    public final String toString() {
        String str;
        Integer numValueOf;
        AbstractC1021500ca1 abstractC1021500ca1;
        List<C1021060cZJ> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdLaunchResume { tab=");
        C1021510ca2 c1021510ca2 = this.LIZ;
        String strLIZ = null;
        if (c1021510ca2 != null) {
            str = c1021510ca2.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", size=");
        C1021510ca2 c1021510ca22 = this.LIZ;
        if (c1021510ca22 != null && (list = c1021510ca22.LIZJ) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", source=");
        C1021510ca2 c1021510ca23 = this.LIZ;
        if (c1021510ca23 != null && (abstractC1021500ca1 = c1021510ca23.LIZ) != null) {
            strLIZ = abstractC1021500ca1.LIZ();
        }
        sb.append(strLIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LXB(C1021510ca2 data, long j) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = j;
    }
}
