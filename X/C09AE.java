package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AE {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        C2264931DeC c2264931DeCLJIJJ;
        C1670630tT0.LIZ.getClass();
        if (C1670630tT0.LIZ(null) || C1DW4.LIZIZ.LIZIZ() || LongerVideoSizeUtils.LIZ(aweme)) {
            return false;
        }
        C094F viewModel = ICastService.LIZ.getInstance().getViewModel();
        if (viewModel != null && (c2264931DeCLJIJJ = viewModel.LJIJJ()) != null && Intrinsics.areEqual(c2264931DeCLJIJJ.getValue(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Aweme aweme, ISimPlayer iSimPlayer) {
        Video video;
        ISimPlayer.IPlayState playState;
        if (LIZ(aweme) && aweme != null && ((iSimPlayer == null || (playState = iSimPlayer.getPlayState()) == null || !playState.isLoading()) && (video = aweme.getVideo()) != null)) {
            video.getHeight();
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                video2.getWidth();
                return true;
            }
        }
        return false;
    }
}
