package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162P, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C162P<T> {
    public final T LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C162P)) {
            return false;
        }
        C162P c162p = (C162P) obj;
        return Intrinsics.areEqual(this.LIZ, c162p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c162p.LIZIZ) && this.LIZJ == c162p.LIZJ;
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecyclerViewItemShowReportData(data=");
        sb.append(this.LIZ);
        sb.append(", uniqueKey=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C162P(int i, PoiItem poiItem, String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = poiItem;
        this.LIZIZ = uniqueKey;
        this.LIZJ = i;
    }
}
