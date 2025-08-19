package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletBottomBarEnterOptExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696930u9Q {
    public static boolean LIZ;
    public static ViewGroup.LayoutParams LIZIZ;
    public static int LIZJ = Integer.MIN_VALUE;
    public static String LIZLLL;

    public static void LIZ() {
        LIZ = false;
        LIZIZ = null;
        LIZJ = Integer.MIN_VALUE;
        LIZLLL = null;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        Integer num = aweme.horizontalType;
        if (num == null) {
            Video video = aweme.getVideo();
            if (video == null) {
                return false;
            }
            int width = video.getWidth();
            Video video2 = aweme.getVideo();
            if (video2 == null || width <= video2.getHeight()) {
                return false;
            }
            return true;
        }
        if (num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static void LIZJ(VideoItemParams videoItemParams) {
        IFeedPlayerAbility feedPlayerAbility;
        View videoView;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (!PlayletBottomBarEnterOptExperiment.LIZ() || (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) == null || (videoView = feedPlayerAbility.getVideoView()) == null || (layoutParams = videoView.getLayoutParams()) == null) {
            return;
        }
        LIZIZ = layoutParams;
        Aweme aweme = videoItemParams.getAweme();
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        LIZLLL = aid;
        ViewGroup.LayoutParams layoutParams2 = LIZIZ;
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && layoutParams2 != null) {
            if (LIZIZ(videoItemParams.getAweme())) {
                LIZJ = videoView.getTop();
            }
            LIZ = true;
        }
    }
}
