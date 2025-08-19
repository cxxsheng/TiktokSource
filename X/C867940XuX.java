package X;

import android.view.View;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdSingleVideoCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.SearchAdFeedbackMobEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0XuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867940XuX implements ICommercializeFlowFeedCallback {
    public final /* synthetic */ SearchAdSingleVideoCard LIZ;

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final String getEventType() {
        return "general_search";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final String getSearchId() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final boolean LIZJ() {
        return C0Y1L.LIZIZ().LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final InterfaceC877540YNx LIZLLL() {
        final SearchAdSingleVideoCard searchAdSingleVideoCard = this.LIZ;
        return new InterfaceC877540YNx() { // from class: X.0XuW
            @Override // X.InterfaceC877540YNx
            public final void LIZ(String eventName) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                SearchAdFeedbackMobEvent searchAdFeedbackMobEvent = new SearchAdFeedbackMobEvent(eventName);
                searchAdFeedbackMobEvent.LJLJL(searchAdSingleVideoCard.j, searchAdSingleVideoCard.LJJJIL());
                searchAdFeedbackMobEvent.post();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final int LJJIJIIJI() {
        return C0Y1L.LIZIZ().LJFF;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LLLLII() {
        C0Y1L.LIZIZ().LJ = false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final JSONObject getSearchParams() {
        return ICommercializeFlowFeedCallback.DefaultImpls.getSearchParams(this);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LJFF() {
        C0Y1L.LIZIZ().LIZLLL = true;
        C0Y1L.LIZIZ().LJ = true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final long getCurrentPosition() {
        return this.LIZ.LJJLIIIJLLLLLLLZ().getProgress();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void pauseVideo() {
        this.LIZ.LJJLIIIJLLLLLLLZ().getMCore().LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LJI() {
        Object value = this.LIZ.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C0YN2.LJIIJ((View) value, 4, true, true, true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.commercialize.search.SearchAdSingleVideoCard r5 = r6.LIZ
            r5.getClass()
            com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService r4 = com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService.LJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            r3 = 0
            if (r0 == 0) goto Ldb
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ldb
            java.lang.String r2 = r0.getCreativeIdStr()
        L18:
            long r0 = java.lang.System.currentTimeMillis()
            r4.LJFF(r0, r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            if (r0 == 0) goto Ld8
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L27:
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils.isShortVideoBrandSearchAd(r0)
            if (r0 != 0) goto Lc6
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            if (r0 == 0) goto Lc3
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L35:
            boolean r0 = X.C877410YNk.LJIILLIIL(r0)
            if (r0 != 0) goto Lc6
            X.0Xwy r0 = r5.LJJLIIIJJIZ()
            if (r0 == 0) goto L4b
            r0.getLog()
            X.0Y6c r1 = X.C872910Y6c.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            r1.LJFF(r0)
        L4b:
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r1 = r5.n
            if (r1 == 0) goto Lbe
            com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent r4 = new com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent
            r4.<init>(r1)
            java.lang.String r0 = "0"
            r4.LJLLI(r0)
            java.lang.String r0 = r5.getTokenType()
            r4.LJZ(r0)
            java.lang.String r0 = r1.LJIILLIIL
            r4.LJJLIIIJL(r0)
            java.lang.String r0 = r1.LJIILJJIL
            r4.LJJLIIIJ(r0)
            java.lang.String r0 = r1.LJIIL
            r4.LJJLL(r0)
            java.lang.String r0 = r1.LJFF
            r4.LJJZ(r0)
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.LJJLIIJ(r0)
            java.lang.String r0 = "general_search"
            r4.LJJIJIIJI(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lc1
            java.lang.String r0 = r0.getCreativeIdStr()
        L8d:
            r4.LJLI(r0)
            X.039t r2 = X.InterfaceC1992507kW.LIZ
            java.lang.String r1 = "result_source"
            java.lang.String r0 = "ad"
            r4.LJ(r1, r0, r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lbf
            java.lang.String r1 = r0.getLogExtra()
        La5:
            java.lang.String r0 = "log_extra"
            r4.LJ(r0, r1, r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lb6
            java.lang.String r3 = r0.getCreativeIdStr()
        Lb6:
            java.lang.String r0 = "value"
            r4.LJ(r0, r3, r2)
            r4.post()
        Lbe:
            return
        Lbf:
            r1 = r3
            goto La5
        Lc1:
            r0 = r3
            goto L8d
        Lc3:
            r0 = r3
            goto L35
        Lc6:
            X.0Xwy r0 = r5.LJJLIIIJJIZ()
            if (r0 == 0) goto L4b
            r0.getLog()
            X.0Y6c r1 = X.C872910Y6c.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            r1.LIZJ(r0)
            goto L4b
        Ld8:
            r0 = r3
            goto L27
        Ldb:
            r2 = r3
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C867940XuX.LIZIZ():void");
    }

    public C867940XuX(SearchAdSingleVideoCard searchAdSingleVideoCard) {
        this.LIZ = searchAdSingleVideoCard;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJJLIIIJLLLLLLLZ().getMCore().LJJLIIIJLJLI();
    }
}
