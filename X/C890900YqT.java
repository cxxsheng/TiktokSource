package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.xsearch.abtest.XSearchListClearPoolAb;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalForLynx;
import com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0YqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890900YqT implements InterfaceC896230Yz4 {
    public int LIZ = -1;
    public C0YD0 LIZIZ;

    @Override // X.InterfaceC896230Yz4
    public final int LIZ() {
        C0YD0 c0yd0 = this.LIZIZ;
        if (c0yd0 == null) {
            LIZIZ();
        } else {
            if (this.LIZ >= 0) {
                LIZIZ();
            }
            this.LIZ = C876030YIc.LIZ.LIZLLL(c0yd0);
        }
        return this.LIZ;
    }

    @Override // X.InterfaceC896230Yz4
    public final void LIZIZ() {
        View view;
        WeakReference<View> weakReference;
        int i = this.LIZ;
        if (i >= 0) {
            C876030YIc c876030YIc = C876030YIc.LIZ;
            C0YD0 c0yd0LIZIZ = c876030YIc.LIZIZ(i);
            if (c0yd0LIZIZ != null && (weakReference = c0yd0LIZIZ.LJ) != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            if (view instanceof SearchHorizontalForLynx) {
                ((SearchHorizontalForLynx) view).LJ();
            }
            if (((Boolean) XSearchListClearPoolAb.LIZIZ.getValue()).booleanValue() && (view instanceof C2288831Ebe)) {
                RecyclerView recyclerView = (RecyclerView) view;
                recyclerView.getRecycledViewPool().clear();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(recyclerView);
            }
            ECSearchHybridService.LIZ.getClass();
            ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
            if (eCSearchHybridServiceLIZ != null) {
                eCSearchHybridServiceLIZ.LJIILIIL(view);
            }
            if (view instanceof SearchVideoForLynx) {
                SearchVideoForLynx searchVideoForLynx = (SearchVideoForLynx) view;
                searchVideoForLynx.g = Integer.valueOf(searchVideoForLynx.h);
            }
            c876030YIc.LJ(this.LIZ);
            this.LIZ = -1;
        }
    }

    @Override // X.InterfaceC896230Yz4
    public final void LIZJ(C0YD0 c0yd0) {
        this.LIZIZ = c0yd0;
    }
}
