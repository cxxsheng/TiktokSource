package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622060OLh {
    public final boolean LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C622060OLh)) {
            return false;
        }
        C622060OLh c622060OLh = (C622060OLh) obj;
        return this.LIZ == c622060OLh.LIZ && Intrinsics.areEqual(this.LIZIZ, c622060OLh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c622060OLh.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpPreloadSmartServiceResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", preloadPromotionIdList=");
        sb.append(this.LIZIZ);
        sb.append(", errorReason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C622060OLh(boolean z, List<String> list, String str) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = str;
    }

    public /* synthetic */ C622060OLh(boolean z, List list, String str, int i) {
        this(z, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str);
    }
}
