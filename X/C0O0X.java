package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0X, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0X {
    public static boolean LIZ;

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null) {
            iECUserTrackerService.leavePage(new UserTrackerContext(context, "shop", false, null, null));
        }
    }

    public static void LIZJ(String action, PostActionType type) {
        IECUserTrackerMarketingService marketingService;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
            marketingService.postAction(action, type, "shop");
        }
    }

    public static void LIZ(Context context, boolean z, DialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ = false;
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null) {
            iECUserTrackerService.enterPage(new UserTrackerContext(context, "shop", z, dialogFragment, null));
        }
    }
}
