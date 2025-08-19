package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.ChapterTagPosition;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.experiment.ChapterIconPriorityExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.AvoidUserChapter;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810870Vkg {
    public static void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1670090tS8.LIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ell), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.elm), null, view, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.elj));
    }

    public static int LIZ(Aweme aweme, String str, ChapterTagPosition position) {
        List<ChapterInfo> list;
        Intrinsics.checkNotNullParameter(position, "position");
        Disposable disposable = ChapterUtil.LIZ;
        if (ChapterUtil.LJFF(aweme)) {
            return 8;
        }
        if (!((Boolean) ChapterIconPriorityExperiment.LIZ.getValue()).booleanValue() && CoCreatorUtils.LJI(aweme) != -1) {
            return 8;
        }
        List<ChapterInfo> moreChapterList = null;
        if (aweme != null) {
            moreChapterList = aweme.getMoreChapterList();
        }
        if ((moreChapterList == null || moreChapterList.isEmpty()) && !ChapterUtil.LJ(aweme)) {
            return 8;
        }
        if ((((aweme != null && aweme.chapterGenType == 1) || ChapterUtil.LJ(aweme)) && Intrinsics.areEqual(str, "others_homepage")) || (C1IUN.LIZJ.G(aweme) && Intrinsics.areEqual("search_result", str))) {
            return 8;
        }
        if (position == ChapterTagPosition.NICKNAME_SUF && C097B.LIZ(str)) {
            return 8;
        }
        if (((Boolean) AvoidUserChapter.LIZIZ.getValue()).booleanValue() && C1IUN.LIZJ.d(str) && (aweme == null || aweme.chapterGenType == 1 || (list = aweme.chapterList) == null || list.isEmpty())) {
            return 8;
        }
        return 0;
    }
}
