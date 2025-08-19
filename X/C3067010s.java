package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("poi_goods_qrcode_share")
/* renamed from: X.010s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3067010s {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "poi_goods_qrcode_share", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
