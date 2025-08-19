package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_search_template_data_read_only")
/* renamed from: X.00dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C164800dP {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_search_template_data_read_only", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
