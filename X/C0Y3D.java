package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y3D, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y3D implements InterfaceC871950Y2k {
    public final SearchVideoDataProvider a;
    public final View b;
    public View.OnClickListener c;

    @Override // X.InterfaceC871950Y2k
    public final void LIZ() {
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZJ() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null && this.b != null && searchVideoDataProvider.d != null) {
            Intrinsics.checkNotNull(searchVideoDataProvider);
            InterfaceC872110Y3a interfaceC872110Y3a = searchVideoDataProvider.o;
            if (interfaceC872110Y3a != null) {
                interfaceC872110Y3a.LJIIIZ();
            }
            InterfaceC872100Y2z interfaceC872100Y2z = searchVideoDataProvider.s;
            if (interfaceC872100Y2z != null) {
                interfaceC872100Y2z.L5(false);
            }
            C0Y1L.LIZIZ().LIZLLL(searchVideoDataProvider.r);
            C0Y1L.LIZIZ().LIZJ = -1L;
            C0Y1L.LIZIZ().LJII = true;
            searchVideoDataProvider.r = null;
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

    public C0Y3D(SearchVideoDataProvider searchVideoDataProvider, View view) {
        this.a = searchVideoDataProvider;
        this.b = view;
    }
}
