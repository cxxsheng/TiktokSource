package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03OB, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03OB {
    public static boolean LIZ(Aweme aweme) {
        SuggestWords suggestWords;
        List<SuggestWord> list;
        if (aweme != null && (suggestWords = aweme.getSuggestWords()) != null && (list = suggestWords.suggestWords) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((SuggestWord) it.next()).scene, "luna_comment_top_rec")) {
                    return true;
                }
            }
        }
        return false;
    }
}
