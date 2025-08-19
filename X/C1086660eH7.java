package X;

import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eH7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086660eH7 {
    public static boolean LIZ(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1093580eSH.LIZIZ.getCommonService().LIZIZ(params.getAweme())) {
            return false;
        }
        if (C1084420eDV.LIZ()) {
            if (!C1084410eDU.LIZ.LIZIZ(params.getAweme(), null) || !AvOutsideServiceImpl.LIZ().publishService().appSupportPublish()) {
                return false;
            }
            return true;
        }
        FriendsDailyUtils.INSTANCE.getClass();
        if (FriendsDailyUtils.LIZ() || !params.LJFF()) {
            return false;
        }
        return true;
    }
}
