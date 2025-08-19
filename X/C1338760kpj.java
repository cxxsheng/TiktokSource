package X;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.ui.AwemeIntroInfoLayout;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0kpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338760kpj {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view instanceof ContentFrameLayout) {
            return view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return LIZ(view2);
    }

    public static View LIZIZ(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view instanceof AwemeIntroInfoLayout) {
            return view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return LIZIZ(view2);
    }

    public static void LIZJ(boolean z) {
        FragmentActivity fragmentActivity;
        FeedPlayerContext feedPlayerContext;
        InterfaceC1398350mNq interfaceC1398350mNqLJ;
        VideoItemParams videoItemParams;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseToolsDetailPageHelper.kt handleVideoPlay] tools detail, video play, play=");
        sb.append(z);
        sb.append(", video isPlaying=");
        sb.append(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying());
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        InterfaceC1659530tB6 interfaceC1659530tB6 = null;
        if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null) {
            Object objTryGetCurVideoItemParams = CommonFeedServiceImpl.LJJJ().tryGetCurVideoItemParams(fragmentActivity);
            if ((objTryGetCurVideoItemParams instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams) != null) {
                interfaceC1659530tB6 = videoItemParams.mFeedContext;
            }
            if (z) {
                if (!((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                    if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (interfaceC1398350mNqLJ = feedPlayerContext.LJ()) != null) {
                        interfaceC1398350mNqLJ.LIZLLL();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                return;
            }
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
    }
}
