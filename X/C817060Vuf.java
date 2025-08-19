package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.FeedAvatarDecoupleFollowSettings;
import com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817060Vuf {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final QGroupPresenter2 LIZJ() {
        QIPresenter qIPresenterLJJII;
        C21604219a1 c21604219a1 = new C21604219a1();
        FeedLiveAvatarPresenter feedLiveAvatarPresenterLJLJLJ = LiveOuterService.LLLLLLIL().LJLJLJ();
        C1668360tPL c1668360tPL = new C1668360tPL();
        IMProxy.get().getAwemeDetailService().getClass();
        C21603919Zy c21603919Zy = null;
        if (C393101Xy.LIZIZ) {
            c21603919Zy = new C21603919Zy(false);
        }
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (FeedAvatarDecoupleFollowSettings.LIZ() && (qIPresenterLJJII = C2397141Ilx.LIZIZ.LJJII()) != null) {
            qGroupPresenter2.add(qIPresenterLJJII);
        }
        Intrinsics.checkNotNull(feedLiveAvatarPresenterLJLJLJ);
        qGroupPresenter2.add(feedLiveAvatarPresenterLJLJLJ);
        qGroupPresenter2.add(c21604219a1);
        qGroupPresenter2.add(c1668360tPL);
        qGroupPresenter2.add(RelationService.INSTANCE.feedService().LJIILL());
        if (c21603919Zy != null) {
            qGroupPresenter2.add(c21603919Zy);
        }
        if (C195300iK.LIZ) {
            qGroupPresenter2.add(new C929040aAt());
        }
        return qGroupPresenter2;
    }

    public static int LIZ(VideoItemParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getAweme() != null && params.getEventType() != null && params.LLIIIILZ()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult();
            } else {
                callScope.getCallResult();
                throw new KotlinNothingValueException();
            }
        }
        if (params.LJJJLZIJ() || C21621719cq.LJIIZILJ(params)) {
            return 8;
        }
        return C815020VrN.LIZIZ(params);
    }

    @JvmStatic
    public static final View LIZIZ(Context context, ViewGroup viewGroup) throws Throwable {
        View viewLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABManager.getInstance().getBooleanValue(true, "fix_gone_view_problem", 31744, true)) {
            Object LOCK = C818160VwR.g;
            Intrinsics.checkNotNullExpressionValue(LOCK, "LOCK");
            synchronized (LOCK) {
                viewLIZIZ = C14L0.LIZIZ(context, R.layout.__res_0x7f0d08d8, viewGroup);
            }
        } else {
            viewLIZIZ = C14L0.LIZIZ(context, R.layout.__res_0x7f0d08d8, viewGroup);
        }
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = FeedRightMenu.AVATAR;
        C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL((FragmentActivity) context);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, viewLIZIZ, viewGroup, c807250VeqLIZLLL);
        return viewLIZIZ;
    }
}
