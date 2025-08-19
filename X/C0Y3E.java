package X;

import android.view.View;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y3E, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y3E implements InterfaceC871950Y2k {
    public final SearchVideoDataProvider a;
    public final View b;
    public View.OnClickListener c;

    @Override // X.InterfaceC871950Y2k
    public final void LIZ() {
    }

    public C0Y3E() {
        this(null, null);
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZJ() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null && this.b != null && searchVideoDataProvider.d != null) {
            Intrinsics.checkNotNull(searchVideoDataProvider);
            p pVarLIZJ = searchVideoDataProvider.LIZJ();
            if (pVarLIZJ == null) {
                return;
            }
            searchVideoDataProvider.f = true;
            C0Y1L.LIZIZ().LIZLLL(searchVideoDataProvider.r);
            C0Y1L.LIZIZ().LIZJ = pVarLIZJ.LIZLLL;
            C0Y1L.LIZIZ().LJII = true;
            searchVideoDataProvider.r = null;
            p pVarLIZJ2 = searchVideoDataProvider.LIZJ();
            if (pVarLIZJ2 != null) {
                pVarLIZJ2.LJI = null;
            }
            View.OnClickListener onClickListener = this.c;
            if (onClickListener != null) {
                onClickListener.onClick(this.b);
            }
        }
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZIZ(C0Y88 param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public C0Y3E(SearchVideoDataProvider searchVideoDataProvider, View view) {
        this.a = searchVideoDataProvider;
        this.b = view;
    }
}
