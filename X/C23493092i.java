package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23493092i {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(FragmentActivity fragmentActivity, String str) {
        if (fragmentActivity == null || str == null) {
            return "";
        }
        C092D.LIZIZ(fragmentActivity).getClass();
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        String strLIZIZ = RequestIdService.LJ().LIZIZ(65, awemeById);
        if (strLIZIZ == null || strLIZIZ.length() == 0) {
            if (awemeById != null) {
                strLIZIZ = awemeById.getRequestId();
            } else {
                strLIZIZ = null;
            }
        }
        String strLIZIZ2 = C1972707hK.LIZ.LIZIZ(strLIZIZ);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getAwemeLogPb(...)");
        return strLIZIZ2;
    }
}
