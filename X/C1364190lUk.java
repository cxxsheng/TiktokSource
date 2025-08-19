package X;

import com.bytedance.ies.abmock.ABManager;
import java.util.List;

/* renamed from: X.0lUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364190lUk {
    public static final boolean LIZ(List<C0X6E> list) {
        if (list == null || list.isEmpty() || list.size() < ABManager.getInstance().getIntValue(true, "interest_label_number", 31744, 3)) {
            return false;
        }
        return true;
    }
}
