package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.absettings.SearchRecomWordsShowDelayExperiment;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886540YjR implements InterfaceC886880Yjz {
    public final InterfaceC886530YjQ LIZ;
    public final long LIZIZ;
    public boolean LIZJ;
    public final List<RunnableC886640Yjb> LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC886930Yk4
    public final void onAttach() {
    }

    @Override // X.InterfaceC886930Yk4
    public final void onDetach() {
        this.LIZJ = false;
        LJIIIIZZ();
    }

    public final void LJIIIIZZ() {
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            QmiHandler.removeCallbacks2(SearchTool.LJII(), (RunnableC886640Yjb) it.next());
            it.remove();
        }
        if (this.LJ) {
            this.LIZ.LJJJLZIJ().d("stop timing");
            this.LJ = false;
        }
    }

    public C886540YjR(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
        this.LIZIZ = ((Number) SearchRecomWordsShowDelayExperiment.LIZ.getValue()).intValue() * 1000;
        this.LIZLLL = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData r6, java.lang.String r7) {
        /*
            r5 = this;
            X.0YjQ r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig r0 = r0.getConfig()
            r3 = 1
            r4 = 2
            if (r0 == 0) goto Lda
            int r0 = r0.getPopularRecommendStrategy()
            if (r0 != r4) goto Lda
            r1 = 1
        L11:
            X.0YjQ r0 = r5.LIZ
            boolean r0 = r0.LJJJJIZL()
            if (r0 == 0) goto Ld7
            if (r1 == 0) goto Ld7
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.SearchPoiPopularRecommendPenetrateFixExp.LIZ
            X.0YjQ r0 = r5.LIZ
            java.lang.String r1 = r0.getCardId()
            java.util.List<java.lang.String> r0 = X.C142300Zm.LIZ
            if (r0 == 0) goto L95
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r1)
            if (r0 != r3) goto L95
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.SearchPoiPopularRecommendPenetrateFixExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L95
        L3b:
            r0 = 1
        L3c:
            java.lang.String r2 = "LYNX_REQUEST"
            if (r0 == 0) goto L67
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            r0 = r0 ^ 1
        L46:
            if (r0 == 0) goto Ldd
            X.0YjQ r0 = r5.LIZ
            X.0YjL r2 = r0.LJJJLZIJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startFetchData source: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " has been blocked"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r0)
            return
        L67:
            X.0YjQ r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig r0 = r0.getConfig()
            if (r0 == 0) goto L93
            int r0 = r0.getPopularRecommendStrategy()
            if (r0 != 0) goto L93
            r1 = 1
        L76:
            X.0YjQ r0 = r5.LIZ
            boolean r0 = r0.LJJJJIZL()
            if (r0 == 0) goto Ldd
            if (r1 == 0) goto Ldd
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.absettings.PopularRecommendConfigAutoExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ldd
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            goto L46
        L93:
            r1 = 0
            goto L76
        L95:
            X.0Yjd r0 = com.ss.android.ugc.aweme.discover.absettings.PopularRecommendConfigOptExp.LIZ
            X.0YjQ r0 = r5.LIZ
            java.lang.Integer r2 = r0.getDocType()
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.discover.absettings.PopularRecommendConfigOptExp.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.0Yjd r0 = (X.C886660Yjd) r0
            int r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r1.getValue()
            X.0Yjd r0 = (X.C886660Yjd) r0
            int r0 = r0.LIZIZ()
            if (r0 == r3) goto L3b
            java.lang.Object r0 = r1.getValue()
            X.0Yjd r0 = (X.C886660Yjd) r0
            int r0 = r0.LIZIZ()
            if (r0 != r4) goto Ld7
            java.lang.Object r0 = r1.getValue()
            X.0Yjd r0 = (X.C886660Yjd) r0
            java.util.Set r0 = r0.LIZ()
            if (r0 == 0) goto Ld7
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r2)
            if (r0 != r3) goto Ld7
            goto L3b
        Ld7:
            r0 = 0
            goto L3c
        Lda:
            r1 = 0
            goto L11
        Ldd:
            X.0YjQ r0 = r5.LIZ
            X.0Yk2 r0 = r0.LJJJJLI()
            r0.LJFF(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C886540YjR.LJII(com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012c  */
    @Override // X.InterfaceC886880Yjz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(final com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent r10, org.json.JSONObject r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C886540YjR.onEvent(com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent, org.json.JSONObject):void");
    }
}
