package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gaz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175860gaz {
    public final FragmentActivity LIZ;
    public final String LIZIZ;
    public final DmtTabLayout LIZJ;
    public final SearchResultParam LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1175860gaz)) {
            return false;
        }
        C1175860gaz c1175860gaz = (C1175860gaz) obj;
        return Intrinsics.areEqual(this.LIZ, c1175860gaz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1175860gaz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1175860gaz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1175860gaz.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        SearchResultParam searchResultParam = this.LIZLLL;
        return iHashCode2 + (searchResultParam != null ? searchResultParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTabHeaderConext(activity=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", tabLayout=");
        sb.append(this.LIZJ);
        sb.append(", searchResultParam=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1175860gaz(FragmentActivity activity, String str, DmtTabLayout tabLayout, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        this.LIZ = activity;
        this.LIZIZ = str;
        this.LIZJ = tabLayout;
        this.LIZLLL = searchResultParam;
    }
}
