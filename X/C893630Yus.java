package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_lego_alog")
/* renamed from: X.0Yus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893630Yus {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_lego_alog", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
