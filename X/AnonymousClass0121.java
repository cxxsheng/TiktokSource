package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;

@ABKey("ec_search_api_upgrade_channels")
/* renamed from: X.0121, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0121 {

    @Group(isDefault = true, value = "支持使用V3协议的Channel")
    public static final List<String> LIZ = new ArrayList();

    public static boolean LIZ(String str) {
        List list;
        if (str == null || (list = (List) ABManager.getInstance().getValueSafely(true, "ec_search_api_upgrade_channels", 31744, List.class, LIZ)) == null || !list.contains(str)) {
            return false;
        }
        return true;
    }
}
