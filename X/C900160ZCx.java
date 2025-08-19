package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900160ZCx {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(GuideSearchWord word, GuideSearchWordsExtra guideSearchWordsExtra, String originSearchWord) {
        String type;
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(originSearchWord, "originSearchWord");
        if (guideSearchWordsExtra != null) {
            type = guideSearchWordsExtra.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, ProfileManager.VERSION)) {
            return null;
        }
        return word.getWord();
    }

    public static String LIZ(GuideSearchWord word, GuideSearchWordsExtra guideSearchWordsExtra, String originBaseWord) {
        String type;
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(originBaseWord, "originBaseWord");
        if (guideSearchWordsExtra != null) {
            type = guideSearchWordsExtra.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
            String word2 = word.getWord();
            if (word2 == null) {
                return "";
            }
            return word2;
        }
        return originBaseWord;
    }

    public static String LIZJ(GuideSearchWord word, GuideSearchWordsExtra guideSearchWordsExtra, String originSearchWord) {
        String type;
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(originSearchWord, "originSearchWord");
        if (guideSearchWordsExtra != null) {
            type = guideSearchWordsExtra.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
            String word2 = word.getWord();
            if (word2 == null) {
                return "";
            }
            return word2;
        }
        if (word.isHeader()) {
            return originSearchWord;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(originSearchWord);
        sb.append(' ');
        sb.append(word);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(GuideSearchWordsExtra guideSearchWordsExtra, SearchResultParam originResultParam, SearchResultParam newResultParam) {
        String type;
        Intrinsics.checkNotNullParameter(originResultParam, "originResultParam");
        Intrinsics.checkNotNullParameter(newResultParam, "newResultParam");
        if (guideSearchWordsExtra != null) {
            type = guideSearchWordsExtra.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
            newResultParam.setEnterMethod("guide_search_feedbar_multi");
            newResultParam.setSearchFrom("guide_search_feedbar_multi");
            newResultParam.setClientServerExtra(originResultParam.getClientServerExtra());
        }
    }
}
