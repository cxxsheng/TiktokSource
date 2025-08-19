package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0izs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268170izs {
    public static boolean LIZ() {
        List<String> list = C1269640j2F.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!((ArrayList) list).contains(appContextManager.getChannel())) {
            C2370751HkU c2370751HkULIZIZ = C2370751HkU.LIZIZ();
            String channel = appContextManager.getChannel();
            c2370751HkULIZIZ.getClass();
            if (!"safe_mode_test_offline".equals(channel)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
