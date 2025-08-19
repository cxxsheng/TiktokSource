package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.RecommendChapterInfo;
import java.util.List;

/* renamed from: X.19UE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UE {
    public static final List<ChapterInfo> LIZ(Aweme aweme) {
        RecommendChapterInfo recommendChapterInfo;
        C19UD.LIZ.getClass();
        if (C19UD.LJFF(aweme)) {
            if (aweme == null) {
                return null;
            }
            List<ChapterInfo> list = aweme.chapterList;
            if (list == null || list.isEmpty()) {
                if (aweme == null || (recommendChapterInfo = aweme.recommendChapterInfo) == null) {
                    return null;
                }
                return recommendChapterInfo.recommendChapterList;
            }
        }
        if (aweme == null) {
            return null;
        }
        return aweme.getMoreChapterList();
    }
}
