package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359830lNi {
    public final long LIZ;
    public final FilterBean LIZIZ;
    public final boolean LIZJ;
    public final IFilterListViewSelectionViewModel.FilterSelectReason LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1359830lNi)) {
            return false;
        }
        C1359830lNi c1359830lNi = (C1359830lNi) obj;
        return this.LIZ == c1359830lNi.LIZ && Intrinsics.areEqual(this.LIZIZ, c1359830lNi.LIZIZ) && this.LIZJ == c1359830lNi.LIZJ && this.LIZLLL == c1359830lNi.LIZLLL;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        FilterBean filterBean = this.LIZIZ;
        return ((((i + (filterBean == null ? 0 : filterBean.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterSelectData(selectTime=");
        sb.append(this.LIZ);
        sb.append(", bean=");
        sb.append(this.LIZIZ);
        sb.append(", isCache=");
        sb.append(this.LIZJ);
        sb.append(", selectReason=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1359830lNi(long j, FilterBean filterBean, boolean z, IFilterListViewSelectionViewModel.FilterSelectReason selectReason) {
        Intrinsics.checkNotNullParameter(selectReason, "selectReason");
        this.LIZ = j;
        this.LIZIZ = filterBean;
        this.LIZJ = z;
        this.LIZLLL = selectReason;
    }
}
