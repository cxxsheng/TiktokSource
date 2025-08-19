package X;

import Y.ASListenerS0S0102000_49;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2290461EeH implements InterfaceC2290431EeE {
    public final SearchListData a;

    @Override // X.InterfaceC2290431EeE
    public final void destroy() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2290461EeH(SearchListData searchListData, XSearchList xSearchList) {
        Intrinsics.checkNotNullParameter(searchListData, "searchListData");
        Intrinsics.checkNotNullParameter(xSearchList, "xSearchList");
        this.a = searchListData;
        ((RecyclerView) xSearchList.getView()).addOnScrollListener(new ASListenerS0S0102000_49(this, 1));
    }
}
