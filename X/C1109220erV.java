package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0erV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109220erV {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (AppMonitor.INSTANCE.getCurrentActivity() instanceof InterfaceC942810aX6) {
            return true;
        }
        FragmentActivity fragmentActivityLIZ = C1107090eo4.LIZ();
        if (fragmentActivityLIZ == null) {
            return false;
        }
        Aweme awemeAl1 = C2002107m4.al1(fragmentActivityLIZ);
        if (CommonAdDataBaseUtils.LJJJ(awemeAl1) || C1677560teB.LIZ(awemeAl1)) {
            return true;
        }
        return false;
    }
}
