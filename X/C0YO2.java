package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YO2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YO2 extends C877570YOa {
    public SearchAdLynxView LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YO2(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
    }

    @Override // X.C877570YOa
    public final void LJIILL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        SearchAdLynxView searchAdLynxView = this.LJ;
        if (searchAdLynxView != null) {
            searchAdLynxView.setVisibility(8);
        }
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        if (awemeRawAdLJIILLIIL != null && awemeRawAdLJIILLIIL.getOutFlowButtonStyle() == 5) {
            if (this.LJ == null) {
                SearchAdLynxView searchAdLynxView2 = (SearchAdLynxView) C0YNY.LIZ(R.id.zbc, R.layout.__res_0x7f0d060a, this.LIZLLL);
                this.LJ = searchAdLynxView2;
                if (searchAdLynxView2 != null) {
                    searchAdLynxView2.setCallback(new InterfaceC894340Yw1() { // from class: X.0YO3
                        @Override // X.InterfaceC894340Yw1
                        public final Unit LIZIZ() {
                            return null;
                        }

                        @Override // X.InterfaceC894340Yw1
                        public final Unit loadSuccess() throws Resources.NotFoundException {
                            C0YO2 c0yo2 = this.LIZ;
                            C874940YDx.LIZIZ(c0yo2.LJ, c0yo2.LIZLLL, C879230YUk.LJII(c0yo2.LJIILLIIL()), null);
                            return null;
                        }

                        @Override // X.InterfaceC894340Yw1
                        public final Unit LIZ(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            return null;
                        }
                    });
                }
            }
            SearchAdLynxView searchAdLynxView3 = this.LJ;
            if (searchAdLynxView3 != null) {
                searchAdLynxView3.setSearchId(String.valueOf(this.LIZ.LIZLLL.getSearchId()));
                searchAdLynxView3.setVisibility(0);
                searchAdLynxView3.LJJI(this.LIZJ, CollectionsKt__CollectionsJVMKt.listOf(103));
            }
        }
    }
}
