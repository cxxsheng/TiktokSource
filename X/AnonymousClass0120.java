package X;

import com.bytedance.ies.abmock.ABManager;
import java.util.List;

/* renamed from: X.0120, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0120 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, String str2) {
        if (AnonymousClass0121.LIZ(str2)) {
            return true;
        }
        List list = (List) ABManager.getInstance().getValueSafely(true, "ec_search_api_upgrade_enterFroms", 31744, List.class, C205000jt.LIZ);
        if (list != null && list.contains(str)) {
            return true;
        }
        return false;
    }
}
