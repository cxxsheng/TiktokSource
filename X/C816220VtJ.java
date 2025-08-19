package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedPadMoreModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816220VtJ {
    public static long LIZ() {
        AtomicLong atomicLong = FeedPadMoreModule.c;
        return atomicLong.getAndAdd(atomicLong.get());
    }

    public static boolean LIZIZ(long j) {
        if ((PadLongPressSpeedExperiment.LIZ().LJII() & j) == j) {
            return true;
        }
        return false;
    }

    public static View LIZJ(Context context, ViewGroup viewGroup) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C14L0.LIZ(context, R.layout.__res_0x7f0d0906);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = FeedRightMenu.MORE;
        C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C807250Veq c807250VeqLIZLLL = c2265751DfW.LIZLLL(fragmentActivity);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, viewLIZ, viewGroup, c807250VeqLIZLLL);
        return viewLIZ;
    }

    public static int LIZLLL(int i, QModel qModel) {
        VideoControl videoControl;
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            Aweme aweme = videoItemParams.getAweme();
            if ((LIZIZ(FeedPadMoreModule.e) && aweme == null) || aweme.isDelete()) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.f) && aweme.isDisableLongPressDialog()) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.g) && !C1697760uAl.LIZIZ.LJIILIIL(aweme) && C1692800u2l.LJ(aweme)) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.h) && C1694520u5X.LIZIZ.LJ(aweme)) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.i) && C1691500u0f.LIZIZ.LJIIIIZZ(aweme)) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.j) && C1692490u2G.LIZIZ.LJII(aweme)) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.k) && (videoControl = aweme.getVideoControl()) != null && videoControl.timerStatus == 0) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.l) && aweme.livePaidRoom != null && aweme.getAwemeType() == 59 && aweme.isPaidLiveVideo()) {
                return 8;
            }
            if ((LIZIZ(FeedPadMoreModule.f10061m) && aweme.getAwemeType() == 133) || aweme.getAwemeType() == 134) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.n) && videoItemParams.LJJJLZIJ()) {
                return 8;
            }
            if (LIZIZ(FeedPadMoreModule.o) && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIILL(aweme) && !C21629519e6.LJJJJLL(aweme)) {
                return 8;
            }
        }
        if (!LIZIZ(FeedPadMoreModule.p)) {
            return 0;
        }
        if (qModel instanceof VideoItemParams) {
            return C815020VrN.LIZIZ((VideoItemParams) qModel);
        }
        return i;
    }
}
