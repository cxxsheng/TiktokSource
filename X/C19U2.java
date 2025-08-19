package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19U2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19U2 {
    @JvmStatic
    public static ChapterListDialogFragment LIZ(FragmentManager fragmentManager, C21588119Tw chapterListDialogParams, VideoItemParams videoItemParams, OnShowHeightChangeListener onShowHeightChangeListener, InterfaceC2209508eQ interfaceC2209508eQ, InterfaceC1058130dX6 interfaceC1058130dX6, InterfaceC1058140dX7 interfaceC1058140dX7) {
        ChapterListDialogFragment chapterListDialogFragment;
        Intrinsics.checkNotNullParameter(chapterListDialogParams, "chapterListDialogParams");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ChapterListDialogFragment");
        }
        if (!(fragmentFindFragmentByTag instanceof ChapterListDialogFragment) || (chapterListDialogFragment = (ChapterListDialogFragment) fragmentFindFragmentByTag) == null) {
            chapterListDialogFragment = new ChapterListDialogFragment();
        }
        chapterListDialogFragment.setVideoItemParams(videoItemParams);
        chapterListDialogFragment.onShowHeightChangeListener = onShowHeightChangeListener;
        chapterListDialogFragment.onCommentTransYStartListener = interfaceC2209508eQ;
        chapterListDialogFragment.onPanelHeightChangeListener = interfaceC1058130dX6;
        chapterListDialogFragment.onPanelTransYStartListener = interfaceC1058140dX7;
        chapterListDialogFragment.chapterListDialogParams = chapterListDialogParams;
        int i = chapterListDialogParams.LIZ;
        if (i != 0) {
            chapterListDialogFragment.setMaxPanelHeight(i);
            chapterListDialogFragment.chapterHeightSetByOutSide = true;
        }
        try {
            if (!chapterListDialogFragment.isAdded() && fragmentManager != null) {
                chapterListDialogFragment.show(fragmentManager, "ChapterListDialogFragment");
                return chapterListDialogFragment;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.cha36", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return chapterListDialogFragment;
    }
}
