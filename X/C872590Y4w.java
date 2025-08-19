package X;

import android.view.View;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872590Y4w implements InterfaceC871950Y2k {
    public final SearchVideoDataProvider a;
    public final View b;
    public View.OnClickListener c;

    @Override // X.InterfaceC871950Y2k
    public final void LIZ() {
    }

    public C872590Y4w() {
        this(null, null);
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZJ() {
        InterfaceC872580Y4v interfaceC872580Y4v;
        C875950YHu scene;
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null && this.b != null && searchVideoDataProvider.d != null) {
            Intrinsics.checkNotNull(searchVideoDataProvider);
            if (searchVideoDataProvider.LIZJ() == null) {
                return;
            }
            searchVideoDataProvider.f = true;
            C0Y1L.LIZIZ().LIZLLL(searchVideoDataProvider.r);
            C0Y1L.LIZIZ().LIZJ = -1L;
            C0Y1L.LIZIZ().LJII = true;
            View.OnClickListener onClickListener = this.c;
            if (onClickListener != null) {
                onClickListener.onClick(this.b);
            }
            InterfaceC872110Y3a interfaceC872110Y3a = searchVideoDataProvider.o;
            if (interfaceC872110Y3a != null) {
                interfaceC872110Y3a.LJIIIZ();
            }
            InterfaceC872100Y2z interfaceC872100Y2z = null;
            searchVideoDataProvider.r = null;
            p pVarLIZJ = searchVideoDataProvider.LIZJ();
            if (pVarLIZJ != null) {
                pVarLIZJ.LJI = null;
            }
            SearchVideoDataProvider searchVideoDataProvider2 = this.a;
            if (searchVideoDataProvider2 != null) {
                interfaceC872100Y2z = searchVideoDataProvider2.s;
            }
            if ((interfaceC872100Y2z instanceof C872570Y4u) && (interfaceC872580Y4v = ((C872570Y4u) interfaceC872100Y2z).e) != null && (scene = interfaceC872580Y4v.setScene("jump")) != null) {
                scene.LIZJ();
                scene.LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZIZ(C0Y88 param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public C872590Y4w(SearchVideoDataProvider searchVideoDataProvider, View view) {
        this.a = searchVideoDataProvider;
        this.b = view;
    }
}
