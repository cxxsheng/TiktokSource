package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_search_coin_task")
/* renamed from: X.00fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C177300fQ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ecom_search_coin_task", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
