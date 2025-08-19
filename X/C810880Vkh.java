package X;

import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.chapter.FeedChapterGenDetailExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0Vkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810880Vkh {
    public static int LIZ(QModel qModel) {
        Aweme aweme;
        int duration;
        if (qModel == null || !(qModel instanceof VideoItemParams) || !((Boolean) FeedChapterGenDetailExperiment.LIZ.getValue()).booleanValue() || (aweme = ((VideoItemParams) qModel).getAweme()) == null) {
            return 8;
        }
        Disposable disposable = ChapterUtil.LIZ;
        if (!ChapterUtil.LJFF(aweme)) {
            return 8;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = -1;
        }
        if (!C21629519e6.LJJLIIJ(aweme) || duration < 60000) {
            return 8;
        }
        return 0;
    }
}
