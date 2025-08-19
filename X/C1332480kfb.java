package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("trend_full_page_ui_config")
/* renamed from: X.0kfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332480kfb {
    public static final C1335160kjv LIZ;

    static {
        C1335160kjv c1335160kjv = new C1335160kjv(false, true, true, true, true, true, null, null, null, null, false, false);
        C1335160kjv c1335160kjv2 = (C1335160kjv) ABManager.getInstance().getValueSafely(true, "trend_full_page_ui_config", 31744, C1335160kjv.class, c1335160kjv);
        if (c1335160kjv2 != null) {
            c1335160kjv = c1335160kjv2;
        }
        LIZ = c1335160kjv;
    }
}
