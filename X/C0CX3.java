package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CX3, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CX3 {
    public final String LIZ;
    public final List<C1197930hAa> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CX3)) {
            return false;
        }
        C0CX3 c0cx3 = (C0CX3) obj;
        return Intrinsics.areEqual(this.LIZ, c0cx3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cx3.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1197930hAa> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SameProductQueryDataHolder(curProductId=");
        sb.append(this.LIZ);
        sb.append(", sameProductQueryDataList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CX3(String str, List<C1197930hAa> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
