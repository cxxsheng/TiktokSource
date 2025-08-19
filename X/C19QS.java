package X;

import android.util.LruCache;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SuggestOneWordOfSearchCommonBar;
import com.ss.ugc.aweme.SuggestWordOfSearchCommonBar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19QS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19QS {
    public static void LIZIZ(SearchBarModel searchBarModel, Aweme aweme, String eventType, InterfaceC21579719Qq interfaceC21579719Qq) {
        Intrinsics.checkNotNullParameter(searchBarModel, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (interfaceC21579719Qq == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        if (!SearchMaskMobConfig.LIZIZ() && Intrinsics.areEqual(C21578319Qc.LIZ, ProfileManager.VERSION)) {
            Lazy<LruCache<String, Boolean>> lazy = SearchBarModel.LIZJ;
            Boolean bool = lazy.getValue().get(aid);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                LIZ(null, searchBarModel, interfaceC21579719Qq, eventType, aid, new LinkedHashMap());
                lazy.getValue().put(aid, bool2);
            }
        }
    }

    public static void LIZ(final Fragment fragment, final SearchBarModel searchBarModel, final InterfaceC21579719Qq word, final String eventType, final String enterGroupId, final Map extra) {
        Intrinsics.checkNotNullParameter(searchBarModel, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(extra, "extra");
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.19Ql
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<SuggestOneWordOfSearchCommonBar> words;
                boolean zLJJIIZ = searchBarModel.LJJIIZ();
                SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = searchBarModel.LJIILLIIL();
                if (suggestWordOfSearchCommonBarLJIILLIIL != null) {
                    words = suggestWordOfSearchCommonBarLJIILLIIL.getWords();
                } else {
                    words = null;
                }
                SearchServiceDelegate searchServiceDelegate = SearchServiceDelegate.LIZIZ;
                ISearchMobEventService iSearchMobEventServiceLLLII = searchServiceDelegate.LLLII();
                int size = 1;
                if (zLJJIIZ && words != null) {
                    size = words.size();
                }
                iSearchMobEventServiceLLLII.mobTrendingShowMasked(size, "related_search_anchor_v2", eventType, enterGroupId, extra, fragment);
                String str = "";
                if (zLJJIIZ) {
                    if (words != null) {
                        Map<String, String> map = extra;
                        String str2 = eventType;
                        String str3 = enterGroupId;
                        Fragment fragment2 = fragment;
                        int i = 0;
                        for (Object obj : words) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SuggestOneWordOfSearchCommonBar suggestOneWordOfSearchCommonBar = (SuggestOneWordOfSearchCommonBar) obj;
                            map.put("words_position", String.valueOf(i));
                            ISearchMobEventService iSearchMobEventServiceLLLII2 = SearchServiceDelegate.LIZIZ.LLLII();
                            String wordOfOneWord = suggestOneWordOfSearchCommonBar.getWordOfOneWord();
                            if (wordOfOneWord == null) {
                                wordOfOneWord = "";
                            }
                            String wordIdOfOneWord = suggestOneWordOfSearchCommonBar.getWordIdOfOneWord();
                            if (wordIdOfOneWord == null) {
                                wordIdOfOneWord = "";
                            }
                            iSearchMobEventServiceLLLII2.mobTrendingWordsShowMasked("related_search_anchor_v2", wordOfOneWord, wordIdOfOneWord, str2, str3, map, fragment2);
                            i = i2;
                        }
                        return;
                    }
                    return;
                }
                extra.put("words_position", "0");
                ISearchMobEventService iSearchMobEventServiceLLLII3 = searchServiceDelegate.LLLII();
                String wordOfOneWord2 = word.getWordOfOneWord();
                if (wordOfOneWord2 == null) {
                    wordOfOneWord2 = "";
                }
                String wordIdOfOneWord2 = word.getWordIdOfOneWord();
                if (wordIdOfOneWord2 != null) {
                    str = wordIdOfOneWord2;
                }
                iSearchMobEventServiceLLLII3.mobTrendingWordsShowMasked("related_search_anchor_v2", wordOfOneWord2, str, eventType, enterGroupId, extra, fragment);
            }
        });
    }
}
