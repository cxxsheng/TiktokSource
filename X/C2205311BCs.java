package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterReplaceExp;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.VideoRouter;
import com.ss.android.ugc.aweme.c2page.impl.ui.ClickPreloadExp;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptConfig;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2EnterVideoAnimOptimizeExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2205311BCs extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        FragmentActivity fragmentActivity;
        Aweme aweme;
        if (C2204521B9r.LJI(getCardContext()) || C2204521B9r.LJFF(getCardContext())) {
            return;
        }
        if (getCardContext().c.getScene() == C2Scene.HOMEPAGE_SQUARE && !C2RouterReplaceExp.LIZ()) {
            if (!NetworkUtils.isNetworkAvailable(getPageContext().getContext())) {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
                return;
            }
            if (ClickPreloadExp.LIZ()) {
                ClickVideoPreOptConfig clickVideoPreOptConfig = ClickVideoPreOptExperiment.LIZ;
                if (!ClickVideoPreOptExperiment.LIZIZ(getPageContext().getScene().getValue())) {
                    C13S7.LJIIJJI(getAweme());
                }
            }
            Aweme aweme2 = getAweme();
            String value = getPageContext().getScene().getValue();
            C1690690tzM.LIZJ().getClass();
            C20073913Zm.LIZJ(aweme2, value, null, DPlayerFeedUtilsKt.LJI());
            if (C2EnterVideoAnimOptimizeExp.LIZJ()) {
                C431860Gpp.LIZ(getAweme(), getCardContext().c.getScene().getValue());
            }
            Context context = getPageContext().getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                View viewFindViewById = findViewById(R.id.cw__res_0x7f0a1738);
                View view = getCardContext().k;
                if (C2AnimCardReplaceCoverExp.LIZ()) {
                    viewFindViewById = view;
                }
                if (C1231890i3M.LIZ(getAweme()) != null && (aweme = getAweme()) != null) {
                    aweme.appendMobParam("current_position", String.valueOf(getCardContext().LIZ() + 1));
                }
                LIZ(viewFindViewById, fragmentActivity, getAweme());
                return;
            }
            return;
        }
        VideoRouter videoRouter = VideoRouter.LIZ;
        C2CardContext cardContext = getCardContext();
        videoRouter.getClass();
        VideoRouter.LIZ(cardContext);
    }

    public void LIZ(View view, FragmentActivity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RouterUtils.LIZLLL(activity, aweme, view, -1L);
    }
}
