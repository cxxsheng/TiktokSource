package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_search_marketing_banner_config")
/* renamed from: X.0YvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893850YvE {
    public static final C893860YvF LIZ;

    static {
        C893860YvF c893860YvF = new C893860YvF();
        C893860YvF c893860YvF2 = (C893860YvF) ABManager.getInstance().getValueSafely(true, "ecom_search_marketing_banner_config", 31744, C893860YvF.class, c893860YvF);
        if (c893860YvF2 != null) {
            c893860YvF = c893860YvF2;
        }
        LIZ = c893860YvF;
    }
}
