package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.chapter.ChapterRecommendListDialogFragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19UX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UX {
    @JvmStatic
    public static ChapterRecommendListDialogFragment LIZ(FragmentManager fragmentManager, VideoItemParams videoItemParams, List list, List list2, Function2 updateCallback) {
        ChapterRecommendListDialogFragment chapterRecommendListDialogFragment;
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ChapterRecommendListDialogFragment");
        }
        if (!(fragmentFindFragmentByTag instanceof ChapterRecommendListDialogFragment) || (chapterRecommendListDialogFragment = (ChapterRecommendListDialogFragment) fragmentFindFragmentByTag) == null) {
            chapterRecommendListDialogFragment = new ChapterRecommendListDialogFragment();
        }
        chapterRecommendListDialogFragment.setVideoItemParams(videoItemParams);
        chapterRecommendListDialogFragment.updateCallback = updateCallback;
        chapterRecommendListDialogFragment.originChapterList = list;
        chapterRecommendListDialogFragment.recommendChapterList = list2;
        try {
            if (!chapterRecommendListDialogFragment.isAdded() && fragmentManager != null) {
                chapterRecommendListDialogFragment.show(fragmentManager, "ChapterRecommendListDialogFragment");
                return chapterRecommendListDialogFragment;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.cha59", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return chapterRecommendListDialogFragment;
    }
}
