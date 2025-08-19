package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.teen.TeenLaunchMobOpt;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jwo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304710jwo {
    public static final void LIZ(TeenRecommendFeedFragment teenRecommendFeedFragment, String errorStr) {
        Intrinsics.checkNotNullParameter(teenRecommendFeedFragment, "<this>");
        Intrinsics.checkNotNullParameter(errorStr, "errorStr");
        FragmentActivity activity = teenRecommendFeedFragment.getActivity();
        if (activity != null) {
            long j = C1300120jpP.LIZ(activity).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSession teenLaunchSessionLIZLLL = TeenLaunchSessionManager.LIZLLL(j);
            if (teenLaunchSessionLIZLLL == null) {
                return;
            }
            Object objLIZIZ = teenLaunchSessionLIZLLL.LIZIZ();
            if (!(objLIZIZ instanceof String)) {
                objLIZIZ = null;
            }
            if (!TeenLaunchMobOpt.INSTANCE.isDisable() && objLIZIZ != null && !Intrinsics.areEqual(objLIZIZ, "recommend_feed")) {
                teenLaunchSessionLIZLLL.LIZ("recommend_type", objLIZIZ);
                teenLaunchSessionLIZLLL.LIZ("result", Boolean.FALSE);
                teenLaunchSessionLIZLLL.LIZ(PushMessageHelper.ERROR_TYPE, "启动过程首页 Tab 发生了切换");
            } else {
                teenLaunchSessionLIZLLL.LIZ("recommend_type", "recommend_feed");
                teenLaunchSessionLIZLLL.LIZ("result", Boolean.FALSE);
                teenLaunchSessionLIZLLL.LIZ(PushMessageHelper.ERROR_TYPE, errorStr);
            }
            TeenLaunchSessionManager.LIZJ(j);
        }
    }
}
