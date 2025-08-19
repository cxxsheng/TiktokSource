package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.commercialize.model.AdSearchProductInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877500YNt extends C877570YOa {
    public RecyclerView LJ;
    public boolean LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C877500YNt(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // X.C877570YOa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.LIZJ = r7
            androidx.recyclerview.widget.RecyclerView r0 = r6.LJ
            r1 = 8
            if (r0 == 0) goto L10
            r0.setVisibility(r1)
        L10:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            boolean r0 = X.C879230YUk.LJI(r0)
            if (r0 != 0) goto L25
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            boolean r0 = X.C877410YNk.LJIILLIIL(r0)
            if (r0 != 0) goto L25
            return
        L25:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            r5 = 0
            if (r0 == 0) goto Ldd
            com.ss.android.ugc.aweme.commercialize.model.AdSearchOutflowStyleInfo r0 = r0.getAdSearchOutflowStyleInfo()
            if (r0 == 0) goto Ldd
            java.util.List r0 = r0.getProductInfos()
            if (r0 == 0) goto Ldd
            androidx.recyclerview.widget.RecyclerView r0 = r6.LJ
            if (r0 != 0) goto L5a
            android.view.View r2 = r6.LIZLLL
            r1 = 2131403999(0x7f0aa4df, float:1.8428952E38)
            r0 = 2131566804(0x7f0d20d4, float:1.875916E38)
            java.lang.Object r2 = X.C0YNY.LIZ(r1, r0, r2)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r6.LJ = r2
            if (r2 == 0) goto L5a
            com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService r1 = com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService.LJI()
            X.0YNu r0 = new X.0YNu
            r0.<init>()
            r1.LIZLLL(r2, r0)
        L5a:
            androidx.recyclerview.widget.RecyclerView r0 = r6.LJ
            r4 = 0
            if (r0 == 0) goto L62
            r0.setVisibility(r4)
        L62:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZJ
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r3 == 0) goto Ldb
            com.ss.android.ugc.aweme.commercialize.model.AdSearchOutflowStyleInfo r0 = r3.getAdSearchOutflowStyleInfo()
            if (r0 == 0) goto Ldb
            java.util.List r2 = r0.getProductInfos()
        L76:
            androidx.recyclerview.widget.RecyclerView r1 = r6.LJ
            if (r1 == 0) goto L84
            if (r2 == 0) goto Ld8
            X.0YNc r0 = new X.0YNc
            r0.<init>(r2)
        L81:
            r1.setAdapter(r0)
        L84:
            androidx.recyclerview.widget.RecyclerView r0 = r6.LJ
            if (r0 == 0) goto Ld6
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r0.getAdapter()
        L8c:
            X.0YNc r1 = (X.C877330YNc) r1
            if (r1 == 0) goto L97
            X.0YNs r0 = new X.0YNs
            r0.<init>()
            r1.b = r0
        L97:
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            android.view.View r0 = r6.LIZLLL
            android.content.Context r0 = r0.getContext()
            r1.<init>(r0)
            r1.setOrientation(r4)
            androidx.recyclerview.widget.RecyclerView r0 = r6.LJ
            if (r0 == 0) goto Lac
            r0.setLayoutManager(r1)
        Lac:
            if (r2 == 0) goto Lb6
            int r0 = r2.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        Lb6:
            boolean r0 = r6.LJFF
            if (r0 != 0) goto Ld5
            androidx.recyclerview.widget.RecyclerView r4 = r6.LJ
            if (r4 == 0) goto Ld2
            X.05U7 r3 = new X.05U7
            r0 = 4620693217682128896(0x4020000000000000, double:8.0)
            int r2 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            r0 = 4625196817309499392(0x4030000000000000, double:16.0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            r3.<init>(r2, r5, r0)
            r4.addItemDecoration(r3)
        Ld2:
            r0 = 1
            r6.LJFF = r0
        Ld5:
            return
        Ld6:
            r1 = r5
            goto L8c
        Ld8:
            r0 = r5
            goto L81
        Lda:
            r3 = r5
        Ldb:
            r2 = r5
            goto L76
        Ldd:
            androidx.recyclerview.widget.RecyclerView r0 = r6.LJ
            if (r0 == 0) goto Ld5
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C877500YNt.LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void LIZIZ(View v, Aweme aweme) {
        String microAppUrl;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C879230YUk.LJI(AwemeRawAdExtensions.LIZIZ(aweme)) && !C877410YNk.LJIILLIIL(AwemeRawAdExtensions.LIZIZ(aweme))) {
            return;
        }
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        if (awemeRawAdLJIILLIIL != null) {
            microAppUrl = awemeRawAdLJIILLIIL.getMicroAppUrl();
        } else {
            microAppUrl = null;
        }
        C1678590tfq.LIZJ(microAppUrl, "show");
    }

    public static C1554520qRj LJIJJ(Aweme aweme, AwemeRawAd awemeRawAd, AdSearchProductInfo adSearchProductInfo) {
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJ(aweme);
        c1554270qRK.LJIL("result_ad");
        c1554270qRK.LJI(C0G0D.LJII(awemeRawAd.getCreativeId()));
        c1554270qRK.LJIILL(awemeRawAd.getLogExtra());
        c1554270qRK.LIZJ(5);
        c1554270qRK.LJIJ(adSearchProductInfo.getOpenUrl());
        c1554270qRK.LIZ.LIZJ.LJ = true;
        c1554270qRK.LJJIFFI(adSearchProductInfo.getWebUrl());
        c1554270qRK.LJIILLIIL(adSearchProductInfo.getMicroAppUrl());
        c1554270qRK.LJJI(adSearchProductInfo.getWebTitle());
        c1554270qRK.LJIJJLI("title_tag");
        return c1554270qRK.LIZ;
    }
}
