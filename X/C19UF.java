package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterData;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.RecommendChapterInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19UF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UF {
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static final boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        RecommendChapterInfo recommendChapterInfo = aweme.recommendChapterInfo;
        if (recommendChapterInfo != null && recommendChapterInfo.generationStatus == 0 && recommendChapterInfo.chapterRecommendSource == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<ChapterInfo> moreChapterList = aweme.getMoreChapterList();
        if (moreChapterList != null && !moreChapterList.isEmpty()) {
            return false;
        }
        return true;
    }

    public static final String LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!LJFF(aweme)) {
            RecommendChapterInfo recommendChapterInfo = aweme.recommendChapterInfo;
            if (recommendChapterInfo != null && recommendChapterInfo.generationStatus == 1) {
                return "添加章节";
            }
            RecommendChapterInfo recommendChapterInfo2 = aweme.recommendChapterInfo;
            if (recommendChapterInfo2 != null && recommendChapterInfo2.generationStatus == 2) {
                return "添加章节";
            }
            return "编辑章节";
        }
        return "添加章节";
    }

    public static final String LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (LJI(aweme)) {
            return "3";
        }
        if (!LJFF(aweme)) {
            RecommendChapterInfo recommendChapterInfo = aweme.recommendChapterInfo;
            if (recommendChapterInfo != null && recommendChapterInfo.generationStatus == 1) {
                return ProfileManager.VERSION;
            }
            RecommendChapterInfo recommendChapterInfo2 = aweme.recommendChapterInfo;
            if (recommendChapterInfo2 != null && recommendChapterInfo2.generationStatus == 2) {
                return ProfileManager.VERSION;
            }
            return "2";
        }
        return ProfileManager.VERSION;
    }

    public static final String LIZLLL(Aweme aweme) {
        List<ChapterInfo> list;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (!LJFF(aweme)) {
            return ProfileManager.VERSION;
        }
        RecommendChapterInfo recommendChapterInfo = aweme.recommendChapterInfo;
        if (recommendChapterInfo != null && (list = recommendChapterInfo.recommendChapterList) != null && !list.isEmpty()) {
            return "2";
        }
        return "0";
    }

    public static final boolean LJI(Aweme aweme) {
        ChapterData chapterData;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if ((System.currentTimeMillis() - (aweme.getCreateTime() * 1000)) / 86400000 > 30 || aweme.chapterReviewStatus == 1 || LJ(aweme) || ((chapterData = aweme.chapterData) != null && chapterData.adChapterIndexList != null)) {
            return true;
        }
        return false;
    }
}
