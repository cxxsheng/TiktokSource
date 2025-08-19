package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.FeedCommentHotAreaExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.ugc.aweme.visitor.api.VisitorModeApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814920VrD {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final List LIZIZ(C21607119aU mainPresenter) {
        Intrinsics.checkNotNullParameter(mainPresenter, "mainPresenter");
        ArrayList arrayList = new ArrayList();
        arrayList.add(mainPresenter);
        VisitorModeApi visitorModeApi = (VisitorModeApi) ServiceManagerExt.getOrNull(VisitorModeApi.class);
        if (visitorModeApi != null) {
            arrayList.add(visitorModeApi.LIZ());
        }
        arrayList.add(RelationService.INSTANCE.feedService().LIZ());
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        if (c2401111IsM.LJLILLLLZI()) {
            arrayList.add(c2401111IsM.LIZ());
        }
        return arrayList;
    }

    @JvmStatic
    public static final int LIZJ(VideoItemParams model) {
        IPinchViewModel pinchViewModel;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LJJJLZIJ()) {
            return 8;
        }
        if ((!AggregatedPlayerRefactorExperiment.LJ(model) && model.LJJJLIIL()) || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return 8;
        }
        Fragment fragment = model.fragment;
        if (fragment != null && (pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragment.getActivity(), model.getEventType())) != null && pinchViewModel.Zj()) {
            return 4;
        }
        if (C21621719cq.LJIIZILJ(model)) {
            return 8;
        }
        return 0;
    }

    @JvmStatic
    public static final View LIZ(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        View root = C14L0.LIZ(context, R.layout.__res_0x7f0d0901);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = FeedRightMenu.DIGG;
        C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL((FragmentActivity) context);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, root, viewGroup, c807250VeqLIZLLL);
        Intrinsics.checkNotNullParameter(root, "root");
        if (FeedCommentHotAreaExperiment.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f6g)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, UnitUtils.dp2px(10.0d));
        }
        return root;
    }
}
