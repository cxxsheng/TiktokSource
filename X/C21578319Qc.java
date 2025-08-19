package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21578319Qc {
    public static String LIZ = "0";

    @JvmStatic
    public static final BottomBarInfo LIZIZ(Aweme aweme) {
        List<BottomBarInfo> list;
        if (aweme != null && (list = aweme.commonBarInfo) != null) {
            for (BottomBarInfo bottomBarInfo : list) {
                if (Intrinsics.areEqual(bottomBarInfo.id, "related_search_anchor")) {
                    return bottomBarInfo;
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final int LIZ(Aweme aweme) {
        SuggestWords suggestWords;
        List<SuggestWord> list;
        String str;
        String str2;
        Object objCreateFailure;
        if (aweme != null && (suggestWords = aweme.getSuggestWords()) != null && (list = suggestWords.suggestWords) != null) {
            for (SuggestWord suggestWord : list) {
                if (suggestWord != null) {
                    str = suggestWord.scene;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "search_app_banner") && (str2 = suggestWord.extraInfo) != null) {
                    try {
                        String strOptString = new JSONObject(str2).optString("max_display_count", "10");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        objCreateFailure = Integer.valueOf(Integer.parseInt(strOptString));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee131", "extractGuideBarDisplayLimit", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = 10;
                    }
                    return ((Number) objCreateFailure).intValue();
                }
            }
        }
        return 10;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.19QZ, X.19Qa] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.19QZ, X.19Qa] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.19QZ, X.19Qa] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.19QZ, X.19Qa] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C21578119Qa LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            java.lang.String r0 = "0"
            X.C21578319Qc.LIZ = r0
            java.lang.String r4 = "FeedSearchBaseBar"
            r2 = 0
            r6 = 0
            if (r7 == 0) goto L97
            com.ss.ugc.aweme.SuggestWords r0 = r7.getSuggestWords()
            if (r0 == 0) goto L97
            java.util.List<com.ss.ugc.aweme.SuggestWord> r0 = r0.suggestWords
            if (r0 == 0) goto L97
            java.util.Iterator r5 = r0.iterator()
            r3 = r6
        L19:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r3 = r5.next()
            com.ss.ugc.aweme.SuggestWord r3 = (com.ss.ugc.aweme.SuggestWord) r3
            if (r3 == 0) goto L74
            java.lang.String r1 = r3.scene
        L29:
            java.lang.String r0 = "feed_bottom_rec"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L19
            java.lang.String r6 = r3.extraInfo
            r5 = 1
            if (r6 == 0) goto L76
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig.LIZIZ()
            if (r0 == 0) goto L6d
            int r0 = r6.length()
            if (r0 <= 0) goto L6b
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r6)
            java.lang.String r0 = "hide_words"
            java.lang.String r1 = r1.optString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            X.C21578319Qc.LIZ = r1
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6b
            r1 = 1
        L5b:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig.LIZIZ()
            if (r0 != 0) goto L77
            if (r1 == 0) goto L77
            X.19Qa r0 = new X.19Qa
            r0.<init>(r3, r2)
            r0.LIZJ = r1
            return r0
        L6b:
            r1 = 0
            goto L5b
        L6d:
            java.util.List<com.ss.ugc.aweme.SuggestOneWord> r0 = r3.words
            boolean r1 = LJ(r7, r6, r0)
            goto L5b
        L74:
            r1 = r6
            goto L29
        L76:
            r1 = 0
        L77:
            java.lang.String r0 = r3.hintText
            if (r0 == 0) goto L89
            int r0 = r0.length()
            if (r0 == 0) goto L89
            X.19Qa r0 = new X.19Qa
            r0.<init>(r3, r5)
            r0.LIZJ = r1
            return r0
        L89:
            java.lang.String r0 = "hintText = null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r0)
            X.19Qa r0 = new X.19Qa
            r0.<init>(r3, r2)
            r0.LIZJ = r1
            return r0
        L96:
            r6 = r3
        L97:
            java.lang.String r0 = "aweme or suggestWords = null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r0)
            X.19Qa r0 = new X.19Qa
            r0.<init>(r6, r2)
            r0.LIZJ = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21578319Qc.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):X.19Qa");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.19QZ, X.19Qb] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.19Qb] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.19QZ, X.19Qb] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.19Qb] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.19QZ, X.19Qb] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C21578219Qb LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            java.lang.String r7 = "0"
            X.C21578319Qc.LIZ = r7
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r0 = LIZIZ(r9)
            java.lang.String r6 = "1"
            r5 = 1
            r8 = 0
            r3 = 0
            if (r0 == 0) goto L5b
            java.lang.String r1 = r0.extra
            if (r1 == 0) goto L5b
            int r0 = r1.length()
            if (r0 <= 0) goto L5b
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L40
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = "suggest_words"
            java.lang.String r0 = ""
            java.lang.String r1 = r2.optString(r1, r0)     // Catch: java.lang.Throwable -> L40
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r1)     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L3a
            if (r1 == 0) goto L3a
            java.lang.Class<com.ss.ugc.aweme.SuggestWordOfSearchCommonBar> r0 = com.ss.ugc.aweme.SuggestWordOfSearchCommonBar.class
            java.lang.Object r2 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L40
            com.ss.ugc.aweme.SuggestWordOfSearchCommonBar r2 = (com.ss.ugc.aweme.SuggestWordOfSearchCommonBar) r2     // Catch: java.lang.Throwable -> L40
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L40
            goto L51
        L3a:
            X.19Qb r0 = new X.19Qb     // Catch: java.lang.Throwable -> L40
            r0.<init>(r8, r3)     // Catch: java.lang.Throwable -> L40
            return r0
        L40:
            r4 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.f.q.pre.fee131"
            java.lang.String r0 = "extsug1woofcombar"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r2, r6)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L51:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L58
            r2 = r8
        L58:
            com.ss.ugc.aweme.SuggestWordOfSearchCommonBar r2 = (com.ss.ugc.aweme.SuggestWordOfSearchCommonBar) r2
            goto L5c
        L5b:
            r2 = r8
        L5c:
            java.lang.String r4 = "FeedSearchBaseBar"
            if (r2 != 0) goto L6b
            java.lang.String r0 = "aweme or suggestWords or extra= null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r0)
            X.19Qb r0 = new X.19Qb
            r0.<init>(r8, r3)
            return r0
        L6b:
            if (r9 == 0) goto Lac
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig.LIZIZ()
            if (r0 == 0) goto L9b
            com.ss.ugc.aweme.SuggestWordOfSearchCommonBarExtraInfo r0 = r2.getExtraInfo()
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getHideWords()
            if (r0 == 0) goto L80
            r7 = r0
        L80:
            X.C21578319Qc.LIZ = r7
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r0 == 0) goto L99
            r1 = 1
        L89:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig.LIZIZ()
            if (r0 != 0) goto Lad
            if (r1 == 0) goto Lad
            X.19Qb r0 = new X.19Qb
            r0.<init>(r2, r3)
            r0.LIZJ = r1
            return r0
        L99:
            r1 = 0
            goto L89
        L9b:
            com.ss.ugc.aweme.SuggestWordOfSearchCommonBarExtraInfo r0 = r2.getExtraInfo()
            java.lang.String r1 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
            java.util.List r0 = r2.getWords()
            boolean r1 = LJ(r9, r1, r0)
            goto L89
        Lac:
            r1 = 0
        Lad:
            com.ss.ugc.aweme.UiInfoOfCommonSearchBar r0 = r2.getUiInfo()
            if (r0 == 0) goto Lc6
            boolean r0 = r0.hasHintText()
            if (r0 != 0) goto Lc6
            java.lang.String r0 = "hintText = null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r0)
            X.19Qb r0 = new X.19Qb
            r0.<init>(r2, r3)
            r0.LIZJ = r1
            return r0
        Lc6:
            X.19Qb r0 = new X.19Qb
            r0.<init>(r2, r5)
            r0.LIZJ = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21578319Qc.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):X.19Qb");
    }

    @JvmStatic
    public static final boolean LJ(Aweme aweme, String str, List<? extends InterfaceC21579719Qq> list) {
        boolean z;
        InterfaceC21579719Qq interfaceC21579719Qq;
        String wordOfOneWord;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("hide_words");
                Intrinsics.checkNotNull(strOptString);
                LIZ = strOptString;
                if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                    String strOptString2 = jSONObject.optString("vir_impression_extra_info");
                    Intrinsics.checkNotNull(strOptString2);
                    LJFF(aweme, strOptString2, list);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee131", "hhiwor1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("FeedSearchBaseBar", "saveMaskSearchParams failed, extraInfo: ".concat(str));
            }
        }
        if (list != null && (interfaceC21579719Qq = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (wordOfOneWord = interfaceC21579719Qq.getWordOfOneWord()) != null && wordOfOneWord.length() != 0) {
            return false;
        }
        CrashlyticsWrapper.log("FeedSearchBaseBar", "word = null");
        return true;
    }

    public static void LJFF(Aweme aweme, String virImpressionExtraInfo, List list) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(virImpressionExtraInfo, "virImpressionExtraInfo");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(virImpressionExtraInfo);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String wordOfOneWord = ((InterfaceC21579719Qq) it.next()).getWordOfOneWord();
                if (wordOfOneWord != null) {
                    linkedHashSet.add(wordOfOneWord);
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
            String aid = aweme.getAid();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("keywords_feed_bar", linkedHashSet);
            linkedHashMap.put("impression_extra_feed_bar", linkedHashSet2);
            iSearchServiceLIZ.LLILL(aid, linkedHashMap, false);
        }
    }
}
