package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320100CZx {
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320100CZx)) {
            return false;
        }
        C320100CZx c320100CZx = (C320100CZx) obj;
        return Intrinsics.areEqual(this.LIZ, c320100CZx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320100CZx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c320100CZx.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MethodCallLimitsBean(runtime_call_count=");
        sb.append(this.LIZ);
        sb.append(", runtime_call_frequency=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C320100CZx(Integer num, String str, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
