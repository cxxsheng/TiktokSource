package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S24, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S24 {
    public final boolean LIZ;
    public final FilterBean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S24)) {
            return false;
        }
        C0S24 c0s24 = (C0S24) obj;
        return this.LIZ == c0s24.LIZ && Intrinsics.areEqual(this.LIZIZ, c0s24.LIZIZ) && this.LIZJ == c0s24.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0s24.LIZLLL) && this.LJ == c0s24.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        FilterBean filterBean = this.LIZIZ;
        int iHashCode = (((i + (filterBean == null ? 0 : filterBean.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterBeanOp(isAutoUse=");
        sb.append(this.LIZ);
        sb.append(", filter=");
        sb.append(this.LIZIZ);
        sb.append(", isComposerFilter=");
        sb.append(this.LIZJ);
        sb.append(", curNodePath=");
        sb.append(this.LIZLLL);
        sb.append(", enableTextAnim=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0S24(FilterBean filterBean, String str, boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = filterBean;
        this.LIZJ = z2;
        this.LIZLLL = str;
        this.LJ = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0S24(boolean z, FilterBean filterBean, boolean z2, String str, int i) {
        String str2 = str;
        this(filterBean, (i & 8) != 0 ? null : str2, z, (i & 4) != 0 ? false : z2, (i & 16) != 0);
    }
}
