package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("goods_new_prefetch_sdk")
/* renamed from: X.01BF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BF {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "goods_new_prefetch_sdk", 31744, 1) == 2) {
            return true;
        }
        return false;
    }
}
