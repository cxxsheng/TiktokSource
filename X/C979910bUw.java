package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979910bUw {
    public final int LIZ;
    public final List<Integer> LIZIZ;
    public final RefreshType LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C979910bUw)) {
            return false;
        }
        C979910bUw c979910bUw = (C979910bUw) obj;
        return this.LIZ == c979910bUw.LIZ && Intrinsics.areEqual(this.LIZIZ, c979910bUw.LIZIZ) && this.LIZJ == c979910bUw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c979910bUw.LIZLLL) && this.LJ == c979910bUw.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSBRefreshNearbyCommonDialogEvent(refreshPageType=");
        sb.append(this.LIZ);
        sb.append(", refreshSubscenes=");
        sb.append(this.LIZIZ);
        sb.append(", refreshAction=");
        sb.append(this.LIZJ);
        sb.append(", extraRequestParam=");
        sb.append(this.LIZLLL);
        sb.append(", feedPartlyRefresh=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C979910bUw(int i, List<Integer> list, RefreshType refreshAction, String str, boolean z) {
        Intrinsics.checkNotNullParameter(refreshAction, "refreshAction");
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = refreshAction;
        this.LIZLLL = str;
        this.LJ = z;
    }
}
