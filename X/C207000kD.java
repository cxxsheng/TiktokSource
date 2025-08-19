package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ec_publish_goods_anchor_sticky_event")
/* renamed from: X.00kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C207000kD {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_publish_goods_anchor_sticky_event", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
