package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046460dEH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        List<SuggestWord> list;
        List<SuggestOneWord> list2;
        if (aweme == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        SuggestWords suggestWords = aweme.getSuggestWords();
        if (suggestWords != null && (list = suggestWords.suggestWords) != null) {
            for (SuggestWord suggestWord : list) {
                if (Intrinsics.areEqual(suggestWord.scene, "comment_top_rec") && (list2 = suggestWord.words) != null) {
                    int i = 0;
                    for (Object obj : list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        SuggestOneWord suggestOneWord = (SuggestOneWord) obj;
                        if (i != 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        String str = suggestOneWord.word;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        i = i2;
                    }
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
