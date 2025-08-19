package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.teen.TeenLaunchMobOpt;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendC2Fragment;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304720jwp {
    public static final void LIZ(TeenRecommendC2Fragment teenRecommendC2Fragment, boolean z, String errorStr) {
        Intrinsics.checkNotNullParameter(teenRecommendC2Fragment, "<this>");
        Intrinsics.checkNotNullParameter(errorStr, "errorStr");
        FragmentActivity activity = teenRecommendC2Fragment.getActivity();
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
            if (!TeenLaunchMobOpt.INSTANCE.isDisable() && objLIZIZ != null && !Intrinsics.areEqual(objLIZIZ, "recommend_c2")) {
                teenLaunchSessionLIZLLL.LIZ("recommend_type", objLIZIZ);
                teenLaunchSessionLIZLLL.LIZ("result", Boolean.FALSE);
                teenLaunchSessionLIZLLL.LIZ(PushMessageHelper.ERROR_TYPE, "启动过程首页 Tab 发生了切换");
            } else {
                teenLaunchSessionLIZLLL.LIZ("recommend_type", "recommend_c2");
                teenLaunchSessionLIZLLL.LIZ("result", Boolean.valueOf(z));
                if (!z) {
                    teenLaunchSessionLIZLLL.LIZ(PushMessageHelper.ERROR_TYPE, errorStr);
                }
            }
            TeenLaunchSessionManager.LIZJ(j);
        }
    }
}
