package X;

import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189690gxI {
    public static final /* synthetic */ int LJ = 0;
    public final View LIZ;
    public DuxTextView LIZIZ;
    public String LIZJ;
    public SuggestWordResponse LIZLLL;

    public final void LIZIZ() {
        this.LIZ.setVisibility(8);
    }

    public final void LIZLLL() {
        LIZIZ();
        this.LIZIZ = null;
    }

    public C1189690gxI(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = contentView;
    }

    public final void LIZJ(Map<String, String> map) {
        String word;
        String id;
        TypeWords typeWords;
        List<Word> listLIZLLL;
        Word word2;
        SuggestWordResponse suggestWordResponse = this.LIZLLL;
        if (suggestWordResponse == null) {
            return;
        }
        List<TypeWords> listLIZ = suggestWordResponse.LIZ();
        String strLIZJ = null;
        if (listLIZ != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null && (listLIZLLL = typeWords.LIZLLL()) != null && (word2 = (Word) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, 0)) != null) {
            word = word2.getWord();
            id = word2.getId();
        } else {
            word = null;
            id = null;
        }
        SuggestWordResponse suggestWordResponse2 = this.LIZLLL;
        if (suggestWordResponse2 != null) {
            strLIZJ = suggestWordResponse2.LIZJ();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam(map);
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "product_page");
        eventMapBuilderNewBuilder.appendParam("enter_from_second", "product_page_search_bar");
        eventMapBuilderNewBuilder.appendParam("words_source", "search_bar_outer");
        eventMapBuilderNewBuilder.appendParam("words_position", "0");
        eventMapBuilderNewBuilder.appendParam("words_content", word);
        eventMapBuilderNewBuilder.appendParam("group_id", id);
        eventMapBuilderNewBuilder.appendParam("impr_id", strLIZJ);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("trending_words_show", mapBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:22:0x0061, B:25:0x0073, B:27:0x007d, B:29:0x0083, B:34:0x0098, B:36:0x009e, B:37:0x00a1, B:32:0x0090), top: B:46:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r13) {
        /*
            r8 = this;
            java.lang.String r0 = "onClickListener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            if (r9 != 0) goto L8
            return
        L8:
            android.view.View r0 = r8.LIZ
            r3 = 0
            r0.setVisibility(r3)
            android.view.View r1 = r8.LIZ
            r0 = 2131377526(0x7f0a3d76, float:1.8375259E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.dux.text.DuxTextView r1 = (com.bytedance.dux.text.DuxTextView) r1
            r7 = 0
            if (r1 == 0) goto L5f
            r0 = 1097859072(0x41700000, float:15.0)
            X.C1111104Gc.LIZJ(r1, r0)
        L21:
            r8.LIZIZ = r1
            android.view.View r2 = r8.LIZ
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 4350(0x10fe, float:6.096E-42)
            r1.<init>(r13, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            boolean r0 = r9 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Ldd
            androidx.fragment.app.FragmentActivity r9 = (androidx.fragment.app.FragmentActivity) r9
            java.lang.Class<com.ss.android.ugc.aweme.search.ILifeSearchService> r0 = com.ss.android.ugc.aweme.search.ILifeSearchService.class
            java.lang.Object r4 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r3)
            if (r4 == 0) goto L5a
            com.ss.android.ugc.aweme.search.ILifeSearchService r4 = (com.ss.android.ugc.aweme.search.ILifeSearchService) r4
        L3f:
            X.0gx9 r3 = new X.0gx9
            r3.<init>()
            java.lang.String r0 = "90186"
            r3.LIZ = r0
            boolean r0 = X.C041T.LIZ(r11)
            if (r0 == 0) goto L50
            r3.LJ = r11
        L50:
            if (r10 == 0) goto Lc5
            boolean r1 = X.C041T.LIZ(r10)
            r0 = 1
            if (r1 != r0) goto Lc5
            goto L61
        L5a:
            com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.SearchLifeService r4 = com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.SearchLifeService.LIZIZ()
            goto L3f
        L5f:
            r1 = r7
            goto L21
        L61:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> La9
            r5.<init>()     // Catch: java.lang.Throwable -> La9
            java.lang.String r0 = "spu_id"
            r5.put(r0, r10)     // Catch: java.lang.Throwable -> La9
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Throwable -> La9
            java.lang.String r2 = "poi_city"
            if (r0 != 0) goto L96
            com.ss.android.ugc.aweme.feed.service.INearbyService r0 = com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl.LIZIZ()     // Catch: java.lang.Throwable -> La9
            com.ss.android.ugc.aweme.nearby.INearbyDataProvider r0 = r0.getNearbyDataProvider()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L90
            java.util.Map r0 = r0.getDataForSearch(r12)     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L90
        L83:
            java.lang.Object r1 = r0.get(r2)     // Catch: java.lang.Throwable -> La9
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> La9
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L96
            goto L98
        L90:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> La9
            r0.<init>()     // Catch: java.lang.Throwable -> La9
            goto L83
        L96:
            java.lang.String r1 = ""
        L98:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La1
            r5.put(r2, r1)     // Catch: java.lang.Throwable -> La9
        La1:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)     // Catch: java.lang.Throwable -> La9
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> La9
            goto Lbc
        La9:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.tra16.goo.v.goo55"
            java.lang.String r0 = "resug1seawo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r1)
        Lbc:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lc3
            r7 = r1
        Lc3:
            java.lang.String r7 = (java.lang.String) r7
        Lc5:
            r3.LIZLLL = r7
            java.lang.String r0 = "poi_service"
            r3.LIZIZ = r0
            kotlin.jvm.internal.ALambdaS963S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS963S0100000_26
            r0 = 46
            r1.<init>(r8, r0)
            r0 = 107(0x6b, float:1.5E-43)
            kotlin.jvm.internal.AFLambdaS384S0000000_26 r0 = kotlin.jvm.internal.AFLambdaS384S0000000_26.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS384S0000000_26 r0 = (kotlin.jvm.internal.AFLambdaS384S0000000_26) r0
            r4.LIZ(r9, r3, r1, r0)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1189690gxI.LIZ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
