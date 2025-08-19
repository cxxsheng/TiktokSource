package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS23S1400000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093280eRn {
    public static void LIZ(Fragment fragment, Aweme aweme, Aweme aweme2, String str, InterfaceC550250LbI managerContext) {
        String aid;
        String aid2;
        String aid3;
        XiGuaBaseInfo xiGuaBaseInfo;
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        C21692119oC c21692119oC = C21692119oC.LIZIZ;
        SnapshotAction snapshotAction = SnapshotAction.PERMISSION_BAR;
        FragmentActivity activity = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c21692119oC.LIZ(snapshotAction, aid);
        AwemeStatusUtils.INSTANCE.getClass();
        if (AwemeStatusUtils.LIZ(aweme)) {
            if (fragment != null) {
                activity = fragment.getActivity();
            }
            C2255411D9k.LIZIZ(activity);
            return;
        }
        if (!C21629519e6.LJIIZILJ(aweme)) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            feedRecallHelper.getClass();
            if (!FeedRecallHelper.LIZIZ(aid2) && !C21629519e6.LJIIZILJ(aweme2)) {
                if (aweme2 != null) {
                    aid3 = aweme2.getAid();
                } else {
                    aid3 = null;
                }
                if (!FeedRecallHelper.LIZIZ(aid3) && fragment != null) {
                    if (AccountProxyService.userService().getCurUser().canChangedXGPermission() && aweme != null && aweme.isVideoHorizontal() && !AccountProxyService.userService().getCurUser().isDxVisibleSetPermission() && aweme != null && (xiGuaBaseInfo = aweme.xiguaBaseInfo) != null && xiGuaBaseInfo.starAltarType == 1) {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11b8e8).show();
                        return;
                    }
                    FragmentActivity activity2 = fragment.getActivity();
                    if (activity2 == null) {
                        return;
                    }
                    AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                    asyncServiceAsyncSpi.withDialog(activity2);
                    asyncServiceAsyncSpi.execute(new ALambdaS23S1400000_24(fragment, aweme, aweme2, str, managerContext, 3)).onSuccess(AFLambdaS382S0000000_24.get$arr$(108));
                    if (aweme != null && aweme.isStory()) {
                        FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(true);
                        return;
                    }
                    return;
                }
            }
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11245a).show();
    }
}
