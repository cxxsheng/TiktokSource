package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchViewControlStruct;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YO0, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YO0 extends C877570YOa {
    public SearchAdLynxView LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YO0(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
    }

    @Override // X.C877570YOa
    public final void LJIILL(Aweme aweme) {
        SearchExtraStruct searchExtraStruct;
        SearchAnchorStruct searchAnchorStruct;
        String schema;
        String rawData;
        SearchAnchorStruct searchAnchorStruct2;
        String schema2;
        SearchExtraStruct searchExtraStruct2;
        SearchViewControlStruct searchViewControlStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        SearchAdLynxView searchAdLynxView = this.LJ;
        if (searchAdLynxView != null) {
            searchAdLynxView.setVisibility(8);
        }
        Aweme aweme2 = this.LIZJ;
        if (aweme2 != null) {
            SearchExtraStruct searchExtraStruct3 = aweme2.getSearchExtraStruct();
            if ((searchExtraStruct3 != null && (searchViewControlStruct = searchExtraStruct3.getSearchViewControlStruct()) != null && searchViewControlStruct.getHideAllAnchor()) || (searchExtraStruct = aweme2.getSearchExtraStruct()) == null || (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) == null || (schema = searchAnchorStruct.getSchema()) == null || schema.length() == 0 || (rawData = searchAnchorStruct.getRawData()) == null || rawData.length() == 0) {
                return;
            }
            if (this.LJ == null) {
                SearchAdLynxView searchAdLynxView2 = (SearchAdLynxView) C0YNY.LIZ(R.id.zba, R.layout.__res_0x7f0d060a, this.LIZLLL);
                this.LJ = searchAdLynxView2;
                if (searchAdLynxView2 != null) {
                    searchAdLynxView2.setCallback(new InterfaceC894340Yw1() { // from class: X.0YO1
                        @Override // X.InterfaceC894340Yw1
                        public final Unit LIZIZ() {
                            return null;
                        }

                        @Override // X.InterfaceC894340Yw1
                        public final Unit loadSuccess() throws Resources.NotFoundException {
                            C0YO0 c0yo0 = this.LIZ;
                            C874940YDx.LIZIZ(c0yo0.LJ, c0yo0.LIZLLL, C879230YUk.LJIIIIZZ(AwemeRawAdExtensions.LIZIZ(c0yo0.LIZJ)), null);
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
            }
            SearchAdLynxView searchAdLynxView4 = this.LJ;
            if (searchAdLynxView4 != null) {
                searchAdLynxView4.setVisibility(0);
            }
            Aweme aweme3 = this.LIZJ;
            String rawData2 = null;
            if (aweme3 != null && (searchExtraStruct2 = aweme3.getSearchExtraStruct()) != null) {
                searchAnchorStruct2 = searchExtraStruct2.getSearchAnchorStruct();
            } else {
                searchAnchorStruct2 = null;
            }
            SearchAdLynxView searchAdLynxView5 = this.LJ;
            if (searchAdLynxView5 == null) {
                return;
            }
            Aweme aweme4 = this.LIZJ;
            if (searchAnchorStruct2 != null) {
                schema2 = searchAnchorStruct2.getSchema();
                rawData2 = searchAnchorStruct2.getRawData();
            } else {
                schema2 = null;
            }
            searchAdLynxView5.LJJ(aweme4, schema2, rawData2);
        }
    }
}
